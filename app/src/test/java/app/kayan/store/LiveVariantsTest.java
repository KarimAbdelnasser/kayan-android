package app.kayan.store;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;
import org.robolectric.shadows.ShadowLooper;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

/**
 * The variant picker against the live shop, not a fixture: the catalogue really
 * carries variants, the product screen really shows them, and the choice really
 * reaches the bag as its own line.
 */
@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34, qualifiers = "w411dp-h891dp-xxhdpi")
public class LiveVariantsTest {

    private void drain(long ms) throws Exception {
        long end = System.currentTimeMillis() + ms;
        while (System.currentTimeMillis() < end) {
            ShadowLooper.idleMainLooper();
            Thread.sleep(120);
        }
    }

    private static TextView findByPrefix(View root, String prefix) {
        if (root instanceof TextView && ((TextView) root).getText().toString().startsWith(prefix)) return (TextView) root;
        if (root instanceof ViewGroup) {
            ViewGroup g = (ViewGroup) root;
            for (int i = 0; i < g.getChildCount(); i++) {
                TextView hit = findByPrefix(g.getChildAt(i), prefix);
                if (hit != null) return hit;
            }
        }
        return null;
    }

    private static TextView findByText(View root, String text) {
        if (root instanceof TextView && text.contentEquals(((TextView) root).getText())) return (TextView) root;
        if (root instanceof ViewGroup) {
            ViewGroup g = (ViewGroup) root;
            for (int i = 0; i < g.getChildCount(); i++) {
                TextView hit = findByText(g.getChildAt(i), text);
                if (hit != null) return hit;
            }
        }
        return null;
    }

    @Test public void thePickerShowsLiveVariantsAndTheChoiceReachesTheBag() throws Exception {
        Api.setTransport(null); // the real API
        Store.clearSession();
        Store.setCart(new ArrayList<CartItem>());
        Lang.set("en");

        Store.setLang("en");
        final Product[] got = new Product[1];
        Api.product("6b1350e969bdc0ea8fbb7224", new Api.ProductCb() {
            @Override public void on(Product p, Api.Res r) {
                got[0] = p;
            }
        });
        for (int i = 0; i < 40 && got[0] == null; i++) drain(500);
        assertNotNull("live product answered", got[0]);
        assertTrue("the live product carries variants", got[0].variants.size() >= 2);
        for (Product.Variant v : got[0].variants) {
            assertTrue("variant has an id", !v.id.isEmpty());
            assertTrue("variant has a label", !v.label.isEmpty());
            assertTrue("variant has a price", v.price > 0);
            assertTrue("variant has stock", v.stock >= 0);
        }
        String firstLabel = got[0].variants.get(0).label;
        String firstId = got[0].variants.get(0).id;

        android.content.Intent i = new android.content.Intent(
                org.robolectric.RuntimeEnvironment.getApplication(), ProductActivity.class);
        i.putExtra("id", "6b1350e969bdc0ea8fbb7224");
        Activity a = Robolectric.buildActivity(ProductActivity.class, i).setup().get();
        drain(4000); // let the product arrive and the chips draw

        TextView chip = findByText(a.getWindow().getDecorView(), firstLabel);
        assertNotNull("the variant chip is on screen: " + firstLabel, chip);
        chip.performClick();
        drain(400);

        // the bar button carries the price in its label, so match the prefix
        TextView add = findByPrefix(a.getWindow().getDecorView(), "Add to bag");
        assertNotNull("add to bag is on screen", add);
        while (org.robolectric.Shadows.shadowOf(a).getNextStartedActivity() != null) { }
        add.performClick();
        drain(600);

        org.junit.Assert.assertNull("adding must not open the bag", org.robolectric.Shadows.shadowOf(a).getNextStartedActivity());
        List<CartItem> cart = Store.cart();
        assertEquals("one line in the bag", 1, cart.size());
        assertEquals("the chosen variant is the one in the bag", firstId, cart.get(0).variantId);
        assertEquals("the label travels with it", firstLabel, cart.get(0).variantLabel);
    }
}
