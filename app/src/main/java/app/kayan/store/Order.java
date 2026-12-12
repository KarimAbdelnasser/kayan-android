package app.kayan.store;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class Order {
    public String id = "";
    public String status = "uncompleted";
    public String createdAt = "";
    public int totalAmount = 0;
    public String deliveryName = "";
    public String deliveryCity = "";
    public String zoneName = "";
    public int etaMin = 0;
    public int etaMax = 0;
    public int subtotal = 0;
    public int shipping = 0;
    public int discount = 0;

    /** One line of the order's history, written by the shop as it moves. */
    public static class Event {
        public String status = "";
        public String note = "";
        public String at = "";
    }

    public final List<Event> events = new ArrayList<>();
    public final List<OrderLine> lines = new ArrayList<>();

    public String code() {
        String hex = id.replace("-", "");
        return hex.length() > 8 ? hex.substring(0, 8).toUpperCase() : hex.toUpperCase();
    }

    public int step() {
        switch (status) {
            case "confirmed": return 1;
            case "packed": return 2;
            case "shipped": return 3;
            case "delivered":
            case "completed": return 4;
            default: return 0;
        }
    }

    public int itemCount() {
        int n = 0;
        for (OrderLine l : lines) n += l.quantity;
        return n;
    }

    public static Order from(JSONObject o) {
        Order r = new Order();
        if (o == null) return r;
        r.id = o.optString("id", "");
        r.status = o.optString("status", "uncompleted");
        r.createdAt = o.optString("createdAt", "");
        r.totalAmount = (int) Math.round(o.optDouble("totalAmount", 0));
        return r;
    }
}
