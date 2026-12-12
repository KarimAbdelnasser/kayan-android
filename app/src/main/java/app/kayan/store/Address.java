package app.kayan.store;

import org.json.JSONObject;

public class Address {
    public String id = "";
    public String label = "";
    public String name = "";
    public String phone = "";
    public String address = "";
    public String city = "";

    public static Address from(JSONObject o) {
        Address a = new Address();
        a.id = o.optString("id", "");
        a.label = o.optString("label", "");
        a.name = o.optString("name", "");
        a.phone = o.optString("phone", "");
        a.address = o.optString("address", "");
        a.city = o.optString("city", "");
        return a;
    }
}
