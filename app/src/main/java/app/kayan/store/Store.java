package app.kayan.store;

import android.content.Context;
import android.content.SharedPreferences;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public final class Store {
    private static SharedPreferences sp;

    static void init(Context c) {
        sp = c.getSharedPreferences("kayan", Context.MODE_PRIVATE);
    }

    public static String lang() {
        return sp.getString("lang", "en");
    }

    public static void setLang(String l) {
        sp.edit().putString("lang", l).apply();
    }

    public static String token() {
        String t = sp.getString("token", "");
        return t == null ? "" : t;
    }

    public static boolean signedIn() {
        return !token().isEmpty();
    }

    public static String userName() {
        return sp.getString("userName", "");
    }

    public static String userEmail() {
        return sp.getString("userEmail", "");
    }

    public static void setSession(String token, String name, String email) {
        sp.edit().putString("token", token == null ? "" : token)
                .putString("userName", name == null ? "" : name)
                .putString("userEmail", email == null ? "" : email).apply();
    }

    public static void clearSession() {
        sp.edit().remove("token").remove("userName").remove("userEmail").apply();
    }

    public static String lastOrder() {
        return sp.getString("lastOrder", "");
    }

    public static void setLastOrder(String id) {
        sp.edit().putString("lastOrder", id == null ? "" : id).apply();
    }

    /* ---------- cart ---------- */

    public static List<CartItem> cart() {
        List<CartItem> out = new ArrayList<>();
        try {
            JSONArray arr = new JSONArray(sp.getString("cart", "[]"));
            for (int i = 0; i < arr.length(); i++) out.add(CartItem.from(arr.getJSONObject(i)));
        } catch (Exception ignored) {
        }
        return out;
    }

    public static void setCart(List<CartItem> items) {
        JSONArray arr = new JSONArray();
        for (CartItem i : items) arr.put(i.toJson());
        sp.edit().putString("cart", arr.toString()).apply();
    }

    public static void add(Product p, int qty) {
        List<CartItem> items = cart();
        int cap = p.count > 0 ? p.count : 99;
        if (cap <= 0) return;
        boolean found = false;
        for (CartItem i : items) {
            if (i.id.equals(p.id)) {
                i.qty = Math.min(cap, i.qty + qty);
                i.count = cap;
                found = true;
            }
        }
        if (!found) {
            CartItem ci = new CartItem();
            ci.id = p.id;
            ci.name = p.name;
            ci.nameAr = p.nameAr;
            ci.category = p.category;
            ci.price = p.price;
            ci.qty = Math.min(qty, cap);
            ci.count = cap;
            items.add(ci);
        }
        setCart(items);
    }

    /** Adds a specific variant: its own price, its own stock, its own bag line. */
    public static void addVariant(Product p, Product.Variant v, int qty) {
        List<CartItem> items = cart();
        int cap = v.stock > 0 ? v.stock : 0;
        if (cap <= 0) return;
        for (CartItem i : items) {
            if (i.id.equals(p.id) && v.id.equals(i.variantId)) {
                i.qty = Math.min(cap, i.qty + qty);
                i.count = cap;
                i.price = v.price;
                setCart(items);
                return;
            }
        }
        CartItem ci = new CartItem();
        ci.id = p.id;
        ci.variantId = v.id;
        ci.variantLabel = v.label;
        ci.name = p.name;
        ci.nameAr = p.nameAr;
        ci.category = p.category;
        ci.price = v.price;
        ci.qty = Math.min(qty, cap);
        ci.count = cap;
        items.add(ci);
        setCart(items);
    }

    public static void setQty(String id, int qty) {
        List<CartItem> items = cart();
        List<CartItem> keep = new ArrayList<>();
        for (CartItem i : items) {
            if (i.id.equals(id)) i.qty = qty;
            if (i.qty > 0) keep.add(i);
        }
        setCart(keep);
    }

    public static int cartCount() {
        int n = 0;
        for (CartItem i : cart()) n += i.qty;
        return n;
    }

    public static int cartTotal() {
        int n = 0;
        for (CartItem i : cart()) n += i.price * i.qty;
        return n;
    }

    /* ---------- wishlist ---------- */

    public static Set<String> wish() {
        Set<String> out = new LinkedHashSet<>();
        try {
            JSONArray arr = new JSONArray(sp.getString("wish", "[]"));
            for (int i = 0; i < arr.length(); i++) out.add(arr.getString(i));
        } catch (Exception ignored) {
        }
        return out;
    }

    public static boolean wished(String id) {
        return wish().contains(id);
    }

    public static void writeWish(Set<String> ids) {
        JSONArray arr = new JSONArray();
        for (String s : ids) arr.put(s);
        sp.edit().putString("wish", arr.toString()).apply();
    }

    public static boolean toggleWish(String id) {
        Set<String> ids = wish();
        boolean on;
        if (ids.contains(id)) {
            ids.remove(id);
            on = false;
        } else {
            ids.add(id);
            on = true;
        }
        writeWish(ids);
        if (Store.signedIn()) {
            if (on) Api.addWish(id, null);
            else Api.removeWish(id, null);
        }
        return on;
    }

    public static void mergeWish(JSONArray remote) {
        Set<String> ids = wish();
        if (remote != null) {
            for (int i = 0; i < remote.length(); i++) {
                String s = remote.optString(i, "");
                if (!s.isEmpty()) ids.add(s);
            }
        }
        writeWish(ids);
    }
}
