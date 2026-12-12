package app.kayan.store;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;

import java.util.HashMap;
import java.util.Map;

public final class Theme {
    public static final int PAPER = 0xFFF5EFE6;
    public static final int PAPER2 = 0xFFEBE0D1;
    public static final int PAPER3 = 0xFFFCF8F1;
    public static final int INK = 0xFF18130F;
    public static final int INK_SOFT = 0xFF514438;
    public static final int INK_MUTE = 0xFF756455;
    public static final int LINE = 0xFFCBBCAA;
    public static final int LINE_SOFT = 0xFFE3D6C5;
    public static final int ACCENT = 0xFFAE391F;
    public static final int DEEP = 0xFF30211D;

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
