package app.kayan.store;

import android.os.Handler;
import android.os.Looper;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** The same public API the website uses. No admin routes, ever. */
public final class Api {
    public static final String BASE = "https://ecommerce-showcase-swart.vercel.app";

    public static class Res {
        public boolean ok;
        public int status;
        public JSONObject json;
        public String error = "";
        public String raw = "";

        public String message(String fallback) {
            if (json != null) {
                String m = json.optString("message", "");
                if (!m.isEmpty()) return m;
            }
            return fallback;
        }
    }

    public interface Transport {
        Res send(String method, String path, JSONObject body, String token);
    }

    private static Transport fake;

    public static void setTransport(Transport t) {
        fake = t;
    }

    private static final ExecutorService IO = Executors.newFixedThreadPool(3);
    private static final Handler MAIN = new Handler(Looper.getMainLooper());

    private static Res http(String method, String path, JSONObject body, String token) {
        Res r = new Res();
        HttpURLConnection c = null;
        try {
            c = (HttpURLConnection) new URL(BASE + path).openConnection();
            c.setRequestMethod(method);
            c.setConnectTimeout(15000);
            c.setReadTimeout(20000);
            c.setRequestProperty("accept", "application/json");
            if (token != null && !token.isEmpty()) c.setRequestProperty("x-auth-token", token);
            if (body != null) {
                c.setDoOutput(true);
                c.setRequestProperty("content-type", "application/json");
                byte[] bytes = body.toString().getBytes("UTF-8");
                c.setFixedLengthStreamingMode(bytes.length);
                OutputStream os = c.getOutputStream();
                os.write(bytes);
                os.flush();
                os.close();
            }
            r.status = c.getResponseCode();
            InputStream in = r.status >= 400 ? c.getErrorStream() : c.getInputStream();
            r.raw = in == null ? "" : readAll(in);
            if (!r.raw.isEmpty()) {
                try {
                    r.json = new JSONObject(r.raw);
                } catch (Exception ignored) {
                }
            }
            r.ok = r.status >= 200 && r.status < 300;
        } catch (Exception e) {
            r.ok = false;
            r.status = 0;
            r.error = e.getClass().getSimpleName() + (e.getMessage() == null ? "" : ": " + e.getMessage());
        } finally {
            if (c != null) c.disconnect();
        }
        return r;
    }

    private static String readAll(InputStream in) throws Exception {
        ByteArrayOutputStream out = new ByteArrayOutputStream();
        byte[] buf = new byte[8192];
        int n;
        while ((n = in.read(buf)) > 0) out.write(buf, 0, n);
        in.close();
        return new String(out.toByteArray(), "UTF-8");
    }

    private static Res send(String method, String path, JSONObject body) {
        if (fake != null) return fake.send(method, path, body, Store.token());
        return http(method, path, body, Store.token());
    }

    private static void call(final String method, final String path, final JSONObject body, final Cb cb) {
        if (fake != null) {
            if (cb != null) cb.on(send(method, path, body));
            return;
        }
        IO.execute(new Runnable() {
            @Override public void run() {
                final Res r = send(method, path, body);
                if (cb == null) return;
                MAIN.post(new Runnable() {
                    @Override public void run() {
                        cb.on(r);
                    }
                });
            }
        });
    }

    public interface Cb { void on(Res r); }
    public interface ProductsCb { void on(List<Product> list, Res r); }
    public interface ProductCb { void on(Product p, Res r); }
    public interface OrderCb { void on(Order o, Res r); }
    public interface OrdersCb { void on(List<Order> list, Res r); }
    public interface AddressesCb { void on(List<Address> list, Res r); }
    public interface ZonesCb { void on(List<Zone> zones, Res r); }

    /** A delivery zone: its fee, the threshold that makes delivery free, its window. */
    public static class Zone {
        public String id = "";
        public String name = "";
        public int fee = 0;
        public int freeOver = -1;
        public int etaMin = 0;
        public int etaMax = 0;
    }

