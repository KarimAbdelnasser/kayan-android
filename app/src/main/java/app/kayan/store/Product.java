package app.kayan.store;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class Product {
    public String id = "";
    public String name = "";
    public String nameAr = "";
    public String description = "";
    public String descriptionAr = "";
    public String category = "";
    public String photo = "";
    public int price = 0;
    public int count = 0;
    public double rating = 0;
    public int reviewCount = 0;
    public final List<Variant> variants = new ArrayList<>();

    /** One sellable option of a piece: its own price and its own stock. */
    public static class Variant {
        public String id = "";
        public String label = "";
        public String sku = "";
        public int price = 0;
        public int stock = 0;
    }

    public static Product from(JSONObject o) {
        Product p = new Product();
        if (o == null) return p;
        p.id = o.optString("id", o.optString("_id", ""));
        p.name = o.optString("name", "");
        p.nameAr = o.optString("nameAr", "");
        p.description = o.optString("description", "");
        p.descriptionAr = o.optString("descriptionAr", "");
        p.price = (int) Math.round(o.optDouble("price", 0));
        p.count = o.optInt("count", 0);
        p.category = o.optString("category", "");
        p.photo = o.optString("photo", "");
        p.rating = o.optDouble("rating", 0);
        p.reviewCount = o.optInt("reviewCount", 0);
        JSONArray vs = o.optJSONArray("variants");
        if (vs != null) {
            for (int i = 0; i < vs.length(); i++) {
                JSONObject v = vs.optJSONObject(i);
                if (v == null) continue;
                Variant variant = new Variant();
                variant.id = v.optString("id", "");
                variant.label = v.optString("label", "");
                variant.sku = v.optString("sku", "");
                variant.price = (int) Math.round(v.optDouble("price", 0));
                variant.stock = v.optInt("stock", 0);
                p.variants.add(variant);
            }
        }
        return p;
    }

    public String displayName() {
        return Lang.ar() && !nameAr.isEmpty() ? nameAr : name;
    }

    public String displayDesc() {
        return Lang.ar() && !descriptionAr.isEmpty() ? descriptionAr : description;
    }

    public Cat cat() {
        return Cat.of(category);
    }
}
