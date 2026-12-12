package app.kayan.store;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import org.json.JSONObject;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;
import org.robolectric.annotation.GraphicsMode;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.List;

import static org.junit.Assert.assertTrue;

/**
 * Store graphics, rendered from the real app rather than mocked up.
 *
 * 1080x1920 is the 9:16 portrait size Google Play asks for, so every shot here
 * can be uploaded as-is: PNG, no alpha, 1080x1920, under 8 MB.
 * English shots go in build/shots/play/en, Arabic in build/shots/play/ar.
 */
@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34, qualifiers = "w411dp-h731dp-xxhdpi")
@GraphicsMode(GraphicsMode.Mode.NATIVE)
public class PlayShotsTest {

    private static final int W = 1080;
    private static final int H = 1920;

    private String fixture(String name) {
        try {
            InputStream in = getClass().getClassLoader().getResourceAsStream("fixtures/" + name);
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buf = new byte[8192];
            int n;
            while ((n = in.read(buf)) > 0) out.write(buf, 0, n);
            in.close();
            return new String(out.toByteArray(), "UTF-8");
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    private void transport() {
        Api.setTransport(new Api.Transport() {
            @Override public Api.Res send(String method, String path, JSONObject body, String token) {
                Api.Res r = new Api.Res();
                r.status = 200;
                r.ok = true;
                String raw;
                if (path.startsWith("/product/search")) raw = fixture("products.json");
                else if (path.endsWith("/reviews")) raw = fixture("reviews.json");
                else if (path.startsWith("/shipping/zones")) raw = fixture("zones.json");
                else if (path.startsWith("/coupons/check")) raw = fixture("coupon.json");
                else if (path.startsWith("/product/")) raw = fixture("product.json");
                else if (path.startsWith("/track")) raw = fixture("track.json");
                else if (path.startsWith("/account/orders")) raw = fixture("orders.json");
                else if (path.startsWith("/account/addresses")) raw = fixture("addresses.json");
                else if (path.startsWith("/checkout")) raw = "{\"orderId\":\"8f3c1d2a-9b44-4f0e-8a1c-77d2e5b6c901\"}";
                else if (path.startsWith("/account/login") || path.startsWith("/account/register"))
                    raw = "{\"token\":\"tok\",\"user\":{\"username\":\"Karim\",\"email\":\"karimallaraby@gmail.com\"}}";
                else raw = "{}";
                r.raw = raw;
                try {
                    r.json = new JSONObject(raw);
                } catch (Exception ignored) {
                }
                return r;
            }
        });
    }

    @Before public void setUp() {
        transport();
        Img.setSync(true);
        Store.clearSession();
        Store.setLang("en");
        Lang.set("en");
        Store.setCart(new java.util.ArrayList<CartItem>());
        Store.writeWish(new java.util.LinkedHashSet<String>());
    }

    private void lang(String code) {
        Store.setLang(code);
        Lang.set(code);
    }

    private void seedCart() {
        Api.products(new Api.ProductsCb() {
            @Override public void on(List<Product> list, Api.Res r) {
                if (list.size() > 2) {
                    Store.add(list.get(0), 2);
                    Store.add(list.get(1), 1);
                }
            }
        });
    }

    private void seedWish() {
        Api.products(new Api.ProductsCb() {
            @Override public void on(List<Product> list, Api.Res r) {
                java.util.Set<String> ids = new java.util.LinkedHashSet<>();
                for (int i = 0; i < Math.min(4, list.size()); i++) ids.add(list.get(i).id);
                Store.writeWish(ids);
            }
        });
    }

    private void shoot(Activity a, String lang, String name) {
        shoot(a, lang, name, false);
    }

    private void shoot(Activity a, String lang, String name, boolean scrollToEnd) {
        View decor = a.getWindow().getDecorView();
        decor.measure(View.MeasureSpec.makeMeasureSpec(W, View.MeasureSpec.EXACTLY),
                View.MeasureSpec.makeMeasureSpec(H, View.MeasureSpec.EXACTLY));
        decor.layout(0, 0, W, H);
        if (scrollToEnd && a instanceof BaseActivity) {
            LinearLayout body = ((BaseActivity) a).scrollBody;
            android.view.ViewParent parent = body.getParent();
            if (parent instanceof android.widget.ScrollView) {
                ((android.widget.ScrollView) parent).scrollTo(0, body.getHeight());
            }
        }
        Bitmap bmp = Bitmap.createBitmap(W, H, Bitmap.Config.ARGB_8888);
        Canvas c = new Canvas(bmp);
        c.drawColor(Theme.PAPER);
        decor.draw(c);
        try {
            File dir = new File("build/shots/play/" + lang);
            dir.mkdirs();
            FileOutputStream fos = new FileOutputStream(new File(dir, name + ".png"));
            bmp.compress(Bitmap.CompressFormat.PNG, 100, fos);
            fos.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        assertTrue(true);
    }

    private Intent product() {
        Intent i = new Intent(org.robolectric.RuntimeEnvironment.getApplication(), ProductActivity.class);
        i.putExtra("id", "6b1350e969bdc0ea8fbb7224");
        return i;
    }

    private Intent order() {
        Intent i = new Intent(org.robolectric.RuntimeEnvironment.getApplication(), OrderActivity.class);
        i.putExtra("id", "8f3c1d2a-9b44-4f0e-8a1c-77d2e5b6c901");
        i.putExtra("placed", true);
        return i;
    }

    private static TextView findText(View root, String text) {
        if (root instanceof TextView && text.contentEquals(((TextView) root).getText())) return (TextView) root;
        if (root instanceof ViewGroup) {
            ViewGroup g = (ViewGroup) root;
            for (int i = 0; i < g.getChildCount(); i++) {
                TextView hit = findText(g.getChildAt(i), text);
                if (hit != null) return hit;
            }
        }
        return null;
    }

    /* ---------- English listing ---------- */

    @Test public void enHome() {
        shoot(Robolectric.buildActivity(HomeActivity.class).setup().get(), "en", "01-home");
    }

    @Test public void enShop() {
        shoot(Robolectric.buildActivity(ShopActivity.class).setup().get(), "en", "02-shop");
    }

    @Test public void enProduct() {
        shoot(Robolectric.buildActivity(ProductActivity.class, product()).setup().get(), "en", "03-product");
    }

    @Test public void enCheckout() {
        seedCart();
        shoot(Robolectric.buildActivity(CheckoutActivity.class).setup().get(), "en", "04-checkout");
    }

    @Test public void enOrder() {
        shoot(Robolectric.buildActivity(OrderActivity.class, order()).setup().get(), "en", "05-order");
    }

    @Test public void enWishlist() {
        seedWish();
        shoot(Robolectric.buildActivity(WishlistActivity.class).setup().get(), "en", "06-wishlist");
    }

    /* ---------- Arabic listing ---------- */

    @Test public void arHome() {
        lang("ar");
        shoot(Robolectric.buildActivity(HomeActivity.class).setup().get(), "ar", "01-home");
    }

    @Test public void arShop() {
        lang("ar");
        shoot(Robolectric.buildActivity(ShopActivity.class).setup().get(), "ar", "02-shop");
    }

    @Test public void arProduct() {
        lang("ar");
        shoot(Robolectric.buildActivity(ProductActivity.class, product()).setup().get(), "ar", "03-product");
    }

    @Test public void arCheckout() {
        lang("ar");
        seedCart();
        shoot(Robolectric.buildActivity(CheckoutActivity.class).setup().get(), "ar", "04-checkout");
    }

    @Test public void arOrder() {
        lang("ar");
        shoot(Robolectric.buildActivity(OrderActivity.class, order()).setup().get(), "ar", "05-order");
    }

    @Test public void arWishlist() {
        lang("ar");
        seedWish();
        shoot(Robolectric.buildActivity(WishlistActivity.class).setup().get(), "ar", "06-wishlist");
    }

    /* ---------- evidence for the console answers, not for the listing ---------- */

    @Test public void deletionConfirm() {
        Store.setSession("tok", "Karim Alaraby", "karimallaraby@gmail.com");
        Activity a = Robolectric.buildActivity(AccountActivity.class).setup().get();
        TextView open = findText(a.getWindow().getDecorView(), Lang.t("acc.deleteAccount"));
        assertTrue("delete button on the account screen", open != null);
        open.performClick();
        shoot(a, "evidence", "account-delete-confirm", true);
    }
}