    public static void zones(final ZonesCb cb) {
        call("GET", "/shipping/zones", null, new Cb() {
            @Override public void on(Res r) {
                List<Zone> out = new ArrayList<>();
                if (r.json != null) {
                    JSONArray arr = r.json.optJSONArray("zones");
                    if (arr != null) {
                        for (int i = 0; i < arr.length(); i++) {
                            JSONObject o = arr.optJSONObject(i);
                            if (o == null) continue;
                            Zone z = new Zone();
                            z.id = o.optString("id", "");
                            z.name = o.optString("name", "");
                            z.fee = o.optInt("fee", 0);
                            z.freeOver = o.has("freeOver") && !o.isNull("freeOver") ? o.optInt("freeOver", -1) : -1;
                            z.etaMin = o.optInt("etaMin", 0);
                            z.etaMax = o.optInt("etaMax", 0);
                            out.add(z);
                        }
                    }
                }
                cb.on(out, r);
            }
        });
    }

    public static void coupon(String code, int subtotal, Cb cb) {
        JSONObject b = new JSONObject();
        try {
            b.put("code", code);
            b.put("subtotal", subtotal);
        } catch (Exception ignored) {
        }
        call("POST", "/coupons/check", b, cb);
    }

    public static void reviews(String productId, Cb cb) {
        call("GET", "/product/" + enc(productId) + "/reviews", null, cb);
    }

    /* ---------- catalogue ---------- */

    public static void products(final ProductsCb cb) {
        call("GET", "/product/search", null, new Cb() {
            @Override public void on(Res r) {
                List<Product> out = new ArrayList<>();
                if (r.json != null) {
                    JSONArray arr = r.json.optJSONArray("productsInfo");
                    if (arr == null) arr = r.json.optJSONArray("products");
                    if (arr != null) {
                        for (int i = 0; i < arr.length(); i++) {
                            JSONObject o = arr.optJSONObject(i);
                            if (o != null) out.add(Product.from(o));
                        }
                    }
                }
                cb.on(out, r);
            }
        });
    }

    public static void product(String id, final ProductCb cb) {
        call("GET", "/product/" + enc(id), null, new Cb() {
            @Override public void on(Res r) {
                Product p = null;
                if (r.json != null) {
                    JSONObject d = r.json.optJSONObject("data");
                    if (d == null) d = r.json;
                    p = Product.from(d);
                }
                cb.on(p, r);
            }
        });
    }

    /* ---------- orders ---------- */

    public static void checkout(JSONObject payload, final Cb cb) {
        call("POST", "/checkout", payload, cb);
    }

    public static void track(String id, final OrderCb cb) {
        call("GET", "/track/" + enc(id), null, new Cb() {
            @Override public void on(Res r) {
                cb.on(parseOrder(r), r);
            }
        });
    }

    public static void trackLookup(String code, String email, final OrderCb cb) {
        call("GET", "/track?order=" + enc(code) + "&email=" + enc(email), null, new Cb() {
            @Override public void on(Res r) {
                cb.on(parseOrder(r), r);
            }
        });
    }

    private static Order parseOrder(Res r) {
        if (r.json == null) return null;
        JSONObject o = r.json.optJSONObject("order");
        if (o == null) return null;
        Order order = Order.from(o);
        JSONArray lines = r.json.optJSONArray("lines");
        if (lines != null) {
            for (int i = 0; i < lines.length(); i++) {
                JSONObject l = lines.optJSONObject(i);
                if (l != null) order.lines.add(OrderLine.from(l));
            }
        }
        JSONObject d = r.json.optJSONObject("delivery");
        if (d != null) {
            order.deliveryName = d.optString("name", "");
            order.deliveryCity = d.optString("city", "");
            order.zoneName = d.optString("zoneName", "");
            order.etaMin = d.optInt("etaMin", 0);
            order.etaMax = d.optInt("etaMax", 0);
        }
        JSONObject t = r.json.optJSONObject("totals");
        if (t != null) {
            order.subtotal = (int) Math.round(t.optDouble("subtotal", 0));
            order.shipping = (int) Math.round(t.optDouble("shipping", 0));
            order.discount = (int) Math.round(t.optDouble("discount", 0));
        }
        JSONArray ev = r.json.optJSONArray("events");
        if (ev != null) {
            for (int i = 0; i < ev.length(); i++) {
                JSONObject e = ev.optJSONObject(i);
                if (e == null) continue;
                Order.Event event = new Order.Event();
                event.status = e.optString("status", "");
                event.note = e.optString("note", "");
                event.at = e.optString("at", "");
                order.events.add(event);
            }
        }
        return order;
    }

