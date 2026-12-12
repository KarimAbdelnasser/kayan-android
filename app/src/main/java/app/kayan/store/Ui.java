package app.kayan.store;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.InputType;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

/** Small builders so every screen speaks the same visual language. */
public final class Ui {

    public static LinearLayout column(Context c) {
        LinearLayout l = new LinearLayout(c);
        l.setOrientation(LinearLayout.VERTICAL);
        return l;
    }

    public static LinearLayout row(Context c) {
        LinearLayout l = new LinearLayout(c);
        l.setOrientation(LinearLayout.HORIZONTAL);
        l.setGravity(Gravity.CENTER_VERTICAL);
        return l;
    }

    public static TextView text(Context c, String s, float sp, int color, android.graphics.Typeface tf) {
        TextView t = new TextView(c);
        t.setText(s == null ? "" : s);
        t.setTextSize(TypedValue.COMPLEX_UNIT_SP, sp);
        t.setTextColor(color);
        t.setTypeface(tf);
        t.setIncludeFontPadding(false);
        return t;
    }

    public static TextView display(Context c, String s, float sp, int color) {
        TextView t = text(c, s, sp, color, Theme.displayRegular(c));
        if (Lang.ar()) t.setIncludeFontPadding(true);
        else t.setLetterSpacing(-.035f);
        return t;
    }

    public static TextView body(Context c, String s, float sp, int color) {
        return text(c, s, sp, color, Theme.body(c));
    }

    public static TextView strong(Context c, String s, float sp, int color) {
        return text(c, s, sp, color, Theme.bodyStrong(c));
    }

    public static TextView label(Context c, String s) {
        TextView t = text(c, s == null ? "" : s.toUpperCase(Lang.ar() ? new java.util.Locale("ar") : java.util.Locale.US),
                10.5f, Theme.INK_SOFT, Theme.bodyStrong(c));
        t.setLetterSpacing(0.14f);
        return t;
    }

    public static TextView eyebrow(Context c, String s) {
        TextView t = label(c, s);
        t.setTextColor(Theme.INK_SOFT);
        return t;
    }

    /** A dot plus a small caps line, like the storefront's kickers. */
    public static LinearLayout kicker(Context c, String s) {
        LinearLayout r = row(c);
        View dot = new View(c);
        dot.setBackgroundColor(Theme.ACCENT);
        LinearLayout.LayoutParams dlp = new LinearLayout.LayoutParams(Theme.dp(c, 6), Theme.dp(c, 6));
        dlp.setMarginEnd(Theme.dp(c, 8));
        r.addView(dot, dlp);
        r.addView(label(c, s));
        return r;
    }

