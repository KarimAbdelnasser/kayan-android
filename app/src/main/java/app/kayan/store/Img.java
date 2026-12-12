package app.kayan.store;

import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Looper;
import android.util.LruCache;
import android.widget.ImageView;

import org.json.JSONObject;

import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/** Product plates. Bundled with the app, so the shelf never shows a hole. */
public final class Img {
    private static JSONObject map = new JSONObject();
    private static LruCache<String, Bitmap> cache;
    private static final ExecutorService IO = Executors.newFixedThreadPool(2);
    private static final Handler MAIN = new Handler(Looper.getMainLooper());
    private static boolean sync = false;

    static void init(android.content.Context c) {
        try {
            map = new JSONObject(Lang.read(c, "images.json"));
        } catch (Exception e) {
            map = new JSONObject();
        }
        int maxKb = (int) (Runtime.getRuntime().maxMemory() / 1024 / 6);
        cache = new LruCache<String, Bitmap>(Math.min(maxKb, 20 * 1024)) {
            @Override protected int sizeOf(String key, Bitmap value) {
                return value.getByteCount() / 1024;
            }
        };
    }

    static void setSync(boolean s) {
        sync = s;
    }

    private static String assetFor(String name, boolean detail) {
        JSONObject o = map.optJSONObject(name);
        if (o == null) return null;
        return o.optString(detail ? "detail" : "hero", null);
    }

    public static void into(final ImageView iv, final Product p, final boolean detail) {
        final int target = detail ? 1000 : 560;
        final String key = p.name + (detail ? "#d" : "#h") + target;
        iv.setTag(key);
        Bitmap hit = cache.get(key);
        if (hit != null) {
            iv.setImageBitmap(hit);
            iv.setBackgroundColor(Theme.PAPER2);
            return;
        }
        iv.setImageDrawable(null);
        iv.setBackgroundColor(Theme.PAPER2);
        Runnable job = new Runnable() {
            @Override public void run() {
                final Bitmap bmp = load(p, detail, target);
                if (bmp != null) cache.put(key, bmp);
                MAIN.post(new Runnable() {
                    @Override public void run() {
                        if (key.equals(iv.getTag()) && bmp != null) {
                            iv.setImageBitmap(bmp);
                            iv.setBackgroundColor(Theme.PAPER2);
                        }
                    }
                });
            }
        };
        if (sync) job.run();
        else IO.execute(job);
    }

    private static Bitmap load(Product p, boolean detail, int target) {
        try {
            if (!p.photo.isEmpty() && p.photo.startsWith("http")) {
                Bitmap net = fromUrl(p.photo);
                if (net != null) return net;
            }
            String asset = assetFor(p.name, detail);
            if (asset == null) asset = assetFor(p.name, false);
            if (asset == null) asset = "img/placeholder.webp";
            return fromAsset(asset, target);
        } catch (Exception e) {
            return null;
        }
    }

    private static Bitmap fromAsset(String path, int target) throws Exception {
        AssetManager am = App.ctx.getAssets();
        BitmapFactory.Options bounds = new BitmapFactory.Options();
        bounds.inJustDecodeBounds = true;
        InputStream in = am.open(path);
        BitmapFactory.decodeStream(in, null, bounds);
        in.close();
        BitmapFactory.Options opts = new BitmapFactory.Options();
        opts.inSampleSize = sample(bounds, target);
        opts.inPreferredConfig = Bitmap.Config.RGB_565;
        in = am.open(path);
        Bitmap bmp = BitmapFactory.decodeStream(in, null, opts);
        in.close();
        return bmp;
    }

    private static Bitmap fromUrl(String url) throws Exception {
        HttpURLConnection c = (HttpURLConnection) new URL(url).openConnection();
        c.setConnectTimeout(10000);
        c.setReadTimeout(15000);
        InputStream in = c.getInputStream();
        BitmapFactory.Options opts = new BitmapFactory.Options();
        opts.inPreferredConfig = Bitmap.Config.RGB_565;
        Bitmap bmp = BitmapFactory.decodeStream(in, null, opts);
        in.close();
        c.disconnect();
        return bmp;
    }

    private static int sample(BitmapFactory.Options bounds, int target) {
        int h = bounds.outHeight;
        int w = bounds.outWidth;
        int sample = 1;
        while (h / sample > target * 2 || w / sample > target * 2) sample *= 2;
        return sample;
    }
}
