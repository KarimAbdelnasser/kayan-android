package app.kayan.store;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;

/** Shared chrome: paper ground, top bar, scrolling body, sticky footer, bottom tabs. */
public abstract class BaseActivity extends Activity {

    protected FrameLayout root;
    protected LinearLayout scrollBody;
    protected LinearLayout stickyBar;
    protected int navIndex = -1;
    protected boolean showBack = false;

    private TextView bagCount;
    private IconView bagIcon;

    @Override protected void attachBaseContext(Context base) {
        super.attachBaseContext(Lang.wrap(base));
    }

    @Override protected void onCreate(Bundle b) {
        super.onCreate(b);
        Theme.apply(this);
        getWindow().setStatusBarColor(Theme.PAPER);
        getWindow().setNavigationBarColor(Theme.PAPER);
        if (Build.VERSION.SDK_INT >= 23) {
            getWindow().getDecorView().setSystemUiVisibility(
                    Theme.dark ? 0 : View.SYSTEM_UI_FLAG_LIGHT_STATUS_BAR);
        }

        root = new FrameLayout(this);
        root.setBackgroundColor(Theme.PAPER);
        root.setLayoutDirection(Lang.ar() ? View.LAYOUT_DIRECTION_RTL : View.LAYOUT_DIRECTION_LTR);

        LinearLayout col = new LinearLayout(this);
        col.setOrientation(LinearLayout.VERTICAL);
        root.addView(col, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT));

        col.addView(topBar(), new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        ScrollView sv = new ScrollView(this);
        sv.setClipToPadding(false);
        sv.setVerticalScrollBarEnabled(false);
        scrollBody = new LinearLayout(this);
        scrollBody.setOrientation(LinearLayout.VERTICAL);
        sv.addView(scrollBody, new FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        col.addView(sv, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, 0, 1f));

        stickyBar = new LinearLayout(this);
        stickyBar.setOrientation(LinearLayout.VERTICAL);
        stickyBar.setVisibility(View.GONE);
        stickyBar.setBackgroundColor(Theme.PAPER);
        col.addView(stickyBar, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        if (navIndex >= 0) {
            col.addView(bottomBar(), new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        }

        setContentView(root);
        root.setFocusableInTouchMode(true);
        root.requestFocus();
        onBuild();
    }

    protected abstract void onBuild();

    @Override protected void onResume() {
        super.onResume();
        paintBag();
    }

    private View topBar() {
        LinearLayout bar = Ui.row(this);
        bar.setBackgroundColor(Theme.PAPER);
        bar.setPaddingRelative(Theme.dp(this, 14), Theme.dp(this, 12), Theme.dp(this, 12), Theme.dp(this, 10));

        if (showBack) {
            IconView back = new IconView(this).icon(IconView.BACK).color(Theme.INK).weight(1.9f);
            back.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) { finish(); }
            });
            LinearLayout.LayoutParams blp = new LinearLayout.LayoutParams(Theme.dp(this, 24), Theme.dp(this, 24));
            blp.setMarginEnd(Theme.dp(this, 8));
            bar.addView(back, blp);
        }

        TextView mark = Ui.text(this, "KAYAN", 15.5f, Theme.INK, Theme.display(this));
        mark.setLetterSpacing(0.24f);
        bar.addView(mark);
        bar.addView(Ui.fill(this, 1));



