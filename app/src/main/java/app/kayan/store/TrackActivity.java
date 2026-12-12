package app.kayan.store;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.regex.Pattern;

/** Find an order by number and email, the way the site does. */
public class TrackActivity extends BaseActivity {

    private static final Pattern EMAIL = Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]{2,}$");

    private EditText code, email;
    private TextView error;
    private TextView findBtn;
    private LinearLayout page;

    @Override protected void onCreate(android.os.Bundle state) {
        showBack = true;
        super.onCreate(state);
    }

    @Override protected void onBuild() {
        page = Ui.column(this);
        page.setPaddingRelative(dp(18), dp(8), dp(18), dp(28));
        scrollBody.addView(page, Ui.matchWrap());

        page.addView(Ui.display(this, Lang.t("trk.title"), 28f, Theme.INK), Ui.matchWrap());
        page.addView(Ui.spacer(this, 8));
        page.addView(Ui.body(this, Lang.t("trk.lede"), 13.5f, Theme.INK_SOFT), Ui.matchWrap());
        page.addView(Ui.spacer(this, 18));

        code = Ui.field(this, Lang.t("trk.order"));
        email = Ui.emailField(this, Lang.t("trk.email"));
        email.setText(Store.userEmail());
        String pre = getIntent().getStringExtra("code");
        if (pre != null && !pre.isEmpty()) code.setText(pre.replace("-", "").substring(0, Math.min(8, pre.replace("-", "").length())).toUpperCase());

        page.addView(code, Ui.matchWrap());
        page.addView(Ui.spacer(this, 10));
        page.addView(email, Ui.matchWrap());

        error = Ui.body(this, "", 12.5f, Theme.ACCENT);
        error.setVisibility(View.GONE);
        page.addView(Ui.spacer(this, 10));
        page.addView(error, Ui.matchWrap());

        page.addView(Ui.spacer(this, 8));
        findBtn = Ui.button(this, Lang.t("trk.find"), true);
        findBtn.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) { find(); }
        });
        page.addView(findBtn, Ui.matchWrap());

        page.addView(Ui.spacer(this, 22));
        page.addView(Ui.hairline(this), Ui.matchWrap());
        page.addView(Ui.spacer(this, 14));
        if (Store.signedIn()) {
            TextView mine = Ui.button(this, Lang.t("acc.orders"), false);
            mine.setOnClickListener(new View.OnClickListener() {
                @Override public void onClick(View v) {
                    Nav.tab(TrackActivity.this, AccountActivity.class);
                }
            });
            page.addView(mine, Ui.matchWrap());
        }
    }

    private void find() {
        String c = code.getText().toString().trim().replace("-", "");
        String e = email.getText().toString().trim();
        if (c.length() < 6) { bad(Lang.t("trk.errCode")); return; }
        if (!EMAIL.matcher(e).matches()) { bad(Lang.t("trk.errEmail")); return; }
        error.setVisibility(View.GONE);
        findBtn.setEnabled(false);
        findBtn.setText(Lang.t("trk.looking"));
        Api.trackLookup(c, e, new Api.OrderCb() {
            @Override public void on(Order o, Api.Res r) {
                findBtn.setEnabled(true);
                findBtn.setText(Lang.t("trk.find"));
                if (o == null) {
                    bad(r.status == 0 ? Lang.t("trk.netErr") : Lang.t("trk.notFound"));
                    return;
                }
                Intent i = new Intent(TrackActivity.this, OrderActivity.class);
                i.putExtra("id", o.id);
                i.putExtra("placed", false);
                startActivity(i);
            }
        });
    }

    private void bad(String msg) {
        error.setText(msg);
        error.setVisibility(View.VISIBLE);
    }
}