    public static View spacer(Context c, int hDp) {
        View v = new View(c);
        v.setLayoutParams(new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, Theme.dp(c, hDp)));
        return v;
    }

    /** A rule is always one hairline tall, whatever layout params the caller passes. */
    public static View hairline(Context c) {
        final int thickness = Math.max(1, Theme.dp(c, 0.8f));
        View v = new View(c) {
            @Override protected void onMeasure(int w, int h) {
                setMeasuredDimension(MeasureSpec.getSize(w), thickness);
            }
        };
        v.setBackgroundColor(Theme.LINE_SOFT);
        return v;
    }

    public static View fill(Context c, int hDp) {
        View v = new View(c);
        v.setLayoutParams(new LinearLayout.LayoutParams(0, Theme.dp(c, hDp), 1f));
        return v;
    }

    private static android.graphics.drawable.Drawable pressable(Context c, int fill, int radiusDp, int ripple) {
        GradientDrawable bg = Theme.round(c, fill, radiusDp);
        RippleDrawable rd = new RippleDrawable(ColorStateList.valueOf(ripple), bg, null);
        return rd;
    }

    public static TextView button(Context c, String s, boolean primary) {
        TextView t = text(c, s, 14f, primary ? Theme.PAPER : Theme.INK, Theme.bodyStrong(c));
        t.setGravity(Gravity.CENTER);
        t.setMinHeight(Theme.dp(c, 48));
        t.setPadding(Theme.dp(c, 18), Theme.dp(c, 16), Theme.dp(c, 18), Theme.dp(c, 16));
        if (primary) {
            t.setBackground(pressable(c, Theme.INK, 0, Theme.alpha(0xFFFFFFFF, 0.18f)));
        } else {
            GradientDrawable bg = Theme.outline(c, Theme.PAPER3, Theme.INK, 1f, 0);
            t.setBackground(new RippleDrawable(ColorStateList.valueOf(Theme.alpha(Theme.INK, 0.10f)), bg, null));
        }
        t.setClickable(true);
        t.setFocusable(true);
        return t;
    }

    public static TextView ghostButton(Context c, String s) {
        TextView t = text(c, s, 13f, Theme.INK, Theme.bodyStrong(c));
        t.setGravity(Gravity.CENTER);
        t.setMinHeight(Theme.dp(c, 48));
        t.setPadding(Theme.dp(c, 14), Theme.dp(c, 11), Theme.dp(c, 14), Theme.dp(c, 11));
        GradientDrawable bg = Theme.outline(c, 0x00000000, Theme.LINE, 1f, 0);
        t.setBackground(new RippleDrawable(ColorStateList.valueOf(Theme.alpha(Theme.INK, 0.10f)), bg, null));
        t.setClickable(true);
        return t;
    }

    public static TextView pill(Context c, String s, boolean active) {
        TextView t = text(c, s, 12f, active ? Theme.PAPER : Theme.INK, Theme.bodyStrong(c));
        t.setGravity(Gravity.CENTER);
        t.setMinHeight(Theme.dp(c, 48));
        t.setPadding(Theme.dp(c, 12), Theme.dp(c, 8), Theme.dp(c, 12), Theme.dp(c, 8));
        GradientDrawable bg = active
                ? Theme.round(c, Theme.INK, 0)
                : Theme.outline(c, 0x00000000, Theme.LINE, 1f, 0);
        t.setBackground(new RippleDrawable(ColorStateList.valueOf(Theme.alpha(Theme.INK, 0.10f)), bg, null));
        t.setClickable(true);
        return t;
    }

    public static TextView chip(Context c, String s, boolean active) {
        TextView t = text(c, s, 12.5f, active ? Theme.PAPER : Theme.INK, active ? Theme.bodyStrong(c) : Theme.body(c));
        t.setGravity(Gravity.CENTER);
        t.setMinHeight(Theme.dp(c, 48));
        t.setPadding(Theme.dp(c, 13), Theme.dp(c, 9), Theme.dp(c, 13), Theme.dp(c, 9));
        GradientDrawable bg = active
                ? Theme.round(c, Theme.INK, 0)
                : Theme.outline(c, 0x00000000, Theme.LINE, 1f, 0);
        t.setBackground(new RippleDrawable(ColorStateList.valueOf(Theme.alpha(Theme.INK, 0.10f)), bg, null));
        t.setClickable(true);
        return t;
    }

    public static EditText field(Context c, String hint) {
        EditText e = new EditText(c);
        e.setHint(hint);
        e.setTextSize(TypedValue.COMPLEX_UNIT_SP, 16f);
        e.setTypeface(Theme.body(c));
        e.setTextColor(Theme.INK);
        e.setHintTextColor(Theme.INK_MUTE);
        e.setMinHeight(Theme.dp(c, 52));
        e.setBackgroundTintList(new ColorStateList(new int[][]{new int[]{android.R.attr.state_focused},new int[]{}},
                new int[]{Theme.ACCENT, Theme.LINE}));
        e.setPaddingRelative(0, Theme.dp(c, 8), 0, Theme.dp(c, 9));
        e.setTextDirection(View.TEXT_DIRECTION_FIRST_STRONG);
        e.setSingleLine(true);
        e.setInputType(InputType.TYPE_CLASS_TEXT);
        e.setIncludeFontPadding(false);
        return e;
    }

    public static EditText passwordField(Context c, String hint) {
        EditText e = field(c, hint);
        e.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
        return e;
    }

    public static EditText emailField(Context c, String hint) {
        EditText e = field(c, hint);
        e.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS);
        return e;
    }

    public static EditText phoneField(Context c, String hint) {
        EditText e = field(c, hint);
        e.setInputType(InputType.TYPE_CLASS_PHONE);
        e.setTextDirection(View.TEXT_DIRECTION_LTR);
        return e;
    }

    public static TextView money(Context c, int value, float sp, int color) {
        return text(c, money(value), sp, color, Theme.bodyStrong(c));
    }

    public static String money(int value) {
        String n = String.format(java.util.Locale.US, "%,d", value);
        return Lang.ar() ? n + " ج.م" : "EGP " + n;
    }

    public static boolean motionEnabled() {
        return android.os.Build.VERSION.SDK_INT >= 26 && android.animation.ValueAnimator.areAnimatorsEnabled();
    }

    public static void arrive(View view) {
        if (!motionEnabled() || !view.isAttachedToWindow()) return;
        view.setTranslationY(Theme.dp(view.getContext(), 12));
        view.setAlpha(.65f);
        view.animate().translationY(0).alpha(1).setDuration(320)
                .setInterpolator(new android.view.animation.DecelerateInterpolator(1.7f)).start();
    }

    public static void toast(Context c, String msg) {
        Toast.makeText(c, msg, Toast.LENGTH_SHORT).show();
    }

    public static LinearLayout.LayoutParams lp(int w, int h) {
        return new LinearLayout.LayoutParams(w, h);
    }

    public static LinearLayout.LayoutParams lp(int w, int h, float weight) {
        return new LinearLayout.LayoutParams(w, h, weight);
    }

    public static LinearLayout.LayoutParams matchWrap() {
        return new LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT);
    }

    public static void pad(View v, Context c, float l, float t, float r, float b) {
        v.setPaddingRelative(Theme.dp(c, l), Theme.dp(c, t), Theme.dp(c, r), Theme.dp(c, b));
    }

    public static void margins(View v, Context c, float l, float t, float r, float b) {
        ViewGroup.LayoutParams p = v.getLayoutParams();
        if (p instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams m = (ViewGroup.MarginLayoutParams) p;
            m.setMarginStart(Theme.dp(c, l));
            m.topMargin = Theme.dp(c, t);
            m.setMarginEnd(Theme.dp(c, r));
            m.bottomMargin = Theme.dp(c, b);
            v.setLayoutParams(m);
        }
    }
}
