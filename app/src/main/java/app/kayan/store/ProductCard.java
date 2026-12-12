package app.kayan.store;

import android.content.Context;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

/** One product plate: image, stock note, save and add controls, name and price. */
public class ProductCard extends LinearLayout {

    public interface Listener {
        void onOpen(Product p);
        void onAdd(Product p);
        void onWish(Product p);
    }

    private final Product product;
    private final IconView wish;
    private final Listener listener;

    public ProductCard(Context c, final Product p, final Listener l) {
        super(c);
        this.product = p;
        this.listener = l;
        setOrientation(VERTICAL);

        AspectFrame plate = new AspectFrame(c).ratio(1.25f);
        plate.setBackground(Theme.outline(c, Theme.PAPER2, Theme.LINE_SOFT, 1f, 3));

        ImageView img = new ImageView(c);
        img.setScaleType(ImageView.ScaleType.CENTER_CROP);
        plate.addView(img, new FrameLayout.LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT));
        Img.into(img, p, false);

        LinearLayout controls = new LinearLayout(c);
        controls.setOrientation(VERTICAL);
        controls.setGravity(Gravity.END);
        FrameLayout.LayoutParams clp = new FrameLayout.LayoutParams(
                LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT, Gravity.TOP | Gravity.END);
        clp.setMargins(0, Theme.dp(c, 8), Theme.dp(c, 8), 0);
        plate.addView(controls, clp);

        if (p.count > 0) {
            FrameLayout add = circle(c, IconView.PLUS, Theme.INK);
            add.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    if (l != null) l.onAdd(p);
                }
            });
            LinearLayout.LayoutParams alp = new LinearLayout.LayoutParams(Theme.dp(c, 34), Theme.dp(c, 34));
            alp.bottomMargin = Theme.dp(c, 8);
            controls.addView(add, alp);
        }

        wish = new IconView(c).icon(IconView.HEART).weight(1.5f);
        FrameLayout wishWrap = new FrameLayout(c);
        wishWrap.setBackground(Theme.oval(c, Theme.PAPER3));
        wishWrap.addView(wish, new FrameLayout.LayoutParams(Theme.dp(c, 17), Theme.dp(c, 17), Gravity.CENTER));
        wishWrap.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                if (l != null) l.onWish(p);
            }
        });
        controls.addView(wishWrap, new LinearLayout.LayoutParams(Theme.dp(c, 34), Theme.dp(c, 34)));
        paintWish();

        if (p.count <= 0) {
            TextView out = Ui.text(c, Lang.t("pdp.out"), 9.5f, Theme.INK, Theme.bodyStrong(c));
            out.setBackground(Theme.round(c, Theme.PAPER3, 3));
            out.setPadding(Theme.dp(c, 6), Theme.dp(c, 3), Theme.dp(c, 6), Theme.dp(c, 3));
            FrameLayout.LayoutParams olp = new FrameLayout.LayoutParams(
                    LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT, Gravity.BOTTOM | Gravity.START);
            olp.setMargins(Theme.dp(c, 8), 0, 0, Theme.dp(c, 8));
            plate.addView(out, olp);
        } else if (p.count <= 5) {
            TextView low = Ui.text(c, Lang.t("pdp.low", "n", String.valueOf(p.count)), 9.5f, Theme.ACCENT, Theme.bodyStrong(c));
            low.setBackground(Theme.round(c, Theme.PAPER3, 3));
            low.setPadding(Theme.dp(c, 6), Theme.dp(c, 3), Theme.dp(c, 6), Theme.dp(c, 3));
            FrameLayout.LayoutParams olp = new FrameLayout.LayoutParams(
                    LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT, Gravity.BOTTOM | Gravity.START);
            olp.setMargins(Theme.dp(c, 8), 0, 0, Theme.dp(c, 8));
            plate.addView(low, olp);
        }

        plate.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                if (l != null) l.onOpen(p);
            }
        });
        addView(plate, new LinearLayout.LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT));

        LinearLayout meta = Ui.column(c);
        meta.setPadding(0, Theme.dp(c, 9), 0, 0);
        TextView name = Ui.display(c, p.displayName(), 14.5f, Theme.INK);
        name.setMaxLines(2);
        meta.addView(name, new LinearLayout.LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT));
        LinearLayout foot = Ui.row(c);
        foot.setPadding(0, Theme.dp(c, 4), 0, 0);
        TextView cat = Ui.text(c, p.cat().displayName().toUpperCase(Lang.ar() ? new java.util.Locale("ar") : java.util.Locale.US),
                9f, Theme.INK_SOFT, Theme.body(c));
        cat.setLetterSpacing(0.12f);
        foot.addView(cat, new LinearLayout.LayoutParams(0, LayoutParams.WRAP_CONTENT, 1f));
        foot.addView(Ui.money(c, p.price, 12f, Theme.INK));
        meta.addView(foot, new LinearLayout.LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT));
        addView(meta, new LinearLayout.LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT));
    }

    private FrameLayout circle(Context c, int icon, int color) {
        FrameLayout f = new FrameLayout(c);
        f.setBackground(Theme.oval(c, Theme.PAPER3));
        IconView iv = new IconView(c).icon(icon).color(color).weight(1.9f);
        f.addView(iv, new FrameLayout.LayoutParams(Theme.dp(c, 15), Theme.dp(c, 15), Gravity.CENTER));
        f.setClickable(true);
        return f;
    }

    public void paintWish() {
        boolean on = Store.wished(product.id);
        wish.color(on ? Theme.ACCENT : Theme.INK).filled(on).weight(on ? 0f : 1.5f);
        wish.invalidate();
    }

    public Product product() {
        return product;
    }
}
