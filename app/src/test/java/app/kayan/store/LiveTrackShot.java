package app.kayan.store;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.View;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.RuntimeEnvironment;
import org.robolectric.android.controller.ActivityController;
import org.robolectric.annotation.Config;
import org.robolectric.annotation.GraphicsMode;
import org.robolectric.shadows.ShadowLooper;

import java.io.File;
import java.io.FileOutputStream;

import static org.junit.Assert.assertTrue;

/** Renders the app's tracking screen for a live order, so the real timeline is looked at. */
@RunWith(RobolectricTestRunner.class)
@Config(sdk = 34, qualifiers = "w411dp-h891dp-xxhdpi")
@GraphicsMode(GraphicsMode.Mode.NATIVE)
public class LiveTrackShot {

    private static final int W = 1080;
    private static final int H = 2340;
    private static final String ORDER_ID = "189f1e18-5007-45fa-80df-0be0d32896f0";

    @Test public void rendersLiveOrder() throws Exception {
        Api.setTransport(null);
        Store.setLang("en");
        Lang.set("en");
        Img.setSync(true);

        Intent intent = new Intent(RuntimeEnvironment.getApplication(), OrderActivity.class);
        intent.putExtra("id", ORDER_ID);
        ActivityController<OrderActivity> controller = Robolectric.buildActivity(OrderActivity.class, intent).setup();
        OrderActivity activity = controller.get();

        long end = System.currentTimeMillis() + 15000;
        while (System.currentTimeMillis() < end) {
            ShadowLooper.idleMainLooper();
            Thread.sleep(150);
        }

        View root = activity.getWindow().getDecorView();
        root.measure(View.MeasureSpec.makeMeasureSpec(W, View.MeasureSpec.EXACTLY),
                View.MeasureSpec.makeMeasureSpec(H, View.MeasureSpec.EXACTLY));
        root.layout(0, 0, W, H);
        Bitmap bmp = Bitmap.createBitmap(W, H, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bmp);
        root.draw(canvas);
        File dir = new File("build/shots");
        dir.mkdirs();
        FileOutputStream out = new FileOutputStream(new File(dir, "20-live-track.png"));
        bmp.compress(Bitmap.CompressFormat.PNG, 100, out);
        out.close();
        assertTrue(bmp.getWidth() == W);
        System.out.println("LIVE_TRACK_SHOT=build/shots/20-live-track.png");
    }
}
