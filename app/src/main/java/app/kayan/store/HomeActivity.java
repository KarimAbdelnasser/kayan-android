package app.kayan.store;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

/** Departments, the week's shelf, and the way into the shop. */
public class HomeActivity extends BaseActivity {

    private TwoColGrid shelf;
    private LinearLayout shelfHeader;
    private List<Product> products = new ArrayList<>();
    private boolean loaded = false;

    @Override protected void onCreate(Bundle b) {
        navIndex = 0;
        super.onCreate(b);
    }

    @Override protected void onBuild() {
        LinearLayout page = Ui.column(this);
        page.setPaddingRelative(dp(18), dp(6), dp(18), dp(28));
        scrollBody.addView(page, Ui.matchWrap());

        page.addView(Ui.kicker(this, Lang.t("home.eyebrow")), Ui.matchWrap());
        page.addView(Ui.spacer(this, 12));

        TextView note = Ui.body(this, Lang.t("home.note"), 14f, Theme.INK_SOFT);
        note.setLineSpacing(dp(3), 1f);
        page.addView(note, Ui.matchWrap());

        page.addView(Ui.spacer(this, 18));
        String headA = Lang.t("home.title.a");
        String headB = Lang.t("home.title.b");
        android.text.SpannableString head = new android.text.SpannableString(headA + " " + headB);
        head.setSpan(new android.text.style.ForegroundColorSpan(Theme.ACCENT), headA.length() + 1, head.length(),
                android.text.Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
        TextView hero = Ui.display(this, "", 33f, Theme.INK);
        hero.setText(head);
        hero.setLineSpacing(dp(2), 1f);
        page.addView(hero, Ui.matchWrap());

        page.addView(Ui.spacer(this, 20));
        TextView cta = Ui.button(this, Lang.t("home.cta"), false);
        cta.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                Nav.tab(HomeActivity.this, ShopActivity.class);
            }
        });
        page.addView(cta, Ui.matchWrap());

        page.addView(Ui.spacer(this, 12));
        TextView ship = Ui.body(this, Lang.t("home.ship"), 12f, Theme.INK_SOFT);
        page.addView(ship, Ui.matchWrap());

        page.addView(Ui.spacer(this, 20));
        page.addView(marquee(), Ui.matchWrap());
        page.addView(Ui.spacer(this, 22));

        page.addView(sectionHeader(Lang.t("home.depts"), Lang.t("home.seeAll"), new Runnable() {
            @Override public void run() {
                Nav.tab(HomeActivity.this, ShopActivity.class);
            }
        }), Ui.matchWrap());
        page.addView(Ui.spacer(this, 14));
        page.addView(departments(), Ui.matchWrap());

        page.addView(Ui.spacer(this, 26));
        shelfHeader = sectionHeader(Lang.t("home.shelf"), "", null);
        page.addView(shelfHeader, Ui.matchWrap());
        page.addView(Ui.spacer(this, 14));

        shelf = new TwoColGrid(this);
        page.addView(shelf, Ui.matchWrap());

        page.addView(Ui.spacer(this, 26));
        page.addView(Ui.hairline(this), Ui.matchWrap());
        page.addView(Ui.spacer(this, 14));


        load();
    }

    private View marquee() {
        LinearLayout box = Ui.row(this);
        box.setBackground(Theme.outline(this, Theme.PAPER2, Theme.LINE_SOFT, 1f, 4));
        box.setPaddingRelative(dp(14), dp(11), dp(14), dp(11));
        FlowRow strip = new FlowRow(this).gap(8, 6);
        for (int i = 0; i < Cat.ALL.length; i++) {
            TextView t = Ui.text(this, Cat.ALL[i].displayName().toUpperCase(Lang.ar() ? new java.util.Locale("ar") : java.util.Locale.US),
                    10f, Theme.INK_SOFT, Theme.bodyStrong(this));
            t.setLetterSpacing(0.14f);
            strip.addView(t);
            if (i < Cat.ALL.length - 1) {
                TextView dot = Ui.text(this, "·", 10f, Theme.INK_MUTE, Theme.body(this));
                dot.setPadding(dp(8), 0, dp(8), 0);
                strip.addView(dot);
            }
        }
        box.addView(strip, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        return box;
    }

    private LinearLayout sectionHeader(String title, String action, final Runnable onClick) {
        LinearLayout row = Ui.row(this);
        TextView t = Ui.display(this, title, 21f, Theme.INK);
        row.addView(t);
        row.addView(Ui.fill(this, 1));
        if (!action.isEmpty()) {
            LinearLayout link = Ui.row(this);
            TextView a = Ui.label(this, action);
            a.setTextColor(Theme.INK);
            link.addView(a);
            IconView arrow = new IconView(this).icon(IconView.ARROW).color(Theme.INK).weight(1.7f);
            LinearLayout.LayoutParams alp = new LinearLayout.LayoutParams(dp(16), dp(16));
            alp.setMarginStart(dp(6));
            link.addView(arrow, alp);
            if (onClick != null) {
                link.setOnClickListener(new View.OnClickListener() {
                    @Override public void onClick(View v) { onClick.run(); }
                });
            }
            row.addView(link);
        }
        return row;
    }

    private View departments() {
        TwoColGrid grid = new TwoColGrid(this).gap(10, 10);
        for (int i = 0; i < Cat.ALL.length; i++) {
            final Cat c = Cat.ALL[i];
            LinearLayout tile = Ui.column(this);
            tile.setBackground(Theme.round(this, c.tint, 4));
            tile.setPadding(dp(14), dp(13), dp(14), dp(15));
            TextView num = Ui.text(this, String.format(java.util.Locale.US, "%02d", i + 1), 10f, Theme.alpha(c.accent, 0.75f), Theme.body(this));
            LinearLayout.LayoutParams nlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            num.setGravity(Gravity.END);
            tile.addView(num, Ui.matchWrap());
            tile.addView(Ui.spacer(this, 26));
            TextView name = Ui.display(this, c.displayName(), 19f, Theme.INK);
            tile.addView(name, Ui.matchWrap());
            TextView count = Ui.text(this, countLabel(c.slug), 9.5f, Theme.alpha(c.accent, 0.95f), Theme.bodyStrong(this));
            count.setLetterSpacing(0.1f);
            count.setPadding(0, dp(5), 0, 0);
            tile.addView(count, Ui.matchWrap());
            View line = new View(this);
            line.setBackgroundColor(c.accent);
            LinearLayout.LayoutParams llp = new LinearLayout.LayoutParams(dp(26), dp(2));
            llp.topMargin = dp(8);
            tile.addView(line, llp);
            tile.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    Nav.shop(HomeActivity.this, c.slug);
                }
            });
            grid.addView(tile, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        }
        return grid;
    }

    private String countLabel(String slug) {
        int n = 0;
        for (Product p : products) if (p.category.equals(slug)) n++;
        if (!loaded) n = 0;
        String pieces = Lang.t("unit.pieces");
        return n + " " + pieces;
    }

    private void load() {
        Api.products(new Api.ProductsCb() {
            @Override public void on(List<Product> list, Api.Res r) {
                loaded = true;
                products = list;
                render();
            }
        });
    }

    private void render() {
        shelf.removeAllViews();
        for (int i = 0; i < Math.min(8, products.size()); i++) {
            shelf.addView(card(products.get(i)));
        }
        if (shelfHeader != null) {
            shelfHeader.removeAllViews();
            TextView t = Ui.display(this, Lang.t("home.shelf"), 21f, Theme.INK);
            shelfHeader.addView(t);
            shelfHeader.addView(Ui.fill(this, 1));
            TextView count = Ui.label(this, Lang.t("home.shelfCount",
                    "n", String.valueOf(Math.min(8, products.size())),
                    "total", String.valueOf(products.size())));
            shelfHeader.addView(count);
        }
        rebuildDepartments();
    }

    private void rebuildDepartments() {
        // counts live in the tiles; rebuild the grid in place
        ViewGroup page = (ViewGroup) scrollBody.getChildAt(0);
        for (int i = 0; i < page.getChildCount(); i++) {
            View v = page.getChildAt(i);
            if (v instanceof TwoColGrid) {
                TwoColGrid g = (TwoColGrid) v;
                for (int k = 0; k < g.getChildCount(); k++) {
                    LinearLayout tile = (LinearLayout) g.getChildAt(k);
                    TextView count = (TextView) tile.getChildAt(3);
                    count.setText(countLabel(Cat.ALL[k].slug));
                }
                break;
            }
        }
    }

    private View card(Product p) {
        return new ProductCard(this, p, new ProductCard.Listener() {
            @Override public void onOpen(Product p) {
                Nav.product(HomeActivity.this, p);
            }

            @Override public void onAdd(Product p) {
                Store.add(p, 1);
                paintBagAgain();
                Ui.toast(HomeActivity.this, Lang.ar() ? "اتضاف للشنطة" : "Added to bag");
            }

            @Override public void onWish(Product p) {
                boolean on = Store.toggleWish(p.id);
                Ui.toast(HomeActivity.this, Lang.t(on ? "wish.saved" : "wish.removed"));
                render();
            }
        });
    }

    private void paintBagAgain() {
        onResume();
    }
}