        TextView themeBtn = Ui.pill(this, Lang.t(Theme.dark ? "theme.light" : "theme.dark"), false);
        themeBtn.setTextSize(android.util.TypedValue.COMPLEX_UNIT_SP, 10f);
        themeBtn.setPadding(Theme.dp(this, 8), Theme.dp(this, 5), Theme.dp(this, 8), Theme.dp(this, 5));
        themeBtn.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                Theme.toggleDark(BaseActivity.this);
                recreate();
            }
        });
        LinearLayout.LayoutParams tlp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        tlp.setMarginEnd(Theme.dp(this, 6));
        bar.addView(themeBtn, tlp);

        TextView langBtn = Ui.pill(this, Lang.t("lang.other"), false);
        langBtn.setTextSize(android.util.TypedValue.COMPLEX_UNIT_SP, 10f);
        langBtn.setPadding(Theme.dp(this, 8), Theme.dp(this, 5), Theme.dp(this, 8), Theme.dp(this, 5));
        langBtn.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                Lang.toggle();
                recreate();
            }
        });
        LinearLayout.LayoutParams llp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        llp.setMarginEnd(Theme.dp(this, 6));
        bar.addView(langBtn, llp);

        LinearLayout bag = Ui.row(this);
        bag.setBackground(Theme.outline(this, Theme.PAPER3, Theme.INK, 1f, 999));
        bag.setPaddingRelative(Theme.dp(this, 9), Theme.dp(this, 5), Theme.dp(this, 11), Theme.dp(this, 5));
        bagIcon = new IconView(this).icon(IconView.BAG).color(Theme.INK).weight(1.7f);
        bag.addView(bagIcon, new LinearLayout.LayoutParams(Theme.dp(this, 16), Theme.dp(this, 16)));
        bagCount = Ui.text(this, "0", 11f, Theme.INK, Theme.bodyStrong(this));
        LinearLayout.LayoutParams clp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        clp.setMarginStart(Theme.dp(this, 5));
        bag.addView(bagCount, clp);
        bag.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                startActivity(new Intent(BaseActivity.this, CartActivity.class));
            }
        });
        bar.addView(bag, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        LinearLayout wrap = Ui.column(this);
        wrap.setBackgroundColor(Theme.PAPER);
        wrap.addView(bar);
        wrap.addView(Ui.hairline(this));
        return wrap;
    }

    protected void refreshBag() {
        paintBag();
    }

    private void paintBag() {
        if (bagCount == null) return;
        int n = Store.cartCount();
        bagCount.setText(String.valueOf(n));
        if (bagIcon != null) bagIcon.badge(0);
    }

    private View bottomBar() {
        final int[] icons = {IconView.HOME, IconView.GRID, IconView.BAG, IconView.HEART, IconView.USER};
        final String[] keys = {"nav.home", "nav.shop", "nav.bag", "nav.wishlist", "nav.account"};
        final Class<?>[] targets = {HomeActivity.class, ShopActivity.class, CartActivity.class, WishlistActivity.class, AccountActivity.class};

        LinearLayout wrap = Ui.column(this);
        wrap.setBackgroundColor(Theme.PAPER);
        wrap.addView(Ui.hairline(this));
        LinearLayout bar = Ui.row(this);
        bar.setPadding(0, Theme.dp(this, 7), 0, Theme.dp(this, 7));
        for (int i = 0; i < 5; i++) {
            final int idx = i;
            boolean sel = i == navIndex;
            LinearLayout item = Ui.column(this);
            item.setGravity(Gravity.CENTER_HORIZONTAL);
            IconView ic = new IconView(this).icon(icons[i])
                    .color(sel ? Theme.INK : Theme.INK_MUTE)
                    .weight(sel ? 2.0f : 1.6f);
            if (i == 2) {
                ic.badge(Store.cartCount());
                ic.badge(Store.cartCount());
            }
            item.addView(ic, new LinearLayout.LayoutParams(Theme.dp(this, 23), Theme.dp(this, 23)));
            TextView lab = Ui.text(this, Lang.t(keys[i]), 9.5f, sel ? Theme.INK : Theme.INK_MUTE,
                    sel ? Theme.bodyStrong(this) : Theme.body(this));
            LinearLayout.LayoutParams llp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
            llp.topMargin = Theme.dp(this, 4);
            item.addView(lab, llp);
            item.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    Nav.tab(BaseActivity.this, targets[idx]);
                }
            });
            bar.addView(item, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        }
        wrap.addView(bar);
        return wrap;
    }

    protected void setSticky(View v) {
        stickyBar.removeAllViews();
        stickyBar.addView(Ui.hairline(this));
        stickyBar.addView(v);
        stickyBar.setVisibility(View.VISIBLE);
    }

    protected int dp(float v) {
        return Theme.dp(this, v);
    }
}
