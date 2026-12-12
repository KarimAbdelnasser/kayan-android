package app.kayan.store;

import org.json.JSONObject;

public class CartItem {
    public String id = "";
    public String variantId = "";
    public String variantLabel = "";
    public String name = "";
    public String nameAr = "";
    public String category = "";
    public int price = 0;
    public int qty = 1;
    public int count = 99;

    public static CartItem from(JSONObject o) {
        CartItem c = new CartItem();
        c.id = o.optString("id", "");
        c.variantId = o.optString("variantId", "");
        c.variantLabel = o.optString("variantLabel", "");
        c.name = o.optString("name", "");
        c.nameAr = o.optString("nameAr", "");
        c.category = o.optString("category", "");
        c.price = o.optInt("price", 0);
        c.qty = o.optInt("qty", 1);
        c.count = o.optInt("count", 99);
        return c;
    }

    public JSONObject toJson() {
        JSONObject o = new JSONObject();
        try {
            o.put("id", id);
            o.put("variantId", variantId);
            o.put("variantLabel", variantLabel);
            o.put("name", name);
            o.put("nameAr", nameAr);
            o.put("category", category);
            o.put("price", price);
            o.put("qty", qty);
            o.put("count", count);
        } catch (Exception ignored) {
        }
        return o;
    }

    public String displayName() {
        String base = Lang.ar() && !nameAr.isEmpty() ? nameAr : name;
        return variantLabel.isEmpty() ? base : base + " · " + variantLabel;
    }
}
