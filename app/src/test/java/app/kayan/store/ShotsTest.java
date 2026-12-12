package app.kayan.store;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;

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

/** Renders every screen at phone size and writes PNGs, so the UI is looked at, not assumed. */
@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34, qualifiers = "w411dp-h891dp-xxhdpi")
@GraphicsMode(GraphicsMode.Mode.NATIVE)
public class ShotsTest {

    private static final int W = 1080;
    private static final int H = 2340;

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

    private void shoot(Activity a, String name) {
        View decor = a.getWindow().getDecorView();
        decor.measure(View.MeasureSpec.makeMeasureSpec(W, View.MeasureSpec.EXACTLY),
                View.MeasureSpec.makeMeasureSpec(H, View.MeasureSpec.EXACTLY));
        decor.layout(0, 0, W, H);
        Bitmap bmp = Bitmap.createBitmap(W, H, Bitmap.Config.ARGB_8888);
        Canvas c = new Canvas(bmp);
        c.drawColor(Theme.PAPER);
        decor.draw(c);
        try {
            File dir = new File("build/shots");
            dir.mkdirs();
            FileOutputStream fos = new FileOutputStream(new File(dir, name + ".png"));
            bmp.compress(Bitmap.CompressFormat.PNG, 100, fos);
            fos.close();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
        assertTrue(true);
    }

    private Intent intent(String extra, String value) {
        Intent i = new Intent(org.robolectric.RuntimeEnvironment.getApplication(), ProductActivity.class);
        i.putExtra(extra, value);
        return i;
    }

    @Test public void home() {
        shoot(Robolectric.buildActivity(HomeActivity.class).setup().get(), "01-home");
    }

    @Test public void shop() {
        shoot(Robolectric.buildActivity(ShopActivity.class).setup().get(), "02-shop");
    }

    @Test public void product() {
        shoot(Robolectric.buildActivity(ProductActivity.class, intent("id", "6b1350e969bdc0ea8fbb7224")).setup().get(), "03-product");
    }

    @Test public void cart() {
        seedCart();
        shoot(Robolectric.buildActivity(CartActivity.class).setup().get(), "04-cart");
    }

    @Test public void checkout() {
        seedCart();
        shoot(Robolectric.buildActivity(CheckoutActivity.class).setup().get(), "05-checkout");
    }

    @Test public void order() {
        Intent i = new Intent(org.robolectric.RuntimeEnvironment.getApplication(), OrderActivity.class);
        i.putExtra("id", "8f3c1d2a-9b44-4f0e-8a1c-77d2e5b6c901");
        i.putExtra("placed", true);
        shoot(Robolectric.buildActivity(OrderActivity.class, i).setup().get(), "06-order");
    }

    @Test public void track() {
        shoot(Robolectric.buildActivity(TrackActivity.class).setup().get(), "07-track");
    }

    @Test public void accountOut() {
        shoot(Robolectric.buildActivity(AccountActivity.class).setup().get(), "08-account-out");
    }

    @Test public void accountIn() {
        Store.setSession("tok", "Karim Alaraby", "karimallaraby@gmail.com");
        shoot(Robolectric.buildActivity(AccountActivity.class).setup().get(), "09-account-in");
    }

    @Test public void wishlist() {
        seedWish();
        shoot(Robolectric.buildActivity(WishlistActivity.class).setup().get(), "10-wishlist");
    }

    @Test public void homeArabic() {
        Lang.set("ar");
        transport();
        shoot(Robolectric.buildActivity(HomeActivity.class).setup().get(), "11-home-ar");
    }

    @Test public void shopArabic() {
        Lang.set("ar");
        transport();
        shoot(Robolectric.buildActivity(ShopActivity.class).setup().get(), "12-shop-ar");
    }

    @Test public void productArabic() {
        Lang.set("ar");
        transport();
        shoot(Robolectric.buildActivity(ProductActivity.class, intent("id", "6b1350e969bdc0ea8fbb7224")).setup().get(), "13-product-ar");
    }

    @Test public void cartArabic() {
        Lang.set("ar");
        transport();
        seedCart();
        shoot(Robolectric.buildActivity(CartActivity.class).setup().get(), "14-cart-ar");
    }
}
