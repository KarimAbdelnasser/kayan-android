package app.kayan.store;

import android.graphics.Insets;
import android.os.Looper;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import org.json.JSONObject;
import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.robolectric.Robolectric;
import org.robolectric.RobolectricTestRunner;
import org.robolectric.annotation.Config;
import java.util.ArrayList;
import java.util.List;
import static org.junit.Assert.*;
import static org.robolectric.Shadows.shadowOf;

@RunWith(RobolectricTestRunner.class)
@Config(sdk=35, qualifiers="w390dp-h844dp-mdpi")
public class WindowSafetyTest {
    @Before public void setup() {
        Store.setLang("en"); Lang.set("en"); Store.clearSession(); Store.setCart(new ArrayList<>());
        Api.setTransport((method, path, body, token) -> {
            Api.Res r = new Api.Res(); r.ok = true; r.status = 200; r.json = new JSONObject(); return r;
        });
    }

    private void layout(BaseActivity a, int keyboard, int nav) {
        a.root.dispatchApplyWindowInsets(new WindowInsets.Builder()
                .setInsets(WindowInsets.Type.statusBars(), Insets.of(0, 32, 0, 0))
                .setVisible(WindowInsets.Type.statusBars(), true)
                .setInsets(WindowInsets.Type.navigationBars(), Insets.of(0, 0, 0, nav))
                .setVisible(WindowInsets.Type.navigationBars(), true)
                .setInsets(WindowInsets.Type.displayCutout(), Insets.of(7, 37, 5, 0))
                .setVisible(WindowInsets.Type.displayCutout(), true)
                .setInsets(WindowInsets.Type.ime(), Insets.of(0, 0, 0, keyboard))
                .setVisible(WindowInsets.Type.ime(), keyboard > 0).build());
        a.root.measure(View.MeasureSpec.makeMeasureSpec(390, View.MeasureSpec.EXACTLY), View.MeasureSpec.makeMeasureSpec(844, View.MeasureSpec.EXACTLY));
        a.root.layout(0, 0, 390, 844);
        shadowOf(Looper.getMainLooper()).idle();
    }

    @Test public void sharedChromeClearsBarsAndCutoutOnEveryScreen() {
        for (Class<? extends BaseActivity> screen : List.of(HomeActivity.class, ShopActivity.class,
                ProductActivity.class, CartActivity.class, CheckoutActivity.class, OrderActivity.class,
                TrackActivity.class, AccountActivity.class, WishlistActivity.class)) {
            var controller = Robolectric.buildActivity(screen).setup();
            BaseActivity a = controller.get();
            for (int nav : new int[]{24,48}) {
                layout(a,0,nav);
                LinearLayout chrome = (LinearLayout)a.root.getChildAt(0);
                assertEquals(screen.getSimpleName(), 37, chrome.getTop());
                assertEquals(screen.getSimpleName(), 844-nav, chrome.getBottom());
                assertEquals(7, chrome.getLeft());
                assertEquals(385, chrome.getRight());
            }
            controller.pause().stop().destroy();
        }
    }

    @Test public void allCheckoutEditorsFitAboveKeyboardEnglishAndArabic() {
        for(String language: new String[]{"en", "ar"}) {
            Store.setLang(language); Lang.set(language);
            var controller = Robolectric.buildActivity(CheckoutActivity.class).setup();
            CheckoutActivity a=controller.get();
            List<EditText> editors=new ArrayList<>(); collect(a.scrollBody,editors);
            assertEquals(6, editors.size());
            for(EditText editor:editors) {
                layout(a,0,48);
                assertTrue(editor.requestFocus());
                layout(a,430,48);
                ScrollView scroll=(ScrollView)a.scrollBody.getParent();
                int[] viewport=new int[2], field=new int[2];
                scroll.getLocationInWindow(viewport); editor.getLocationInWindow(field);
                assertTrue(language+": "+editor.getHint()+" above viewport", field[1]>=viewport[1]);
                assertTrue(language+": "+editor.getHint()+" below viewport", field[1]+editor.getHeight()<=viewport[1]+scroll.getHeight());
                assertEquals(414, ((View)a.root.getChildAt(0)).getBottom());
                assertEquals(View.GONE,a.stickyBar.getVisibility());
                layout(a,0,48);
                assertEquals(View.VISIBLE,a.stickyBar.getVisibility());
            }
            controller.pause().stop().destroy();
        }
    }

    private void collect(View view,List<EditText> into) {
        if(view instanceof EditText) into.add((EditText)view);
        if(view instanceof ViewGroup) for(int i=0;i<((ViewGroup)view).getChildCount();i++) collect(((ViewGroup)view).getChildAt(i),into);
    }
}
