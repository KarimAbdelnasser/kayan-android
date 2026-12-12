package app.kayan.store;

import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/** The whole shelf: search, department filters, two columns of plates. */
public class ShopActivity extends BaseActivity {

    private TwoColGrid grid;
    private FlowRow chipRow;
    private FlowRow sortRow;
    private String sort = "featured";
    private EditText search;
    private TextView countLine;
    private TextView empty;
    private List<Product> all = new ArrayList<>();
    private String category = "all";
    private String query = "";
    private boolean loaded = false;

    @Override protected void onCreate(Bundle b) {
        navIndex = 1;
        String cat = getIntent().getStringExtra("category");
        category = cat == null ? "all" : cat;
        super.onCreate(b);
    }

    @Override protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        String cat = intent.getStringExtra("category");
        if (cat != null) {
            category = cat;
            render();
        }
    }

    @Override protected void onBuild() {
        LinearLayout page = Ui.column(this);
        page.setPaddingRelative(dp(18), dp(8), dp(18), dp(26));
        scrollBody.addView(page, Ui.matchWrap());

        page.addView(Ui.label(this, "KAYAN / " + Lang.t("nav.shop")), Ui.matchWrap());
        page.addView(Ui.spacer(this, 16));
        page.addView(Ui.kicker(this, Lang.t("shop.eyebrow")), Ui.matchWrap());
        page.addView(Ui.spacer(this, 12));
        page.addView(Ui.display(this, Lang.t("shop.title.a"), 32f, Theme.INK), Ui.matchWrap());
        page.addView(Ui.display(this, Lang.t("shop.title.b"), 32f, Theme.ACCENT), Ui.matchWrap());
        page.addView(Ui.spacer(this, 12));
        TextView lede = Ui.body(this, Lang.t("shop.lede"), 13.5f, Theme.INK_SOFT);
        lede.setLineSpacing(dp(3), 1f);
        page.addView(lede, Ui.matchWrap());

        page.addView(Ui.spacer(this, 18));
        search = Ui.field(this, Lang.t("shop.search"));
        search.setSingleLine(true);
        search.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int a, int b, int c) { }

            @Override public void onTextChanged(CharSequence s, int a, int b, int c) {
                query = s.toString().trim().toLowerCase();
                render();
            }

            @Override public void afterTextChanged(Editable s) { }
        });
        page.addView(search, Ui.matchWrap());

        page.addView(Ui.spacer(this, 12));
        chipRow = new FlowRow(this).gap(8, 8);
        page.addView(chipRow, Ui.matchWrap());

        page.addView(Ui.spacer(this, 10));
        sortRow = new FlowRow(this).gap(8, 8);
        page.addView(sortRow, Ui.matchWrap());

        page.addView(Ui.spacer(this, 14));
        countLine = Ui.label(this, "");
        page.addView(countLine, Ui.matchWrap());

        page.addView(Ui.spacer(this, 12));
        grid = new TwoColGrid(this);
        page.addView(grid, Ui.matchWrap());

        empty = Ui.body(this, Lang.t("shop.empty"), 13.5f, Theme.INK_SOFT);
        empty.setVisibility(View.GONE);
        page.addView(empty, Ui.matchWrap());

        load();
    }

    private void load() {
        Api.products(new Api.ProductsCb() {
            @Override public void on(List<Product> list, Api.Res r) {
                loaded = true;
                all = list;
                render();
            }
        });
    }

    private void render() {
        if (grid == null) return;
        chips();
        List<Product> shown = new ArrayList<>();
        for (Product p : all) {
            if (!"all".equals(category) && !p.category.equals(category)) continue;
            if (!query.isEmpty()) {
                String hay = (p.name + " " + p.nameAr + " " + p.description + " " + p.descriptionAr + " " + p.category).toLowerCase();
                if (!hay.contains(query)) continue;
            }
            shown.add(p);
        }
        sortShown(shown);
        sortChips();
        grid.removeAllViews();
        for (Product p : shown) grid.addView(card(p));
        countLine.setText(Lang.t("shop.count", "n", String.valueOf(shown.size())));
        empty.setVisibility(shown.isEmpty() && loaded ? View.VISIBLE : View.GONE);
    }

    private void chips() {
        if (chipRow == null) return;
        chipRow.removeAllViews();
        chipRow.addView(chip(Lang.t("shop.all") + " " + all.size(), "all"), chipLp());
        for (Cat c : Cat.ALL) {
            int n = 0;
            for (Product p : all) if (p.category.equals(c.slug)) n++;
            chipRow.addView(chip(c.displayName() + " " + n, c.slug), chipLp());
        }
    }

    private ViewGroup.LayoutParams chipLp() {
        return new ViewGroup.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
    }

    private void sortShown(List<Product> shown) {
        if ("priceAsc".equals(sort)) {
            Collections.sort(shown, new Comparator<Product>() {
                @Override public int compare(Product a, Product b) { return a.price - b.price; }
            });
        } else if ("priceDesc".equals(sort)) {
            Collections.sort(shown, new Comparator<Product>() {
                @Override public int compare(Product a, Product b) { return b.price - a.price; }
            });
        } else if ("rating".equals(sort)) {
            Collections.sort(shown, new Comparator<Product>() {
                @Override public int compare(Product a, Product b) {
                    return Double.compare(b.rating, a.rating);
                }
            });
        } else if ("name".equals(sort)) {
            Collections.sort(shown, new Comparator<Product>() {
                @Override public int compare(Product a, Product b) {
                    return a.displayName().compareToIgnoreCase(b.displayName());
                }
            });
        }
    }

    private void sortChips() {
        if (sortRow == null) return;
        sortRow.removeAllViews();
        String[][] opts = {
                {"featured", "shop.sort.featured"}, {"priceAsc", "shop.sort.priceAsc"},
                {"priceDesc", "shop.sort.priceDesc"}, {"rating", "shop.sort.rating"},
                {"name", "shop.sort.name"}};
        for (final String[] o : opts) {
            TextView t = Ui.chip(this, Lang.t(o[1]), o[0].equals(sort));
            t.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    sort = o[0];
                    render();
                }
            });
            sortRow.addView(t, chipLp());
        }
    }

    private View chip(String label, final String slug) {
        TextView t = Ui.chip(this, label, slug.equals(category));
        t.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                category = slug;
                render();
            }
        });
        return t;
    }

    private View card(Product p) {
        return new ProductCard(this, p, new ProductCard.Listener() {
            @Override public void onOpen(Product p) {
                Nav.product(ShopActivity.this, p);
            }

            @Override public void onAdd(Product p) {
                Store.add(p, 1);
                refreshBag();
                Ui.toast(ShopActivity.this, Lang.ar() ? "اتضاف للشنطة" : "Added to bag");
            }

            @Override public void onWish(Product p) {
                boolean on = Store.toggleWish(p.id);
                Ui.toast(ShopActivity.this, Lang.t(on ? "wish.saved" : "wish.removed"));
                render();
            }
        });
    }
}
