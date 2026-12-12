package app.kayan.store;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/** Everything saved with the heart, kept on the device and mirrored to the account. */
public class WishlistActivity extends BaseActivity {

    private LinearLayout page;

    @Override protected void onCreate(Bundle b) {
        navIndex = 3;
        super.onCreate(b);
    }

    @Override protected void onBuild() {
        page = Ui.column(this);
        page.setPaddingRelative(dp(18), dp(10), dp(18), dp(28));
        scrollBody.addView(page, Ui.matchWrap());
        load();
    }

    private void load() {
        Api.products(new Api.ProductsCb() {
            @Override public void on(List<Product> list, Api.Res r) {
                Set<String> ids = Store.wish();
                List<Product> saved = new ArrayList<>();
                for (Product p : list) if (ids.contains(p.id)) saved.add(p);
                render(saved);
            }
        });
    }

    private void render(List<Product> saved) {
        page.removeAllViews();
        page.addView(Ui.display(this, Lang.t("wish.title"), 28f, Theme.INK), Ui.matchWrap());
        page.addView(Ui.spacer(this, 16));
        page.addView(Ui.hairline(this), Ui.matchWrap());
        page.addView(Ui.spacer(this, 16));

        if (saved.isEmpty()) {
            page.addView(Ui.body(this, Lang.t("wish.empty"), 14f, Theme.INK_SOFT), Ui.matchWrap());
            page.addView(Ui.spacer(this, 16));
            TextView browse = Ui.button(this, Lang.t("wish.browse"), false);
            browse.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    Nav.tab(WishlistActivity.this, ShopActivity.class);
                }
            });
            page.addView(browse, Ui.matchWrap());
            return;
        }

        TwoColGrid grid = new TwoColGrid(this);
        for (Product p : saved) {
            grid.addView(new ProductCard(this, p, new ProductCard.Listener() {
                @Override public void onOpen(Product p) {
                    Nav.product(WishlistActivity.this, p);
                }

                @Override public void onAdd(Product p) {
                    Store.add(p, 1);
                    refreshBag();
                    Ui.toast(WishlistActivity.this, Lang.ar() ? "اتضاف للشنطة" : "Added to bag");
                }

                @Override public void onWish(Product p) {
                    boolean on = Store.toggleWish(p.id);
                    Ui.toast(WishlistActivity.this, Lang.t(on ? "wish.saved" : "wish.removed"));
                    load();
                }
            }));
        }
        page.addView(grid, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT));
    }
}
