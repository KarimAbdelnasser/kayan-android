package app.kayan.store;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;

import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.util.Locale;

public final class Lang {
    private static String code = "en";
    private static JSONObject dict = new JSONObject();

    static void init(Context c) {
        try {
            dict = new JSONObject(read(c, "i18n.json"));
        } catch (Exception e) {
            dict = new JSONObject();
        }
        code = Store.lang();
    }

    public static String code() {
        return code;
    }

    public static boolean ar() {
        return "ar".equals(code);
    }

    public static void set(String c) {
        code = c;
        Store.setLang(c);
    }

    public static void toggle() {
        set(ar() ? "en" : "ar");
    }

    public static String t(String key) {
        return t(key, (String[]) null);
    }

    public static String t(String key, String... kv) {
        JSONObject o = dict.optJSONObject(key);
        String s = key;
        if (o != null) {
            String v = o.optString(code, "");
            if (v.isEmpty()) v = o.optString("en", key);
            s = v;
        }
        if (kv != null) {
            for (int i = 0; i + 1 < kv.length; i += 2) {
                s = s.replace("{" + kv[i] + "}", kv[i + 1]);
            }
        }
        return s;
    }

    static Context wrap(Context base) {
        Configuration cfg = new Configuration(base.getResources().getConfiguration());
        Locale loc = new Locale(code);
        cfg.setLocale(loc);
        if (Build.VERSION.SDK_INT >= 17) {
            cfg.setLayoutDirection(loc);
        }
        return base.createConfigurationContext(cfg);
    }

    static String read(Context c, String asset) {
        try {
            InputStream in = c.getAssets().open(asset);
            ByteArrayOutputStream out = new ByteArrayOutputStream();
            byte[] buf = new byte[8192];
            int n;
            while ((n = in.read(buf)) > 0) out.write(buf, 0, n);
            in.close();
            return new String(out.toByteArray(), "UTF-8");
        } catch (Exception e) {
            return "";
        }
    }
}
