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
        plate.setBackground(Theme.round(c, Theme.PAPER2, 0));

        ImageView img = new ImageView(c);
        img.setScaleType(ImageView.ScaleType.CENTER_CROP);
        plate.addView(img, new FrameLayout.LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT));
        Img.into(img, p, false);

        LinearLayout controls = new LinearLayout(c);
        controls.setOrientation(VERTICAL);
        controls.setGravity(Gravity.END);
        FrameLayout.LayoutParams clp = new FrameLayout.LayoutParams(
                LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT, Gravity.TOP | Gravity.END);
        clp.topMargin = Theme.dp(c, 4);
        clp.setMarginEnd(Theme.dp(c, 4));
        plate.addView(controls, clp);

        if (p.count > 0) {
            FrameLayout add = circle(c, IconView.PLUS, Theme.INK);
            add.setContentDescription((Lang.ar() ? "أضف للحقيبة: " : "Add to bag: ") + p.displayName());
            add.setOnClickListener(new OnClickListener() {
                @Override public void onClick(View v) {
                    if (l != null) l.onAdd(p);
                }
            });
            LinearLayout.LayoutParams alp = new LinearLayout.LayoutParams(Theme.dp(c, 48), Theme.dp(c, 48));
            alp.bottomMargin = Theme.dp(c, 4);
            controls.addView(add, alp);
        }

        wish = new IconView(c).icon(IconView.HEART).weight(1.5f);
        FrameLayout wishWrap = new FrameLayout(c);
        wishWrap.setBackground(Theme.round(c, Theme.PAPER, 0));
        wishWrap.addView(wish, new FrameLayout.LayoutParams(Theme.dp(c, 17), Theme.dp(c, 17), Gravity.CENTER));
        wishWrap.setContentDescription(Lang.ar() ? "المفضلة" : "Wishlist");
        wishWrap.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                if (l != null) l.onWish(p);
            }
        });
        controls.addView(wishWrap, new LinearLayout.LayoutParams(Theme.dp(c, 48), Theme.dp(c, 48)));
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

        plate.setContentDescription(p.displayName());
        plate.setOnClickListener(new OnClickListener() {
            @Override public void onClick(View v) {
                if (l != null) l.onOpen(p);
            }
        });
        addView(plate, new LinearLayout.LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT));

        LinearLayout meta = Ui.column(c);
        meta.addView(Ui.hairline(c));
        meta.addView(Ui.spacer(c, 9));
        TextView name = Ui.display(c, p.displayName(), 17f, Theme.INK);
        name.setMaxLines(2);
        meta.addView(name, new LinearLayout.LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT));
        meta.addView(Ui.spacer(c, 4));
        meta.addView(Ui.money(c, p.price, 13f, Theme.INK));
        addView(meta, new LinearLayout.LayoutParams(LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT));
    }

    private FrameLayout circle(Context c, int icon, int color) {
        FrameLayout f = new FrameLayout(c);
        f.setBackground(Theme.round(c, Theme.PAPER, 0));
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
