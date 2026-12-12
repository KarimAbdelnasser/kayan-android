package app.kayan.store;

import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

/** One piece: gallery, price, stock, quantity, add to bag, and its department. */
public class ProductActivity extends BaseActivity {

    private Product product;
    private List<Product> all = new ArrayList<>();
    private int qty = 1;
    private int shot = 0;
    private LinearLayout page;
    private LinearLayout galleryRow;
    private LinearLayout relatedBlock;
    private TextView addBtn;
    private TextView qtyVal;
    private TextView priceView;
    private TextView stockView;
    private Product.Variant chosen;
    private LinearLayout variantRow;
    private LinearLayout reviewsBlock;
    private String productId = "";

    @Override protected void onCreate(Bundle b) {
        showBack = true;
        productId = getIntent().getStringExtra("id");
        super.onCreate(b);
    }

    @Override protected void onBuild() {
        page = Ui.column(this);
        scrollBody.addView(page, Ui.matchWrap());
        load();
    }

    private void load() {
        if (productId == null || productId.isEmpty()) {
            missing();
            return;
        }
        Api.product(productId, new Api.ProductCb() {
            @Override public void on(Product p, Api.Res r) {
                if (p == null || p.id == null || p.id.isEmpty()) {
                    missing();
                    return;
                }
                product = p;
                paint();
                Api.products(new Api.ProductsCb() {
                    @Override public void on(List<Product> list, Api.Res res) {
                        all = list;
                        paintRelated();
                    }
                });
            }
        });
    }