    /* ---------- account ---------- */

    public static void login(String email, String password, Cb cb) {
        JSONObject b = new JSONObject();
        try {
            b.put("email", email);
            b.put("password", password);
        } catch (Exception ignored) {
        }
        call("POST", "/account/login", b, cb);
    }

    public static void register(String name, String email, String password, Cb cb) {
        JSONObject b = new JSONObject();
        try {
            b.put("username", name);
            b.put("email", email);
            b.put("password", password);
        } catch (Exception ignored) {
        }
        call("POST", "/account/register", b, cb);
    }

    public static void me(Cb cb) {
        call("GET", "/account/me", null, cb);
    }

    public static void orders(final OrdersCb cb) {
        call("GET", "/account/orders", null, new Cb() {
            @Override public void on(Res r) {
                List<Order> out = new ArrayList<>();
                if (r.json != null) {
                    JSONArray arr = r.json.optJSONArray("orders");
                    if (arr != null) {
                        for (int i = 0; i < arr.length(); i++) {
                            JSONObject o = arr.optJSONObject(i);
                            if (o == null) continue;
                            Order order = Order.from(o);
                            JSONArray items = o.optJSONArray("items");
                            if (items != null) {
                                for (int k = 0; k < items.length(); k++) {
                                    JSONObject it = items.optJSONObject(k);
                                    if (it != null) order.lines.add(OrderLine.from(it));
                                }
                            }
                            out.add(order);
                        }
                    }
                }
                cb.on(out, r);
            }
        });
    }

    public static void addresses(final AddressesCb cb) {
        call("GET", "/account/addresses", null, new Cb() {
            @Override public void on(Res r) {
                List<Address> out = new ArrayList<>();
                if (r.json != null) {
                    JSONArray arr = r.json.optJSONArray("addresses");
                    if (arr != null) {
                        for (int i = 0; i < arr.length(); i++) {
                            JSONObject o = arr.optJSONObject(i);
                            if (o != null) out.add(Address.from(o));
                        }
                    }
                }
                cb.on(out, r);
            }
        });
    }

    public static void addAddress(JSONObject body, Cb cb) {
        call("POST", "/account/addresses", body, cb);
    }

    public static void deleteAddress(String id, Cb cb) {
        call("DELETE", "/account/addresses/" + enc(id), null, cb);
    }

    public static void wishlist(Cb cb) {
        call("GET", "/account/wishlist", null, cb);
    }

    public static void addWish(String id, Cb cb) {
        JSONObject b = new JSONObject();
        try {
            b.put("productId", id);
        } catch (Exception ignored) {
        }
        call("POST", "/account/wishlist", b, cb);
    }

    /** Deletes the account itself: the same DELETE /account the website's account page calls. */
    public static void deleteAccount(Cb cb) {
        call("DELETE", "/account", null, cb);
    }

    public static void removeWish(String id, Cb cb) {
        call("DELETE", "/account/wishlist/" + enc(id), null, cb);
    }

    private static String enc(String s) {
        try {
            return URLEncoder.encode(s == null ? "" : s, "UTF-8");
        } catch (Exception e) {
            return "";
        }
    }
}
