package app.kayan.store;

import android.content.Intent;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.List;

/** The bag: quantities, removal, subtotal, and the way to checkout. */
public class CartActivity extends BaseActivity {

    private LinearLayout list;
    private LinearLayout page;

    @Override protected void onCreate(Bundle b) {
        navIndex = 2;
        super.onCreate(b);
    }

    @Override protected void onBuild() {
        page = Ui.column(this);
        page.setPaddingRelative(dp(18), dp(10), dp(18), dp(26));
        scrollBody.addView(page, Ui.matchWrap());
        render();
    }

    @Override protected void onResume() {
        super.onResume();
        if (page != null) render();
    }

    private void render() {
        page.removeAllViews();
        List<CartItem> items = Store.cart();

        page.addView(Ui.display(this, Lang.t("bag.title"), 30f, Theme.INK), Ui.matchWrap());
        page.addView(Ui.spacer(this, 6));
        page.addView(Ui.body(this, Lang.t("bag.cod"), 12f, Theme.INK_MUTE), Ui.matchWrap());
        page.addView(Ui.spacer(this, 18));

        if (items.isEmpty()) {
            page.addView(Ui.hairline(this), Ui.matchWrap());
            page.addView(Ui.spacer(this, 24));
            page.addView(Ui.body(this, Lang.t("bag.empty"), 15f, Theme.INK_SOFT), Ui.matchWrap());
            page.addView(Ui.spacer(this, 18));
            TextView browse = Ui.button(this, Lang.t("bag.browse"), false);
            browse.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) { Nav.tab(CartActivity.this, ShopActivity.class); }
            });
            page.addView(browse, Ui.matchWrap());
            setStickyGone();
            return;
        }

        page.addView(Ui.hairline(this), Ui.matchWrap());
        for (CartItem item : items) {
            page.addView(line(item), Ui.matchWrap());
            page.addView(Ui.hairline(this), Ui.matchWrap());
        }

        page.addView(Ui.spacer(this, 18));
        page.addView(freeDeliveryProgress(), Ui.matchWrap());
        page.addView(Ui.spacer(this, 18));
        LinearLayout total = Ui.row(this);
        total.addView(Ui.display(this, Lang.t("bag.subtotal"), 17f, Theme.INK));
        total.addView(Ui.fill(this, 1));
        total.addView(Ui.money(this, Store.cartTotal(), 16f, Theme.INK));
        page.addView(total, Ui.matchWrap());
        page.addView(Ui.spacer(this, 8));
        page.addView(Ui.body(this, Lang.t("co.orderNote"), 11.5f, Theme.INK_MUTE), Ui.matchWrap());

        setSticky(checkoutBar());
    }

    /** Progress toward free delivery (EGP 1,500, matching the web store). */
    private View freeDeliveryProgress() {
        final int threshold = 1500;
        int total = Store.cartTotal();
        LinearLayout box = Ui.column(this);
        box.setBackground(Theme.outline(this, Theme.PAPER3, Theme.LINE_SOFT, 1f, 10));
        box.setPadding(dp(14), dp(12), dp(14), dp(12));
        String msg = total >= threshold
                ? Lang.t("bag.freeDone")
                : Lang.t("bag.freeLeft", "n", Ui.money(threshold - total));
        box.addView(Ui.strong(this, msg, 13f, total >= threshold ? Theme.DEEP : Theme.INK), Ui.matchWrap());
        box.addView(Ui.spacer(this, 8));
        LinearLayout track = Ui.row(this);
        track.setBackground(Theme.round(this, Theme.PAPER2, 999));
        float frac = Math.min(1f, total / (float) threshold);
        View fill = new View(this);
        fill.setBackground(Theme.round(this, total >= threshold ? Theme.DEEP : Theme.ACCENT, 999));
        track.addView(fill, new LinearLayout.LayoutParams(0, dp(6), Math.max(0.02f, frac)));
        track.addView(new View(this),
                new LinearLayout.LayoutParams(0, dp(6), 1f - Math.max(0.02f, frac)));
        box.addView(track, Ui.matchWrap());
        return box;
    }

    private void setStickyGone() {
        stickyBar.setVisibility(View.GONE);
        stickyBar.removeAllViews();
    }

    private View checkoutBar() {
        LinearLayout bar = Ui.row(this);
        bar.setPaddingRelative(dp(18), dp(10), dp(18), dp(12));
        TextView b = Ui.button(this, Lang.t("bag.checkout") + " · " + Ui.money(Store.cartTotal()), true);
        b.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                startActivity(new Intent(CartActivity.this, CheckoutActivity.class));
            }
        });
        bar.addView(b, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        return bar;
    }

    private View line(final CartItem item) {
        LinearLayout row = Ui.row(this);
        row.setPadding(0, dp(14), 0, dp(14));

        FrameLayout thumbWrap = new FrameLayout(this);
        thumbWrap.setBackground(Theme.outline(this, Theme.PAPER2, Theme.LINE_SOFT, 1f, 3));
        ImageView img = new ImageView(this);
        img.setScaleType(ImageView.ScaleType.CENTER_CROP);
        thumbWrap.addView(img, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        Product probe = new Product();
        probe.name = item.name;
        probe.photo = "";
        Img.into(img, probe, false);
        LinearLayout.LayoutParams tlp = new LinearLayout.LayoutParams(dp(66), dp(82));
        tlp.setMarginEnd(dp(12));
        row.addView(thumbWrap, tlp);

        LinearLayout body = Ui.column(this);
        body.addView(Ui.display(this, item.displayName(), 15f, Theme.INK), Ui.matchWrap());
        TextView price = Ui.money(this, item.price, 12.5f, Theme.INK_SOFT);
        price.setPadding(0, dp(3), 0, 0);
        body.addView(price, Ui.matchWrap());

        LinearLayout qtyRow = Ui.row(this);
        qtyRow.setPadding(0, dp(8), 0, 0);
        LinearLayout stepper = Ui.row(this);
        stepper.setBackground(Theme.outline(this, Theme.PAPER3, Theme.LINE, 1f, 999));
        stepper.setPaddingRelative(dp(3), dp(3), dp(3), dp(3));
        View dec = step(IconView.MINUS, item, -1);
        View inc = step(IconView.PLUS, item, 1);
        TextView qv = Ui.strong(this, String.valueOf(item.qty), 12.5f, Theme.INK);
        qv.setGravity(Gravity.CENTER);
        stepper.addView(dec, new LinearLayout.LayoutParams(dp(26), dp(26)));
        stepper.addView(qv, new LinearLayout.LayoutParams(dp(24), dp(26)));
        stepper.addView(inc, new LinearLayout.LayoutParams(dp(26), dp(26)));
        qtyRow.addView(stepper);

        TextView remove = Ui.text(this, Lang.t("bag.remove"), 11f, Theme.INK_MUTE, Theme.body(this));
        remove.setPadding(dp(12), 0, 0, 0);
        remove.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                Store.setQty(item.id, 0);
                refreshBag();
                render();
            }
        });
        qtyRow.addView(remove);
        body.addView(qtyRow, Ui.matchWrap());
        row.addView(body, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));

        TextView lineTotal = Ui.money(this, item.price * item.qty, 13f, Theme.INK);
        row.addView(lineTotal);
        return row;
    }

    private View step(int icon, final CartItem item, final int delta) {
        FrameLayout f = new FrameLayout(this);
        IconView iv = new IconView(this).icon(icon).color(Theme.INK).weight(1.9f);
        f.addView(iv, new FrameLayout.LayoutParams(dp(13), dp(13), Gravity.CENTER));
        f.setClickable(true);
        f.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                int cap = item.count > 0 ? item.count : 99;
                int next = Math.max(0, Math.min(cap, item.qty + delta));
                Store.setQty(item.id, next);
                refreshBag();
                render();
            }
        });
        return f;
    }
}
