package app.kayan.store;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;

/** Fixed-ratio plate frame: every product image gets the same 4:5 window. */
public class AspectFrame extends ViewGroup {
    private float ratio = 1.25f;

    public AspectFrame(Context c) { super(c); }
    public AspectFrame(Context c, AttributeSet a) { super(c, a); }

    public AspectFrame ratio(float r) { ratio = r; requestLayout(); return this; }

    @Override protected void onMeasure(int wSpec, int hSpec) {
        int w = MeasureSpec.getSize(wSpec);
        int h = Math.round(w * ratio);
        setMeasuredDimension(w, h);
        for (int i = 0; i < getChildCount(); i++) {
            View child = getChildAt(i);
            child.measure(MeasureSpec.makeMeasureSpec(w, MeasureSpec.EXACTLY),
                    MeasureSpec.makeMeasureSpec(h, MeasureSpec.EXACTLY));
        }
    }

    @Override protected void onLayout(boolean changed, int l, int t, int r, int b) {
        for (int i = 0; i < getChildCount(); i++) {
            View child = getChildAt(i);
            child.layout(0, 0, getWidth(), getHeight());
        }
    }
}
