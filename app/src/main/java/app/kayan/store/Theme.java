package app.kayan.store;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;

import java.util.HashMap;
import java.util.Map;

public final class Theme {
    public static int PAPER = 0xFFF1EBE1;
    public static int PAPER2 = 0xFFE8E0D3;
    public static int PAPER3 = 0xFFFBF8F2;
    public static int INK = 0xFF14120F;
    public static int INK_SOFT = 0xFF55504A;
    public static int INK_MUTE = 0xFF8A8377;
    public static int LINE = 0xFFCFC5B5;
    public static int LINE_SOFT = 0xFFDED5C7;
    public static int ACCENT = 0xFFD0451F;
    public static int DEEP = 0xFF17332C;

    public static boolean dark = false;

    /** Light is the paper original; dark is the same ink-and-paper language after hours. */
    public static void apply(Context c) {
        dark = c.getSharedPreferences("kayan", Context.MODE_PRIVATE).getBoolean("dark", false);
        if (dark) {
            PAPER = 0xFF161310; PAPER2 = 0xFF201B15; PAPER3 = 0xFF26201A;
            INK = 0xFFF1EBE1; INK_SOFT = 0xFFD8CEBE; INK_MUTE = 0xFFA39A89;
            LINE = 0xFF453D31; LINE_SOFT = 0xFF322B22;
            ACCENT = 0xFFF0643A; DEEP = 0xFF7FC7B2;
        } else {
            PAPER = 0xFFF1EBE1; PAPER2 = 0xFFE8E0D3; PAPER3 = 0xFFFBF8F2;
            INK = 0xFF14120F; INK_SOFT = 0xFF55504A; INK_MUTE = 0xFF8A8377;
            LINE = 0xFFCFC5B5; LINE_SOFT = 0xFFDED5C7;
            ACCENT = 0xFFD0451F; DEEP = 0xFF17332C;
        }
    }

    public static void toggleDark(Context c) {
        c.getSharedPreferences("kayan", Context.MODE_PRIVATE).edit().putBoolean("dark", !dark).apply();
        apply(c);
    }

    private static final Map<String, Typeface> CACHE = new HashMap<>();

    private static Typeface load(Context c, String file) {
        Typeface tf = CACHE.get(file);
        if (tf == null) {
            try {
                tf = Typeface.createFromAsset(c.getAssets(), "fonts/" + file);
            } catch (Exception e) {
                tf = Typeface.SERIF;
            }
            CACHE.put(file, tf);
        }
        return tf;
    }

    public static Typeface display(Context c) {
        return Lang.ar() ? load(c, "amiri-700.ttf") : load(c, "fraunces-600.ttf");
    }

    public static Typeface displayRegular(Context c) {
        return Lang.ar() ? load(c, "amiri-400.ttf") : load(c, "fraunces-400.ttf");
    }

    public static Typeface body(Context c) {
        return Lang.ar() ? load(c, "plexar-400.ttf") : load(c, "inter-400.ttf");
    }

    public static Typeface bodyStrong(Context c) {
        return Lang.ar() ? load(c, "plexar-500.ttf") : load(c, "inter-600.ttf");
    }

    public static int dp(Context c, float v) {
        return Math.round(v * c.getResources().getDisplayMetrics().density);
    }

    public static int alpha(int color, float a) {
        return Color.argb(Math.round(255 * a), Color.red(color), Color.green(color), Color.blue(color));
    }

    public static GradientDrawable round(Context c, int fill, float radiusDp) {
        GradientDrawable d = new GradientDrawable();
        d.setShape(GradientDrawable.RECTANGLE);
        d.setColor(fill);
        d.setCornerRadius(dp(c, radiusDp));
        return d;
    }

    public static GradientDrawable outline(Context c, int fill, int stroke, float strokeDp, float radiusDp) {
        GradientDrawable d = round(c, fill, radiusDp);
        d.setStroke(Math.max(1, dp(c, strokeDp)), stroke);
        return d;
    }

    public static GradientDrawable oval(Context c, int fill) {
        GradientDrawable d = new GradientDrawable();
        d.setShape(GradientDrawable.OVAL);
        d.setColor(fill);
        return d;
    }
}
