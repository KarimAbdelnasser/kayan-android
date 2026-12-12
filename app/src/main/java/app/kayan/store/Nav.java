package app.kayan.store;

import android.app.Activity;
import android.content.Intent;

/** Tab and screen routing. Tabs never stack on top of each other. */
public final class Nav {

    public static void tab(Activity a, Class<?> cls) {
        if (a.getClass() == cls) return;
        Intent i = new Intent(a, cls);
        i.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
        a.startActivity(i);
        if (!(a instanceof HomeActivity)) a.finish();
    }

    public static void product(Activity a, Product p) {
        Intent i = new Intent(a, ProductActivity.class);
        i.putExtra("id", p.id);
        i.putExtra("name", p.name);
        a.startActivity(i);
    }

    public static void shop(Activity a, String category) {
        Intent i = new Intent(a, ShopActivity.class);
        if (category != null) i.putExtra("category", category);
        a.startActivity(i);
    }

    public static void order(Activity a, String orderId, boolean placed) {
        Intent i = new Intent(a, OrderActivity.class);
        i.putExtra("id", orderId);
        i.putExtra("placed", placed);
        a.startActivity(i);
    }

    public static void track(Activity a) {
        a.startActivity(new Intent(a, TrackActivity.class));
    }
}
