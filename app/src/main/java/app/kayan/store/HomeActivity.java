package app.kayan.store;

import android.content.Intent;
import android.graphics.Typeface;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

/** Departments, the week's shelf, and the way into the shop. */
public class HomeActivity extends BaseActivity {

    private HorizontalScrollView shelfScroll;
    private LinearLayout shelf;
    private TextView shelfCount;
    private AspectFrame cover;
    private ImageView coverPhoto;
    private TextView coverCaption;
    private final List<TextView> departmentCounts = new ArrayList<>();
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
        TextView hero = Ui.display(this, "", 42f, Theme.INK);
        hero.setText(head);
        hero.setLineSpacing(dp(2), 1f);
        page.addView(hero, Ui.matchWrap());

        page.addView(Ui.spacer(this, 16));
        cover = new AspectFrame(this).ratio(.95f);
        cover.setBackgroundColor(Theme.PAPER2);
        coverPhoto = new ImageView(this);
        coverPhoto.setScaleType(ImageView.ScaleType.CENTER_CROP);
        FrameLayout photoStage = new FrameLayout(this);
        cover.addView(photoStage);
        photoStage.addView(coverPhoto, new FrameLayout.LayoutParams(-1, -1));
        coverCaption = Ui.label(this, "");
        coverCaption.setBackgroundColor(Theme.PAPER);
        coverCaption.setMaxLines(2);
        Ui.pad(coverCaption, this, 10, 8, 10, 8);
        photoStage.addView(coverCaption, new FrameLayout.LayoutParams(-2, -2, Gravity.TOP | Gravity.START));
        cover.setVisibility(View.GONE);
        page.addView(cover, Ui.matchWrap());
        TextView cta = Ui.button(this, Lang.t("home.cta") + (Lang.ar() ? "   ←" : "   →"), true);
        cta.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                Nav.tab(HomeActivity.this, ShopActivity.class);
            }
        });
        LinearLayout.LayoutParams callToAction = Ui.matchWrap();
        callToAction.topMargin = -dp(12);
        callToAction.setMarginStart(dp(8));
        callToAction.setMarginEnd(dp(8));
        page.addView(cta, callToAction);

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

        shelfCount = Ui.label(this, "");
        shelfCount.setTextDirection(View.TEXT_DIRECTION_LTR);
        shelfHeader.addView(shelfCount);
        shelfScroll = new HorizontalScrollView(this);
        shelfScroll.setHorizontalScrollBarEnabled(true);
        shelf = Ui.row(this);
        shelfScroll.addView(shelf, new FrameLayout.LayoutParams(-2, -2));
        shelfScroll.setOnScrollChangeListener((v, x, y, ox, oy) -> paintShelfPosition());
        page.addView(shelfScroll, Ui.matchWrap());

        page.addView(Ui.spacer(this, 26));
        page.addView(Ui.hairline(this), Ui.matchWrap());
        page.addView(Ui.spacer(this, 14));


        load();
    }

    private View marquee() {
        LinearLayout box = Ui.row(this);
        box.setBackground(Theme.round(this, Theme.INK, 0));
        box.setPaddingRelative(dp(14), dp(11), dp(14), dp(11));
        FlowRow strip = new FlowRow(this).gap(8, 6);
        for (int i = 0; i < Cat.ALL.length; i++) {
            TextView t = Ui.text(this, Cat.ALL[i].displayName().toUpperCase(Lang.ar() ? new java.util.Locale("ar") : java.util.Locale.US),
                    10f, Theme.PAPER, Theme.bodyStrong(this));
            t.setLetterSpacing(0.14f);
            strip.addView(t);
            if (i < Cat.ALL.length - 1) {
                TextView dot = Ui.text(this, "·", 10f, 0xFFF49273, Theme.body(this));
                dot.setPadding(dp(8), 0, dp(8), 0);
                strip.addView(dot);
            }
        }
        box.addView(strip, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        return box;
    }

    private LinearLayout sectionHeader(String title, String action, final Runnable onClick) {
        LinearLayout row = Ui.row(this);
        TextView t = Ui.display(this, title, 28f, Theme.INK);
        row.addView(t, new LinearLayout.LayoutParams(0, -2, 1f));
        if (!action.isEmpty()) {
            LinearLayout link = Ui.row(this);
            link.setMinimumHeight(dp(48));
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
        LinearLayout index = Ui.column(this);
        for (int i = 0; i < Cat.ALL.length; i++) {
            final Cat c = Cat.ALL[i];
            boolean lead = i == 0;
            index.addView(Ui.hairline(this), Ui.matchWrap());
            LinearLayout row = Ui.row(this);
            row.setMinimumHeight(dp(59));
            row.setBackgroundColor(lead ? Theme.INK : Theme.PAPER);
            Ui.pad(row, this, 9, 8, 9, 8);
            TextView number = Ui.text(this, String.format(java.util.Locale.US, "%02d", i + 1), 11f,
                    lead ? Theme.PAPER2 : Theme.INK_SOFT, Theme.body(this));
            row.addView(number, new LinearLayout.LayoutParams(dp(32), -2));
            row.addView(Ui.display(this, c.displayName(), 24f, lead ? Theme.PAPER : Theme.INK),
                    new LinearLayout.LayoutParams(0, -2, 1f));
            TextView count = Ui.text(this, countLabel(c.slug), 11f, lead ? Theme.PAPER2 : Theme.INK_SOFT, Theme.bodyStrong(this));
            row.addView(count);
            departmentCounts.add(count);
            row.setOnClickListener(v -> Nav.shop(HomeActivity.this, c.slug));
            index.addView(row, Ui.matchWrap());
        }
        index.addView(Ui.hairline(this), Ui.matchWrap());
        return index;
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
        Product hero = null;
        for (Product p : products) {
            if (hero == null) hero = p;
            if ("Wireless Headphones".equals(p.name)) { hero = p; break; }
        }
        if (hero != null) {
            final Product featured = hero;
            Img.into(coverPhoto, featured, false);
            coverCaption.setText(featured.displayName() + " · " + Ui.money(featured.price));
            cover.setOnClickListener(v -> Nav.product(this, featured));
            cover.setVisibility(View.VISIBLE);
            cover.post(() -> Ui.arrive(cover));
        }
        List<Product> picks = new ArrayList<>();
        String[] names = {"Wireless Headphones", "Weekender Bag", "Pour-Over Kettle", "Linen Throw",
                "Cast Iron Skillet", "Instant Camera", "Oak Side Table", "Brass Pen"};
        for (String name : names) for (Product p : products) {
            if (name.equals(p.name)) { picks.add(p); break; }
        }
        for (Product p : products) if (picks.size() < 8 && !picks.contains(p)) picks.add(p);
        shelf.removeAllViews();
        int width = Math.min(dp(350), Math.round(getResources().getDisplayMetrics().widthPixels * .77f));
        for (Product p : picks) {
            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(width, -2);
            lp.setMarginEnd(dp(12));
            shelf.addView(card(p), lp);
        }
        shelfScroll.post(() -> paintShelfPosition());
        for (int i = 0; i < departmentCounts.size(); i++) departmentCounts.get(i).setText(countLabel(Cat.ALL[i].slug));
    }

    private void paintShelfPosition() {
        int count = shelf.getChildCount();
        if (count == 0) { shelfCount.setText(""); return; }
        int offset = Lang.ar() ? Math.max(0, shelf.getWidth() - shelfScroll.getWidth() - shelfScroll.getScrollX()) : shelfScroll.getScrollX();
        int span = Math.max(1, shelf.getChildAt(0).getWidth() + dp(12));
        int index = Math.min(count, 1 + Math.round((float) offset / span));
        shelfCount.setText(String.format(java.util.Locale.US, "%02d / %02d", index, count));
    }

    private View card(Product p) {
        return new ProductCard(this, p, new ProductCard.Listener() {
            @Override public void onOpen(Product p) {
                Nav.product(HomeActivity.this, p);
            }

            @Override public void onAdd(Product p) {
                Store.add(p, 1);
                refreshBag();
                Ui.toast(HomeActivity.this, Lang.ar() ? "اتضاف للشنطة" : "Added to bag");
            }

            @Override public void onWish(Product p) {
                boolean on = Store.toggleWish(p.id);
                Ui.toast(HomeActivity.this, Lang.t(on ? "wish.saved" : "wish.removed"));
                for (int i = 0; i < shelf.getChildCount(); i++) ((ProductCard) shelf.getChildAt(i)).paintWish();
            }
        });
    }

}
