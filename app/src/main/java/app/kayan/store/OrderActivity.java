package app.kayan.store;

import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

/** Order confirmation and the tracked view of one order, including its status trail. */
public class OrderActivity extends BaseActivity {

    private String orderId = "";
    private boolean placed = false;
    private LinearLayout page;

    @Override protected void onCreate(Bundle b) {
        showBack = true;
        orderId = getIntent().getStringExtra("id");
        placed = getIntent().getBooleanExtra("placed", false);
        super.onCreate(b);
    }

    @Override protected void onBuild() {
        page = Ui.column(this);
        page.setPaddingRelative(dp(18), dp(8), dp(18), dp(28));
        scrollBody.addView(page, Ui.matchWrap());
        if (orderId == null || orderId.isEmpty()) {
            page.addView(Ui.body(this, Lang.t("trk.notFound"), 14f, Theme.INK_SOFT), Ui.matchWrap());
            return;
        }
        Api.track(orderId, new Api.OrderCb() {
            @Override public void on(Order o, Api.Res r) {
                if (o == null) {
                    page.addView(Ui.display(OrderActivity.this, Lang.t("trk.notFound"), 22f, Theme.INK), Ui.matchWrap());
                    return;
                }
                paint(o);
            }
        });
    }

    private void paint(Order o) {
        page.removeAllViews();

        page.addView(Ui.kicker(this, placed ? Lang.t("ord.placed") : Lang.t("ord.status")), Ui.matchWrap());
        page.addView(Ui.spacer(this, 12));
        page.addView(Ui.display(this, Lang.t("ord.confirmed", "code", o.code()), 27f, Theme.INK), Ui.matchWrap());
        page.addView(Ui.spacer(this, 8));
        page.addView(Ui.body(this, Lang.t("ord.placedOn", "date", prettyDate(o.createdAt)), 12.5f, Theme.INK_SOFT), Ui.matchWrap());

        page.addView(Ui.spacer(this, 20));
        page.addView(steps(o.step()), Ui.matchWrap());

        page.addView(Ui.spacer(this, 22));
        page.addView(Ui.hairline(this), Ui.matchWrap());
        page.addView(Ui.spacer(this, 14));
        page.addView(Ui.label(this, Lang.t("ord.items")), Ui.matchWrap());
        page.addView(Ui.spacer(this, 8));
        for (OrderLine l : o.lines) {
            LinearLayout row = Ui.row(this);
            row.setPadding(0, dp(5), 0, dp(5));
            TextView n = Ui.body(this, l.productName + " × " + l.quantity, 13.5f, Theme.INK_SOFT);
            row.addView(n, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
            row.addView(Ui.money(this, l.price * l.quantity, 13f, Theme.INK));
            page.addView(row, Ui.matchWrap());
        }

        page.addView(Ui.spacer(this, 12));
        moneyRow(o, Lang.t("co.subtotal"), o.subtotal);
        moneyRow(o, Lang.t("co.delivery"), o.shipping);
        if (o.discount > 0) moneyRow(o, Lang.t("co.discount"), -o.discount);
        page.addView(Ui.spacer(this, 8));
        LinearLayout total = Ui.row(this);
        total.addView(Ui.display(this, Lang.t("co.total"), 17f, Theme.INK));
        total.addView(Ui.fill(this, 1));
        total.addView(Ui.money(this, o.totalAmount, 16f, Theme.INK));
        page.addView(total, Ui.matchWrap());

        if (!o.events.isEmpty()) {
            page.addView(Ui.spacer(this, 18));
            page.addView(Ui.hairline(this), Ui.matchWrap());
            page.addView(Ui.spacer(this, 14));
            page.addView(Ui.label(this, Lang.t("ord.timeline")), Ui.matchWrap());
            page.addView(Ui.spacer(this, 8));
            for (Order.Event e : o.events) {
                LinearLayout row = Ui.row(this);
                row.setPadding(0, dp(5), 0, dp(5));
                TextView s = Ui.body(this, Lang.t("status." + e.status), 13f, Theme.INK);
                row.addView(s, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
                row.addView(Ui.body(this, prettyDate(e.at), 11.5f, Theme.INK_MUTE));
                page.addView(row, Ui.matchWrap());
            }
        }

        page.addView(Ui.spacer(this, 16));
        page.addView(Ui.hairline(this), Ui.matchWrap());
        page.addView(Ui.spacer(this, 14));
        page.addView(Ui.body(this, Lang.t("ord.delivery"), 12.5f, Theme.INK_SOFT), Ui.matchWrap());
        if (!o.deliveryName.isEmpty()) {
            page.addView(Ui.body(this, o.deliveryName + " · " + o.deliveryCity, 12.5f, Theme.INK_MUTE), Ui.matchWrap());
        }
        page.addView(Ui.spacer(this, 10));
        page.addView(Ui.body(this, Lang.t("ord.note"), 11.5f, Theme.INK_MUTE), Ui.matchWrap());

        page.addView(Ui.spacer(this, 22));
        TextView keep = Ui.button(this, Lang.t("ord.keep"), true);
        keep.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                Nav.tab(OrderActivity.this, ShopActivity.class);
            }
        });
        page.addView(keep, Ui.matchWrap());
        page.addView(Ui.spacer(this, 10));
        TextView track = Ui.button(this, Lang.t("ord.track"), false);
        track.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                Intent i = new Intent(OrderActivity.this, TrackActivity.class);
                i.putExtra("code", orderId == null ? "" : orderId);
                startActivity(i);
            }
        });
        page.addView(track, Ui.matchWrap());
    }

    private void moneyRow(Order o, String label, int amount) {
        LinearLayout row = Ui.row(this);
        row.setPadding(0, dp(4), 0, dp(4));
        row.addView(Ui.body(this, label, 12.5f, Theme.INK_SOFT), new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        String text = amount == 0 ? Lang.t("co.free") : Ui.money(Math.abs(amount));
        row.addView(Ui.body(this, (amount < 0 ? "− " : "") + text, 12.5f, Theme.INK));
        page.addView(row, Ui.matchWrap());
    }

    private View steps(int now) {
        String[] keys = {"status.placed", "status.confirmed", "status.packed", "status.shipped", "status.delivered"};
        LinearLayout row = Ui.row(this);
        for (int i = 0; i < 5; i++) {
            LinearLayout col = Ui.column(this);
            col.setGravity(Gravity.CENTER_HORIZONTAL);
            View dot = new View(this);
            boolean done = i < now;
            boolean isNow = i == now;
            dot.setBackground(Theme.oval(this, done || isNow ? Theme.ACCENT : Theme.LINE));
            col.addView(dot, new LinearLayout.LayoutParams(dp(9), dp(9)));
            TextView t = Ui.text(this, Lang.t(keys[i]), 10f, done || isNow ? Theme.INK : Theme.INK_MUTE, Theme.body(this));
            LinearLayout.LayoutParams tlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            tlp.topMargin = dp(7);
            col.addView(t, tlp);
            row.addView(col, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
            if (i < 3) {
                View line = new View(this);
                line.setBackgroundColor(i < now ? Theme.ACCENT : Theme.LINE_SOFT);
                LinearLayout.LayoutParams llp = new LinearLayout.LayoutParams(dp(18), Math.max(1, dp(0.8f)));
                llp.bottomMargin = dp(18);
                row.addView(line, llp);
            }
        }
        return row;
    }

    private String prettyDate(String iso) {
        try {
            java.text.SimpleDateFormat in = new java.text.SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", java.util.Locale.US);
            in.setTimeZone(java.util.TimeZone.getTimeZone("UTC"));
            java.util.Date d = in.parse(iso.substring(0, Math.min(19, iso.length())));
            java.text.SimpleDateFormat out = new java.text.SimpleDateFormat(
                    Lang.ar() ? "d MMMM yyyy" : "d MMM yyyy", Lang.ar() ? new java.util.Locale("ar") : java.util.Locale.US);
            return out.format(d);
        } catch (Exception e) {
            return iso;
        }
    }
}
