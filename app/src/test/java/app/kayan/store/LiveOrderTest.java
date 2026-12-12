package app.kayan.store;

import android.widget.EditText;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.android.controller.ActivityController;
import org.robolectric.annotation.Config;
import org.robolectric.shadows.ShadowLooper;

import java.lang.reflect.Field;
import java.util.ArrayList;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

/** Places one real order through the app's own checkout code against the live API. */
@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34, qualifiers = "w411dp-h891dp-xxhdpi")
public class LiveOrderTest {

    private void drain(long ms) throws Exception {
        long end = System.currentTimeMillis() + ms;
        while (System.currentTimeMillis() < end) {
            ShadowLooper.idleMainLooper();
            Thread.sleep(120);
        }
    }

    @Test public void placesARealOrder() throws Exception {
        Api.setTransport(null); // the real API, not the fixture
        Store.clearSession();
        Store.setCart(new ArrayList<CartItem>());
        Lang.set("en");

        final Product[] got = new Product[1];
        Api.product("6b1350e969bdc0ea8fbb7224", new Api.ProductCb() {
            @Override public void on(Product p, Api.Res r) {
                got[0] = p;
            }
        });
        for (int i = 0; i < 40 && got[0] == null; i++) drain(500);
        assertNotNull("live catalogue answered", got[0]);
        assertTrue("product has an id", !got[0].id.isEmpty());
        Store.add(got[0], 1);

        ActivityController<CheckoutActivity> controller = Robolectric.buildActivity(CheckoutActivity.class).setup();
        CheckoutActivity activity = controller.get();
        drain(2500); // let the zones arrive

        set(activity, "name", "Karim Alaraby");
        set(activity, "email", "karimalaraby96@gmail.com");
        set(activity, "address", "Verification order from the app - do not ship");
        set(activity, "city", "Beni Suef");
        set(activity, "phone", "01110011410");

        java.lang.reflect.Method submit = CheckoutActivity.class.getDeclaredMethod("submit");
        submit.setAccessible(true);
        submit.invoke(activity);
        drain(6000);

        String orderId = Store.lastOrder();
        assertNotNull("order id came back from the API", orderId);
        assertTrue("order id looks like a uuid", orderId.length() >= 32);
        System.out.println("LIVE_ORDER_ID=" + orderId);
        System.out.println("LIVE_ORDER_CODE=" + orderId.replace("-", "").substring(0, 8).toUpperCase());
    }

    private void set(Object target, String field, String value) throws Exception {
        Field f = CheckoutActivity.class.getDeclaredField(field);
        f.setAccessible(true);
        ((EditText) f.get(target)).setText(value);
    }
}
