package app.kayan.store;

import android.content.Intent;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

/** The same fields the site collects, the same zones, coupons and endpoint. */
public class CheckoutActivity extends BaseActivity {

    private static final Pattern EMAIL = Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]{2,}$");

    private EditText name, email, address, city, phone, couponField;
    private TextView error;
    private TextView placeBtn;
    private TextView couponMsg;
    private LinearLayout summary;
    private LinearLayout page;
    private LinearLayout zoneRow;
    private LinearLayout totals;
    private TextView etaText;

    private final List<Api.Zone> zones = new ArrayList<>();
    private Api.Zone zone;
    private int discount = 0;
    private String appliedCode = "";

    @Override protected void onCreate(android.os.Bundle state) {
        showBack = true;
        super.onCreate(state);
    }

    @Override protected void onBuild() {
        page = Ui.column(this);
        page.setPaddingRelative(dp(18), dp(6), dp(18), dp(24));
        scrollBody.addView(page, Ui.matchWrap());

        page.addView(Ui.display(this, Lang.t("co.title"), 35f, Theme.INK), Ui.matchWrap());
        page.addView(Ui.spacer(this, 4));
        page.addView(Ui.body(this, Lang.t("co.orderNote"), 12f, Theme.INK_MUTE), Ui.matchWrap());
        page.addView(Ui.spacer(this, 18));

        name = Ui.field(this, Lang.t("co.name"));
        email = Ui.emailField(this, Lang.t("co.email"));
        address = Ui.field(this, Lang.t("co.address"));
        city = Ui.field(this, Lang.t("co.city"));
        phone = Ui.phoneField(this, Lang.t("co.phone"));

        name.setText(Store.userName());
        email.setText(Store.userEmail());

        addField(name);
        addField(email);
        addField(address);
        addField(city);
        addField(phone);

        page.addView(Ui.spacer(this, 6));
        page.addView(Ui.label(this, Lang.t("co.zone")), Ui.matchWrap());
        page.addView(Ui.spacer(this, 8));
        HorizontalScrollView scroller = new HorizontalScrollView(this);
        scroller.setHorizontalScrollBarEnabled(false);
        zoneRow = Ui.row(this);
        scroller.addView(zoneRow, Ui.matchWrap());
        page.addView(scroller, Ui.matchWrap());
        etaText = Ui.body(this, "", 11.5f, Theme.INK_MUTE);
        page.addView(Ui.spacer(this, 6));
        page.addView(etaText, Ui.matchWrap());

        page.addView(Ui.spacer(this, 14));
        page.addView(Ui.label(this, Lang.t("co.coupon")), Ui.matchWrap());
        page.addView(Ui.spacer(this, 8));
        LinearLayout couponLine = Ui.row(this);
        couponField = Ui.field(this, "KAYAN10");
        couponLine.addView(couponField, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        TextView apply = Ui.button(this, Lang.t("co.apply"), false);
        LinearLayout.LayoutParams alp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        alp.setMarginStart(dp(8));
        couponLine.addView(apply, alp);
        page.addView(couponLine, Ui.matchWrap());
        couponMsg = Ui.body(this, "", 11.5f, Theme.INK_MUTE);
        page.addView(couponMsg, Ui.matchWrap());

        error = Ui.body(this, "", 12.5f, Theme.ACCENT);
        error.setVisibility(View.GONE);
        page.addView(error, Ui.matchWrap());

        page.addView(Ui.spacer(this, 18));
        page.addView(Ui.hairline(this), Ui.matchWrap());
        page.addView(Ui.spacer(this, 14));
        page.addView(Ui.label(this, Lang.t("co.summary")), Ui.matchWrap());
        page.addView(Ui.spacer(this, 10));
        summary = Ui.column(this);
        page.addView(summary, Ui.matchWrap());
        page.addView(Ui.spacer(this, 10));
        page.addView(Ui.hairline(this), Ui.matchWrap());
        page.addView(Ui.spacer(this, 10));
        totals = Ui.column(this);
        page.addView(totals, Ui.matchWrap());

        paintSummary();
        paintTotals();
        setSticky(placeBar());

        apply.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { applyCoupon(); }
        });
        city.setOnFocusChangeListener(new View.OnFocusChangeListener() {
            @Override public void onFocusChange(View v, boolean hasFocus) {
                if (!hasFocus) pickZoneForCity();
            }
        });

        Api.zones(new Api.ZonesCb() {
            @Override public void on(List<Api.Zone> list, Api.Res r) {
                zones.clear();
                zones.addAll(list);
                if (!zones.isEmpty()) {
                    zone = zones.get(0);
                    pickZoneForCity();
                }
                paintZones();
                paintTotals();
            }
        });
    }

    @Override protected void onKeyboardVisibilityChanged(boolean shown) {
        if (placeBtn != null) stickyBar.setVisibility(shown ? View.GONE : View.VISIBLE);
    }

    private void addField(EditText f) {
        TextView label = Ui.label(this, f.getHint().toString());
        if (f.getId() == View.NO_ID) f.setId(View.generateViewId());
        label.setLabelFor(f.getId());
        page.addView(label, Ui.matchWrap());
        page.addView(f, Ui.matchWrap());
        page.addView(Ui.spacer(this, 10));
    }

    private void paintZones() {
        if (zoneRow == null) return;
        zoneRow.removeAllViews();
        for (final Api.Zone z : zones) {
            boolean on = zone != null && zone.id.equals(z.id);
            TextView chip = Ui.text(this, z.name + " · " + Ui.money(z.fee), 12f,
                    on ? Theme.PAPER : Theme.INK, Theme.bodyStrong(this));
            chip.setGravity(Gravity.CENTER);
            chip.setMinHeight(dp(48));
            chip.setPadding(dp(12), dp(8), dp(12), dp(8));
            chip.setBackground(Theme.outline(this, on ? Theme.INK : Theme.PAPER3, on ? Theme.INK : Theme.LINE, 1f, 0));
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            lp.setMarginEnd(dp(8));
            chip.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    zone = z;
                    paintZones();
                    paintTotals();
                }
            });
            zoneRow.addView(chip, lp);
        }
    }

    /** The zone the typed city falls in, so the fee is right before anything is sent. */
    private void pickZoneForCity() {
        if (zones.isEmpty()) return;
        String typed = city.getText().toString().trim().toLowerCase();
        if (typed.isEmpty()) return;
        for (Api.Zone z : zones) {
            if (z.name.toLowerCase().contains(typed) || typed.contains(z.name.toLowerCase())) {
                zone = z;
                paintZones();
                paintTotals();
                return;
            }
        }
    }

    private int subtotal() { return Store.cartTotal(); }

    private int shipping() {
        if (zone == null) return 0;
        if (zone.freeOver >= 0 && subtotal() >= zone.freeOver) return 0;
        return zone.fee;
    }

    private int total() { return Math.max(0, subtotal() - discount + shipping()); }

    private void paintTotals() {
        if (totals == null) return;
        totals.removeAllViews();
        totals.addView(line(Lang.t("co.subtotal"), Ui.money(subtotal()), Theme.INK), Ui.matchWrap());
        String ship = zone == null ? "—" : (shipping() == 0 ? Lang.t("co.free") : Ui.money(shipping()));
        totals.addView(line(Lang.t("co.delivery"), ship, Theme.INK), Ui.matchWrap());
        if (discount > 0) totals.addView(line(Lang.t("co.discount"), "− " + Ui.money(discount), Theme.ACCENT), Ui.matchWrap());
        totals.addView(Ui.spacer(this, 8));
        totals.addView(line(Lang.t("co.total"), Ui.money(total()), Theme.INK, 16f), Ui.matchWrap());
        if (etaText != null) {
            etaText.setText(zone == null ? "" : Lang.t("co.eta", "min", String.valueOf(zone.etaMin), "max", String.valueOf(zone.etaMax)));
        }
        if (placeBtn != null) placeBtn.setText(Lang.t("co.place") + " · " + Ui.money(total()));
    }

    private View line(String label, String value, int color) {
        return line(label, value, color, 13f);
    }

    private View line(String label, String value, int color, float size) {
        LinearLayout row = Ui.row(this);
        row.setPadding(0, dp(4), 0, dp(4));
        row.addView(Ui.body(this, label, size - 0.5f, Theme.INK_SOFT), new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        row.addView(Ui.text(this, value, size, color, Theme.bodyStrong(this)));
        return row;
    }

    private void paintSummary() {
        summary.removeAllViews();
        List<CartItem> items = Store.cart();
        if (items.isEmpty()) {
            summary.addView(Ui.body(this, Lang.t("co.emptyBag"), 13f, Theme.INK_SOFT), Ui.matchWrap());
            return;
        }
        for (CartItem i : items) {
            LinearLayout row = Ui.row(this);
            row.setPadding(0, dp(4), 0, dp(4));
            TextView n = Ui.body(this, i.displayName() + " × " + i.qty, 13f, Theme.INK_SOFT);
            row.addView(n, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
            row.addView(Ui.money(this, i.price * i.qty, 12.5f, Theme.INK));
            summary.addView(row, Ui.matchWrap());
        }
    }

    private void applyCoupon() {
        final String code = couponField.getText().toString().trim();
        if (code.isEmpty()) {
            discount = 0;
            appliedCode = "";
            couponMsg.setText("");
            paintTotals();
            return;
        }
        Api.coupon(code, subtotal(), new Api.Cb() {
            @Override public void on(Api.Res r) {
                boolean valid = r.ok && r.json != null && r.json.optBoolean("valid", false);
                if (valid) {
                    discount = (int) Math.round(r.json.optDouble("discount", 0));
                    appliedCode = r.json.optString("code", code).toUpperCase();
                    couponMsg.setText(Lang.t("co.couponOk"));
                } else {
                    discount = 0;
                    appliedCode = "";
                    couponMsg.setText(Lang.t("co.couponBad"));
                }
                paintTotals();
            }
        });
    }

    private View placeBar() {
        LinearLayout bar = Ui.row(this);
        bar.setPaddingRelative(dp(18), dp(10), dp(18), dp(12));
        placeBtn = Ui.button(this, Lang.t("co.place") + " · " + Ui.money(total()), true);
        placeBtn.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { submit(); }
        });
        bar.addView(placeBtn, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        return bar;
    }

    private void submit() {
        String n = name.getText().toString().trim();
        String e = email.getText().toString().trim();
        String a = address.getText().toString().trim();
        String c = city.getText().toString().trim();
        String p = phone.getText().toString().trim();
        String digits = p.replaceAll("[^0-9]", "");

        if (n.length() < 3) { bad(Lang.t("co.errName")); return; }
        if (!EMAIL.matcher(e).matches()) { bad(Lang.t("co.errEmail")); return; }
        if (a.length() < 6) { bad(Lang.t("co.errAddress")); return; }
        if (c.length() < 2) { bad(Lang.t("co.errCity")); return; }
        if (digits.length() < 8) { bad(Lang.t("co.errPhone")); return; }

        List<CartItem> items = Store.cart();
        if (items.isEmpty()) { bad(Lang.t("co.emptyBag")); return; }

        JSONObject payload = new JSONObject();
        try {
            payload.put("username", n);
            payload.put("email", e);
            payload.put("address", a);
            payload.put("city", c);
            payload.put("phone", p);
            if (zone != null) payload.put("zoneId", zone.id);
            if (!appliedCode.isEmpty()) payload.put("couponCode", appliedCode);
            JSONArray arr = new JSONArray();
            for (CartItem i : items) {
                JSONObject o = new JSONObject();
                o.put("productId", i.id);
                if (!i.variantId.isEmpty()) o.put("variantId", i.variantId);
                o.put("quantity", i.qty);
                arr.put(o);
            }
            payload.put("items", arr);
        } catch (Exception ignored) {
        }

        placeBtn.setEnabled(false);
        placeBtn.setText(Lang.t("co.placing"));
        Api.checkout(payload, new Api.Cb() {
            @Override public void on(Api.Res r) {
                if (placeBtn != null) {
                    placeBtn.setEnabled(true);
                    placeBtn.setText(Lang.t("co.place") + " · " + Ui.money(total()));
                }
                String orderId = r.json == null ? "" : r.json.optString("orderId", "");
                if (!r.ok || orderId.isEmpty()) {
                    String msg = r.status == 0 ? Lang.t("co.errNetwork") : r.message(Lang.t("co.errGeneric"));
                    if (r.json != null && r.json.optJSONObject("errors") != null) {
                        JSONObject errs = r.json.optJSONObject("errors");
                        String bag = errs.optString("bag", "");
                        if (!bag.isEmpty()) msg = bag;
                    }
                    bad(msg);
                    return;
                }
                Store.setLastOrder(orderId);
                Store.setSession(Store.token(), name.getText().toString().trim(), email.getText().toString().trim());
                Store.setCart(new ArrayList<CartItem>());
                Intent i = new Intent(CheckoutActivity.this, OrderActivity.class);
                i.putExtra("id", orderId);
                i.putExtra("placed", true);
                startActivity(i);
                finish();
            }
        });
    }

    private void bad(String msg) {
        error.setText(msg);
        error.setVisibility(View.VISIBLE);
    }
}
