package app.kayan.store;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/** Chips that wrap onto as many lines as they need, right to left in Arabic. */
public class FlowRow extends ViewGroup {
    private int gapX;
    private int gapY;

    public FlowRow(Context c) {
        super(c);
        gapX = Theme.dp(c, 8);
        gapY = Theme.dp(c, 8);
    }

    public FlowRow gap(int xDp, int yDp) {
        gapX = Theme.dp(getContext(), xDp);
        gapY = Theme.dp(getContext(), yDp);
        return this;
    }

    @Override protected void onMeasure(int wSpec, int hSpec) {
        int width = MeasureSpec.getSize(wSpec);
        int inner = width - getPaddingLeft() - getPaddingRight();
        int x = 0, y = getPaddingTop(), rowH = 0;
        for (int i = 0; i < getChildCount(); i++) {
            View child = getChildAt(i);
            child.measure(MeasureSpec.makeMeasureSpec(inner, MeasureSpec.AT_MOST),
                    MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED));
            int w = child.getMeasuredWidth();
            if (x > 0 && x + w > inner) {
                x = 0;
                y += rowH + gapY;
                rowH = 0;
            }
            x += w + gapX;
            rowH = Math.max(rowH, child.getMeasuredHeight());
        }
        setMeasuredDimension(width, y + rowH + getPaddingBottom());
    }

    @Override protected void onLayout(boolean changed, int l, int t, int r, int b) {
        int width = getWidth();
        int inner = width - getPaddingLeft() - getPaddingRight();
        boolean rtl = getLayoutDirection() == LAYOUT_DIRECTION_RTL;
        int x = 0, y = getPaddingTop(), rowH = 0;
        for (int i = 0; i < getChildCount(); i++) {
            View child = getChildAt(i);
            int w = child.getMeasuredWidth();
            int h = child.getMeasuredHeight();
            if (x > 0 && x + w > inner) {
                x = 0;
                y += rowH + gapY;
                rowH = 0;
            }
            int left = rtl
                    ? getPaddingLeft() + inner - x - w
                    : getPaddingLeft() + x;
            child.layout(left, y, left + w, y + h);
            x += w + gapX;
            rowH = Math.max(rowH, h);
        }
    }
}