    private void missing() {
        LinearLayout box = Ui.column(this);
        box.setPaddingRelative(dp(18), dp(40), dp(18), dp(40));
        box.addView(Ui.display(this, Lang.t("pdp.notFound"), 26f, Theme.INK), Ui.matchWrap());
        box.addView(Ui.spacer(this, 10));
        box.addView(Ui.body(this, Lang.t("pdp.notFoundBody"), 14f, Theme.INK_SOFT), Ui.matchWrap());
        box.addView(Ui.spacer(this, 18));
        TextView b = Ui.button(this, Lang.t("pdp.browse"), false);
        b.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { Nav.tab(ProductActivity.this, ShopActivity.class); }
        });
        box.addView(b, Ui.matchWrap());
        page.addView(box, Ui.matchWrap());
    }

    private void paint() {
        page.removeAllViews();
        Cat cat = product.cat();

        final AspectFrame plate = new AspectFrame(this).ratio(1.2f);
        plate.setBackgroundColor(Theme.PAPER2);
        final ImageView img = new ImageView(this);
        img.setScaleType(ImageView.ScaleType.CENTER_CROP);
        plate.addView(img, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
        Img.into(img, product, shot == 1);
        page.addView(plate, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        LinearLayout dots = Ui.row(this);
        dots.setPaddingRelative(dp(18), dp(10), dp(18), 0);
        galleryRow = dots;
        page.addView(dots, Ui.matchWrap());

        LinearLayout info = Ui.column(this);
        info.setPaddingRelative(dp(18), dp(16), dp(18), dp(24));
        page.addView(info, Ui.matchWrap());

        TextView crumb = Ui.text(this, Lang.t("nav.shop").toUpperCase(Lang.ar() ? new java.util.Locale("ar") : java.util.Locale.US)
                + " / " + cat.displayName().toUpperCase(Lang.ar() ? new java.util.Locale("ar") : java.util.Locale.US),
                9.5f, Theme.INK_SOFT, Theme.bodyStrong(this));
        crumb.setLetterSpacing(0.14f);
        info.addView(crumb, Ui.matchWrap());

        info.addView(Ui.spacer(this, 10));
        info.addView(Ui.display(this, product.displayName(), 26f, Theme.INK), Ui.matchWrap());
        info.addView(Ui.spacer(this, 8));
        if (chosen == null && !product.variants.isEmpty()) chosen = firstAvailable();
        priceView = Ui.money(this, priceNow(), 15f, Theme.INK);
        info.addView(priceView, Ui.matchWrap());
        info.addView(Ui.spacer(this, 8));
        stockView = Ui.body(this, stockTextNow(), 12.5f, stockNow() > 5 ? Theme.INK_SOFT : Theme.ACCENT);
        info.addView(stockView, Ui.matchWrap());

        if (!product.variants.isEmpty()) {
            info.addView(Ui.spacer(this, 14));
            info.addView(Ui.label(this, Lang.t("pdp.choose")), Ui.matchWrap());
            info.addView(Ui.spacer(this, 8));
            HorizontalScrollView scroller = new HorizontalScrollView(this);
            scroller.setHorizontalScrollBarEnabled(false);
            variantRow = Ui.row(this);
            scroller.addView(variantRow, Ui.matchWrap());
            info.addView(scroller, Ui.matchWrap());
            paintVariants();
        }

        info.addView(Ui.spacer(this, 16));
        info.addView(Ui.hairline(this), Ui.matchWrap());
        info.addView(Ui.spacer(this, 16));

        TextView desc = Ui.body(this, product.displayDesc(), 14.5f, Theme.INK);
        desc.setLineSpacing(dp(4), 1f);
        info.addView(desc, Ui.matchWrap());

        info.addView(Ui.spacer(this, 18));
        info.addView(Ui.body(this, Lang.t("bag.cod"), 12f, Theme.INK_MUTE), Ui.matchWrap());

        reviewsBlock = Ui.column(this);
        info.addView(Ui.spacer(this, 22));
        info.addView(Ui.hairline(this), Ui.matchWrap());
        info.addView(Ui.spacer(this, 14));
        info.addView(reviewsBlock, Ui.matchWrap());
        loadReviews();

        relatedBlock = Ui.column(this);
        relatedBlock.setPaddingRelative(dp(18), 0, dp(18), dp(28));
        // a sticky buy bar floats over the page, so the last block ends above it
        page.setPaddingRelative(0, 0, 0, dp(96));
        page.addView(relatedBlock, Ui.matchWrap());

        paintGallery();

        if (product.count <= 0) {
            TextView out = Ui.button(this, Lang.t("pdp.out"), true);
            out.setEnabled(false);
            out.setAlpha(0.45f);
            setSticky(out);
        } else {
            setSticky(buyBar());
        }
    }

    private View buyBar() {
        LinearLayout bar = Ui.row(this);
        bar.setPaddingRelative(dp(18), dp(10), dp(18), dp(12));

        LinearLayout stepper = Ui.row(this);
        stepper.setBackground(Theme.outline(this, Theme.PAPER3, Theme.LINE, 1f, 999));
        stepper.setPaddingRelative(dp(4), dp(4), dp(4), dp(4));
        View dec = stepButton(IconView.MINUS);
        View inc = stepButton(IconView.PLUS);
        qtyVal = Ui.strong(this, String.valueOf(qty), 13f, Theme.INK);
        qtyVal.setGravity(Gravity.CENTER);
        stepper.addView(dec, new LinearLayout.LayoutParams(dp(30), dp(30)));
        stepper.addView(qtyVal, new LinearLayout.LayoutParams(dp(26), dp(30)));
        stepper.addView(inc, new LinearLayout.LayoutParams(dp(30), dp(30)));
        LinearLayout.LayoutParams slp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        slp.setMarginEnd(dp(10));
        bar.addView(stepper, slp);

        addBtn = Ui.button(this, Lang.t("pdp.add") + " · " + Ui.money(priceNow() * qty), true);
        addBtn.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                if (!product.variants.isEmpty() && chosen != null) Store.addVariant(product, chosen, qty);
                else Store.add(product, qty);
                refreshBag();
                Ui.toast(ProductActivity.this, Lang.ar() ? "اتضاف للشنطة" : "Added to bag");
                startActivity(new android.content.Intent(ProductActivity.this, CartActivity.class));
            }
        });
        bar.addView(addBtn, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        return bar;
    }

    private View stepButton(int icon) {
        FrameLayout f = new FrameLayout(this);
        IconView iv = new IconView(this).icon(icon).color(Theme.INK).weight(1.9f);
        f.addView(iv, new FrameLayout.LayoutParams(dp(14), dp(14), Gravity.CENTER));
        f.setClickable(true);
        f.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                qty = icon == IconView.PLUS ? Math.min(99, qty + 1) : Math.max(1, qty - 1);
                if (qtyVal != null) qtyVal.setText(String.valueOf(qty));
                if (addBtn != null && product != null) {
                    addBtn.setText(Lang.t("pdp.add") + " · " + Ui.money(priceNow() * qty));
                }
            }
        });
        return f;
    }

    private void paintGallery() {
        if (galleryRow == null) return;
        galleryRow.removeAllViews();
        for (int i = 0; i < 2; i++) {
            final int idx = i;
            FrameLayout thumb = new FrameLayout(this);
            thumb.setBackground(Theme.outline(this, Theme.PAPER2, i == shot ? Theme.INK : Theme.LINE_SOFT, i == shot ? 1.5f : 1f, 3));
            ImageView iv = new ImageView(this);
            iv.setScaleType(ImageView.ScaleType.CENTER_CROP);
            thumb.addView(iv, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));
            Img.into(iv, product, i == 1);
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(dp(58), dp(72));
            lp.setMarginEnd(dp(8));
            thumb.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    shot = idx;
                    paint();
                }
            });
            galleryRow.addView(thumb, lp);
        }
    }

    private void paintRelated() {
        if (relatedBlock == null || product == null) return;
        relatedBlock.removeAllViews();
        List<Product> sibs = new ArrayList<>();
        for (Product p : all) {
            if (p.category.equals(product.category) && !p.id.equals(product.id)) sibs.add(p);
            if (sibs.size() == 4) break;
        }
        if (sibs.isEmpty()) return;
        relatedBlock.addView(Ui.hairline(this), Ui.matchWrap());
        relatedBlock.addView(Ui.spacer(this, 18));
        relatedBlock.addView(Ui.display(this, Lang.t("pdp.related", "dept", product.cat().displayName()), 20f, Theme.INK), Ui.matchWrap());
        relatedBlock.addView(Ui.spacer(this, 14));
        TwoColGrid grid = new TwoColGrid(this);
        for (Product p : sibs) {
            grid.addView(new ProductCard(this, p, new ProductCard.Listener() {
                @Override public void onOpen(Product p) {
                    productId = p.id;
                    shot = 0;
                    qty = 1;
                    load();
                }

                @Override public void onAdd(Product p) {
                    Store.add(p, 1);
                    refreshBag();
                    Ui.toast(ProductActivity.this, Lang.ar() ? "اتضاف للشنطة" : "Added to bag");
                }

                @Override public void onWish(Product p) {
                    boolean on = Store.toggleWish(p.id);
                    Ui.toast(ProductActivity.this, Lang.t(on ? "wish.saved" : "wish.removed"));
                    paintRelated();
                }
            }));
        }
        relatedBlock.addView(grid, Ui.matchWrap());
    }

    /* ---------- variants ---------- */
    private Product.Variant firstAvailable() {
        for (Product.Variant v : product.variants) if (v.stock > 0) return v;
        return product.variants.isEmpty() ? null : product.variants.get(0);
    }

    private int stockNow() {
        return chosen == null ? product.count : chosen.stock;
    }

    private int priceNow() {
        return chosen == null ? product.price : chosen.price;
    }

    private String stockTextNow() {
        int n = stockNow();
        if (n <= 0) return Lang.t("pdp.out");
        if (n <= 5) return Lang.t("pdp.low", "n", String.valueOf(n));
        return Lang.t("pdp.stock", "n", String.valueOf(n));
    }

    private void paintVariants() {
        if (variantRow == null) return;
        variantRow.removeAllViews();
        for (final Product.Variant v : product.variants) {
            boolean on = chosen != null && chosen.id.equals(v.id);
            TextView chip = Ui.text(this, v.label + (v.stock <= 0 ? " · " + Lang.t("pdp.out") : ""),
                    12.5f, on ? Theme.PAPER : Theme.INK, Theme.bodyStrong(this));
            chip.setGravity(Gravity.CENTER);
            chip.setPadding(dp(14), dp(9), dp(14), dp(9));
            chip.setBackground(Theme.outline(this, on ? Theme.INK : Theme.PAPER3, on ? Theme.INK : Theme.LINE, 1f, 999));
            if (v.stock <= 0) chip.setAlpha(0.4f);
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            lp.setMarginEnd(dp(8));
            chip.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View view) {
                    if (v.stock <= 0) return;
                    chosen = v;
                    paintVariants();
                    if (priceView != null) priceView.setText(Ui.money(priceNow()));
                    if (stockView != null) {
                        stockView.setText(stockTextNow());
                        stockView.setTextColor(stockNow() > 5 ? Theme.INK_SOFT : Theme.ACCENT);
                    }
                    if (addBtn != null) addBtn.setText(Lang.t("pdp.add") + " · " + Ui.money(priceNow() * qty));
                }
            });
            variantRow.addView(chip, lp);
        }
    }

    /* ---------- reviews ---------- */
    private void loadReviews() {
        if (reviewsBlock == null || product == null) return;
        Api.reviews(product.id, new Api.Cb() {
            @Override public void on(Api.Res r) {
                if (reviewsBlock == null) return;
                reviewsBlock.removeAllViews();
                double avg = r.json == null ? 0 : r.json.optDouble("rating", 0);
                int count = r.json == null ? 0 : r.json.optInt("count", 0);
                String head = Lang.t("pdp.reviews");
                if (count > 0) head = head + "  " + stars(avg) + "  " + count;
                reviewsBlock.addView(Ui.label(this_(), head), Ui.matchWrap());
                reviewsBlock.addView(Ui.spacer(this_(), 8));
                if (count == 0) {
                    reviewsBlock.addView(Ui.body(this_(), Lang.t("pdp.noReviews"), 12.5f, Theme.INK_SOFT), Ui.matchWrap());
                    return;
                }
                org.json.JSONArray arr = r.json.optJSONArray("reviews");
                if (arr == null) return;
                for (int i = 0; i < arr.length() && i < 5; i++) {
                    org.json.JSONObject o = arr.optJSONObject(i);
                    if (o == null) continue;
                    String who = o.optString("author", "");
                    if (o.optBoolean("verified", false)) who = who + " · " + Lang.t("pdp.verified");
                    reviewsBlock.addView(Ui.body(this_(), stars(o.optDouble("rating", 0)) + "  " + who, 12f, Theme.INK_MUTE), Ui.matchWrap());
                    String title = o.optString("title", "");
                    if (!title.isEmpty()) reviewsBlock.addView(Ui.strong(this_(), title, 13.5f, Theme.INK), Ui.matchWrap());
                    reviewsBlock.addView(Ui.body(this_(), o.optString("body", ""), 13f, Theme.INK_SOFT), Ui.matchWrap());
                    reviewsBlock.addView(Ui.spacer(this_(), 12));
                }
            }
        });
    }

    private android.content.Context this_() { return ProductActivity.this; }

    private String stars(double n) {
        int full = (int) Math.round(n);
        StringBuilder b = new StringBuilder();
        for (int i = 0; i < 5; i++) b.append(i < full ? "\u2605" : "\u2606");
        return b.toString();
    }
}
