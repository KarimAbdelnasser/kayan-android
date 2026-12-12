package app.kayan.store;

import org.json.JSONObject;

public class OrderLine {
    public String productName = "";
    public int quantity = 0;
    public int price = 0;

    public static OrderLine from(JSONObject o) {
        OrderLine l = new OrderLine();
        l.productName = o.optString("productName", o.optString("name", ""));
        String label = o.optString("label", "");
        if (!label.isEmpty()) l.productName = l.productName + " · " + label;
        l.quantity = o.optInt("quantity", 0);
        l.price = (int) Math.round(o.optDouble("unitPrice", o.optDouble("price", 0)));
        return l;
    }
}
