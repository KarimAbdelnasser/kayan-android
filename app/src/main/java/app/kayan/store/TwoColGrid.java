package app.kayan.store;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;

/** Two (or more) equal columns of cards, flowing top to bottom, mirrored in RTL. */
public class TwoColGrid extends ViewGroup {
    private int cols = 2;
    private int gapX;
    private int gapY;

    public TwoColGrid(Context c) {
        super(c);
        gapX = Theme.dp(c, 12);
        gapY = Theme.dp(c, 20);
    }

    public TwoColGrid gap(int xDp, int yDp) {
        gapX = Theme.dp(getContext(), xDp);
        gapY = Theme.dp(getContext(), yDp);
        return this;
    }

    public TwoColGrid cols(int n) {
        cols = n;
        return this;
    }

    @Override protected void onMeasure(int wSpec, int hSpec) {
        int width = MeasureSpec.getSize(wSpec);
        int inner = width - getPaddingLeft() - getPaddingRight();
        int colW = (inner - gapX * (cols - 1)) / cols;
        int childW = MeasureSpec.makeMeasureSpec(colW, MeasureSpec.EXACTLY);
        int total = getPaddingTop() + getPaddingBottom();
        int rows = (getChildCount() + cols - 1) / cols;
        for (int r = 0; r < rows; r++) {
            int rowH = 0;
            for (int c = 0; c < cols; c++) {
                int i = r * cols + c;
                if (i >= getChildCount()) break;
                View child = getChildAt(i);
                child.measure(childW, MeasureSpec.makeMeasureSpec(0, MeasureSpec.UNSPECIFIED));
                rowH = Math.max(rowH, child.getMeasuredHeight());
            }
            total += rowH + (r < rows - 1 ? gapY : 0);
        }
        setMeasuredDimension(width, total);
    }

    @Override protected void onLayout(boolean changed, int l, int t, int r, int b) {
        int width = getWidth();
        int inner = width - getPaddingLeft() - getPaddingRight();
        int colW = (inner - gapX * (cols - 1)) / cols;
        boolean rtl = getLayoutDirection() == LAYOUT_DIRECTION_RTL;
        int rows = (getChildCount() + cols - 1) / cols;
        int y = getPaddingTop();
        for (int row = 0; row < rows; row++) {
            int rowH = 0;
            for (int col = 0; col < cols; col++) {
                int i = row * cols + col;
                if (i >= getChildCount()) break;
                View child = getChildAt(i);
                int logical = col;
                int x = rtl
                        ? getPaddingLeft() + inner - (logical + 1) * colW - logical * gapX
                        : getPaddingLeft() + logical * (colW + gapX);
                child.layout(x, y, x + colW, y + child.getMeasuredHeight());
                rowH = Math.max(rowH, child.getMeasuredHeight());
            }
            y += rowH + gapY;
        }
    }
}
