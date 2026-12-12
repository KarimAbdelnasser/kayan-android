package app.kayan.store;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

import org.json.JSONObject;

import java.util.List;
import java.util.regex.Pattern;

/** Sign in, create an account, my orders, saved addresses. */
public class AccountActivity extends BaseActivity {

    private static final Pattern EMAIL = Pattern.compile("^[^\\s@]+@[^\\s@]+\\.[^\\s@]{2,}$");

    private LinearLayout page;
    private boolean signUpMode = false;
    private boolean justDeleted = false;

    @Override protected void onCreate(Bundle b) {
        navIndex = 4;
        super.onCreate(b);
    }

    @Override protected void onBuild() {
        page = Ui.column(this);
        page.setPaddingRelative(dp(18), dp(8), dp(18), dp(28));
        scrollBody.addView(page, Ui.matchWrap());
        render();
    }

    @Override protected void onResume() {
        super.onResume();
        if (page != null) render();
    }

    private void render() {
        page.removeAllViews();
        if (!Store.signedIn()) {
            signedOut();
        } else {
            signedIn();
        }
    }

    private void signedOut() {
        page.addView(Ui.display(this, Lang.t("acc.title"), 28f, Theme.INK), Ui.matchWrap());
        page.addView(Ui.spacer(this, 6));
        page.addView(Ui.body(this, Lang.t("acc.lede"), 13f, Theme.INK_SOFT), Ui.matchWrap());
        if (justDeleted) {
            page.addView(Ui.spacer(this, 12));
            page.addView(Ui.body(this, Lang.t("acc.deleted"), 12.5f, Theme.DEEP), Ui.matchWrap());
        }
        page.addView(Ui.spacer(this, 18));

        LinearLayout tabs = Ui.row(this);
        final TextView in = Ui.chip(this, Lang.t("acc.signin"), !signUpMode);
        final TextView up = Ui.chip(this, Lang.t("acc.signup"), signUpMode);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        lp.setMarginEnd(dp(8));
        tabs.addView(in, lp);
        tabs.addView(up, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        page.addView(tabs, Ui.matchWrap());
        in.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                signUpMode = false;
                render();
            }
        });
        up.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                signUpMode = true;
                render();
            }
        });

        page.addView(Ui.spacer(this, 16));
        final EditText nameField = Ui.field(this, Lang.t("acc.name"));
        final EditText emailField = Ui.emailField(this, Lang.t("acc.email"));
        final EditText passField = Ui.passwordField(this, Lang.t("acc.password"));
        if (signUpMode) {
            page.addView(nameField, Ui.matchWrap());
            page.addView(Ui.spacer(this, 10));
        }
        page.addView(emailField, Ui.matchWrap());
        page.addView(Ui.spacer(this, 10));
        page.addView(passField, Ui.matchWrap());

        final TextView error = Ui.body(this, "", 12.5f, Theme.ACCENT);
        error.setVisibility(View.GONE);
        page.addView(Ui.spacer(this, 10));
        page.addView(error, Ui.matchWrap());

        page.addView(Ui.spacer(this, 6));
        final TextView submit = Ui.button(this, Lang.t(signUpMode ? "acc.signup" : "acc.signin"), true);
        page.addView(submit, Ui.matchWrap());
        submit.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                String n = nameField.getText().toString().trim();
                String e = emailField.getText().toString().trim();
                String p = passField.getText().toString();
                error.setVisibility(View.GONE);
                if (!EMAIL.matcher(e).matches()) { show(error, Lang.t("acc.errEmail")); return; }
                if (p.length() < 6) { show(error, Lang.t("acc.errPassword")); return; }
                if (signUpMode && n.length() < 3) { show(error, Lang.t("acc.errName")); return; }
                submit.setEnabled(false);
                Api.Cb done = new Api.Cb() {
                    @Override public void on(Api.Res r) {
                        submit.setEnabled(true);
                        if (!r.ok || r.json == null) {
                            String msg = Lang.t("acc.errWrong");
                            if (r.status == 409) msg = Lang.t("acc.errExists");
                            else if (r.json != null) msg = r.message(msg);
                            show(error, msg);
                            return;
                        }
                        String token = r.json.optString("token", "");
                        JSONObject user = r.json.optJSONObject("user");
                        String uname = user == null ? "" : user.optString("username", "");
                        String uemail = user == null ? "" : user.optString("email", "");
                        Store.setSession(token, uname, uemail);
                        Api.wishlist(new Api.Cb() {
                            @Override public void on(Api.Res r2) {
                                if (r2.json != null) Store.mergeWish(r2.json.optJSONArray("items"));
                            }
                        });
                        render();
                    }
                };
                if (signUpMode) Api.register(n, e, p, done);
                else Api.login(e, p, done);
            }
        });
    }

    private void signedIn() {
        LinearLayout head = Ui.row(this);
        LinearLayout left = Ui.column(this);
        left.addView(Ui.kicker(this, Lang.t("acc.signedIn")), Ui.matchWrap());
        left.addView(Ui.spacer(this, 8));
        left.addView(Ui.display(this, Lang.t("acc.welcome", "name", Store.userName()), 24f, Theme.INK), Ui.matchWrap());
        left.addView(Ui.spacer(this, 4));
        left.addView(Ui.body(this, Store.userEmail(), 12.5f, Theme.INK_MUTE), Ui.matchWrap());
        head.addView(left, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
        page.addView(head, Ui.matchWrap());

        page.addView(Ui.spacer(this, 14));
        TextView out = Ui.ghostButton(this, Lang.t("acc.signout"));
        out.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                Store.clearSession();
                render();
            }
        });
        page.addView(out, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        page.addView(Ui.spacer(this, 20));
        page.addView(Ui.label(this, Lang.t("acc.orders")), Ui.matchWrap());
        page.addView(Ui.spacer(this, 10));
        final LinearLayout ordersBox = Ui.column(this);
        page.addView(ordersBox, Ui.matchWrap());
        Api.orders(new Api.OrdersCb() {
            @Override public void on(List<Order> list, Api.Res r) {
                ordersBox.removeAllViews();
                if (list.isEmpty()) {
                    ordersBox.addView(Ui.body(this2, Lang.t("acc.noOrders"), 13f, Theme.INK_MUTE), Ui.matchWrap());
                    return;
                }
                for (final Order o : list) {
                    LinearLayout row = Ui.row(this2);
                    row.setPadding(0, dp(12), 0, dp(12));
                    LinearLayout left = Ui.column(this2);
                    left.addView(Ui.strong(this2, "#" + o.code(), 14f, Theme.INK), Ui.matchWrap());
                    TextView meta = Ui.body(this2, o.itemCount() + " " + Lang.t(o.itemCount() == 1 ? "unit.piece" : "unit.pieces"), 11.5f, Theme.INK_MUTE);
                    meta.setPadding(0, dp(3), 0, 0);
                    left.addView(meta, Ui.matchWrap());
                    row.addView(left, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
                    row.addView(Ui.money(this2, o.totalAmount, 13f, Theme.INK));
                    TextView view = Ui.text(this2, Lang.t("acc.viewOrder"), 11.5f, Theme.ACCENT, Theme.bodyStrong(this2));
                    view.setPadding(dp(12), 0, 0, 0);
                    view.setOnClickListener(new View.OnClickListener() {
                        @Override public void onClick(View v) {
                            Intent i = new Intent(AccountActivity.this, OrderActivity.class);
                            i.putExtra("id", o.id);
                            startActivity(i);
                        }
                    });
                    row.addView(view);
                    ordersBox.addView(row, Ui.matchWrap());
                    ordersBox.addView(Ui.hairline(this2), Ui.matchWrap());
                }
            }
        });

        page.addView(Ui.spacer(this, 24));
        page.addView(Ui.label(this, Lang.t("acc.addresses")), Ui.matchWrap());
        page.addView(Ui.spacer(this, 10));
        final LinearLayout addrBox = Ui.column(this);
        page.addView(addrBox, Ui.matchWrap());

        final LinearLayout form = Ui.column(this);
        final EditText label = Ui.field(this, Lang.t("acc.label"));
        final EditText aname = Ui.field(this, Lang.t("co.name"));
        final EditText aphone = Ui.phoneField(this, Lang.t("co.phone"));
        final EditText aaddr = Ui.field(this, Lang.t("co.address"));
        final EditText acity = Ui.field(this, Lang.t("co.city"));
        form.addView(label, Ui.matchWrap());
        form.addView(Ui.spacer(this, 8));
        form.addView(aname, Ui.matchWrap());
        form.addView(Ui.spacer(this, 8));
        form.addView(aphone, Ui.matchWrap());
        form.addView(Ui.spacer(this, 8));
        form.addView(aaddr, Ui.matchWrap());
        form.addView(Ui.spacer(this, 8));
        form.addView(acity, Ui.matchWrap());
        form.addView(Ui.spacer(this, 10));
        final TextView addBtn = Ui.button(this, Lang.t("acc.addAddress"), false);
        form.addView(addBtn, Ui.matchWrap());
        form.setVisibility(View.GONE);
        page.addView(form, Ui.matchWrap());

        final TextView toggle = Ui.ghostButton(this, "+ " + Lang.t("acc.addAddress"));
        page.addView(Ui.spacer(this, 10));
        page.addView(toggle, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        toggle.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                form.setVisibility(form.getVisibility() == View.VISIBLE ? View.GONE : View.VISIBLE);
            }
        });

        final Runnable reload = new Runnable() {
            @Override public void run() {
                loadAddresses(addrBox, form);
            }
        };
        addBtn.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                JSONObject body = new JSONObject();
                try {
                    body.put("label", label.getText().toString().trim().isEmpty() ? "Home" : label.getText().toString().trim());
                    body.put("name", aname.getText().toString().trim());
                    body.put("phone", aphone.getText().toString().trim());
                    body.put("address", aaddr.getText().toString().trim());
                    body.put("city", acity.getText().toString().trim());
                } catch (Exception ignored) {
                }
                Api.addAddress(body, new Api.Cb() {
                    @Override public void on(Api.Res r) {
                        form.setVisibility(View.GONE);
                        reload.run();
                    }
                });
            }
        });
        loadAddresses(addrBox, form);

        // Deleting the account: two steps, because it cannot be undone. Play
        // requires the path to sit inside the app, so it lives here, under the
        // same rules the website's account page uses (DELETE /account).
        page.addView(Ui.spacer(this, 26));
        page.addView(Ui.hairline(this), Ui.matchWrap());
        page.addView(Ui.spacer(this, 16));
        page.addView(Ui.label(this, Lang.t("acc.deleteTitle")), Ui.matchWrap());
        page.addView(Ui.spacer(this, 6));
        page.addView(Ui.body(this, Lang.t("acc.deleteWhy"), 12f, Theme.INK_MUTE), Ui.matchWrap());
        page.addView(Ui.spacer(this, 10));

        final TextView open = Ui.ghostButton(this, Lang.t("acc.deleteAccount"));
        page.addView(open, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));

        final LinearLayout confirmBox = Ui.column(this);
        confirmBox.setVisibility(View.GONE);
        final TextView warn = Ui.body(this, Lang.t("acc.deleteWarn"), 12.5f, Theme.ACCENT);
        confirmBox.addView(warn, Ui.matchWrap());
        confirmBox.addView(Ui.spacer(this, 10));
        LinearLayout buttons = Ui.row(this);
        final TextView keep = Ui.ghostButton(this, Lang.t("acc.deleteCancel"));
        final TextView wipe = Ui.button(this, Lang.t("acc.deleteYes"), true);
        LinearLayout.LayoutParams keepLp = new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT);
        keepLp.setMarginEnd(dp(10));
        buttons.addView(keep, keepLp);
        buttons.addView(wipe, new LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT));
        confirmBox.addView(buttons, Ui.matchWrap());
        page.addView(confirmBox, Ui.matchWrap());

        open.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                open.setVisibility(View.GONE);
                confirmBox.setVisibility(View.VISIBLE);
            }
        });
        keep.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                confirmBox.setVisibility(View.GONE);
                open.setVisibility(View.VISIBLE);
            }
        });
        wipe.setOnClickListener(new View.OnClickListener() {
            @Override public void onClick(View v) {
                wipe.setEnabled(false);
                warn.setTextColor(Theme.INK_MUTE);
                warn.setText(Lang.t("acc.deleting"));
                Api.deleteAccount(new Api.Cb() {
                    @Override public void on(Api.Res r) {
                        if (!r.ok) {
                            wipe.setEnabled(true);
                            warn.setTextColor(Theme.ACCENT);
                            warn.setText(Lang.t("acc.deleteFail"));
                            return;
                        }
                        Store.clearSession();
                        Store.writeWish(new java.util.LinkedHashSet<String>());
                        justDeleted = true;
                        render();
                    }
                });
            }
        });
    }

    private AccountActivity this2 = this;

    private void loadAddresses(final LinearLayout box, final LinearLayout form) {
        Api.addresses(new Api.AddressesCb() {
            @Override public void on(List<Address> list, Api.Res r) {
                box.removeAllViews();
                if (list.isEmpty()) {
                    box.addView(Ui.body(AccountActivity.this, Lang.t("acc.noAddresses"), 13f, Theme.INK_MUTE), Ui.matchWrap());
                    return;
                }
                for (final Address a : list) {
                    LinearLayout row = Ui.row(this2);
                    row.setPadding(0, dp(10), 0, dp(10));
                    LinearLayout left = Ui.column(this2);
                    left.addView(Ui.strong(this2, a.label.isEmpty() ? a.name : a.label, 13.5f, Theme.INK), Ui.matchWrap());
                    TextView meta = Ui.body(this2, a.address + ", " + a.city + " · " + a.phone, 11.5f, Theme.INK_MUTE);
                    meta.setPadding(0, dp(3), 0, 0);
                    left.addView(meta, Ui.matchWrap());
                    row.addView(left, new LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f));
                    TextView del = Ui.text(this2, Lang.t("acc.remove"), 11.5f, Theme.INK_MUTE, Theme.body(this2));
                    del.setOnClickListener(new View.OnClickListener() {
                        @Override public void onClick(View v) {
                            Api.deleteAddress(a.id, new Api.Cb() {
                                @Override public void on(Api.Res r) {
                                    loadAddresses(box, form);
                                }
                            });
                        }
                    });
                    row.addView(del);
                    box.addView(row, Ui.matchWrap());
                    box.addView(Ui.hairline(this2), Ui.matchWrap());
                }
            }
        });
    }

    private void show(TextView box, String msg) {
        box.setText(msg);
        box.setVisibility(View.VISIBLE);
    }
}
