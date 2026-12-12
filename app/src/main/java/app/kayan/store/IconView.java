package app.kayan.store;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;

/** Hand-drawn line icons: no icon font, no image assets, correct in RTL. */
public class IconView extends View {
    public static final int HOME = 0, GRID = 1, BAG = 2, HEART = 3, USER = 4,
            BACK = 5, PLUS = 6, MINUS = 7, ARROW = 8, CLOSE = 9, SEARCH = 10, CHECK = 11, TICKET = 12;

    private int icon = HOME;
    private int color = Theme.INK;
    private float strokeDp = 1.6f;
    private boolean filled = false;
    private int badge = -1;
    private final Paint p = new Paint(Paint.ANTI_ALIAS_FLAG);
    private final Paint tp = new Paint(Paint.ANTI_ALIAS_FLAG);

    public IconView(Context c) {
        super(c);
        setWillNotDraw(false);
    }

    public IconView icon(int i) { icon = i; invalidate(); return this; }
    public IconView color(int col) { color = col; invalidate(); return this; }
    public IconView filled(boolean f) { filled = f; invalidate(); return this; }
    public IconView weight(float dp) { strokeDp = dp; invalidate(); return this; }
    public IconView badge(int n) { badge = n; invalidate(); return this; }

    @Override protected void onDraw(Canvas cv) {
        float w = getWidth(), h = getHeight();
        float s = Math.min(w, h);
        float ox = (w - s) / 2f, oy = (h - s) / 2f;
        p.setStyle(filled ? Paint.Style.FILL : Paint.Style.STROKE);
        p.setStrokeWidth(Math.max(1f, s / 24f * strokeDp));
        p.setColor(color);
        p.setStrokeCap(Paint.Cap.ROUND);
        p.setStrokeJoin(Paint.Join.ROUND);
        boolean rtl = getLayoutDirection() == LAYOUT_DIRECTION_RTL;
        cv.save();
        cv.translate(ox, oy);
        cv.scale(s / 24f, s / 24f);
        Path path = new Path();
        switch (icon) {
            case HOME:
                path.moveTo(4f, 11.2f); path.lineTo(12f, 4.4f); path.lineTo(20f, 11.2f);
                cv.drawPath(path, p);
                path.reset();
                path.moveTo(6.6f, 10.4f); path.lineTo(6.6f, 19.4f); path.lineTo(17.4f, 19.4f); path.lineTo(17.4f, 10.4f);
                cv.drawPath(path, p);
                break;
            case GRID:
                cv.drawRoundRect(new RectF(4f, 4f, 10.6f, 10.6f), 1.6f, 1.6f, p);
                cv.drawRoundRect(new RectF(13.4f, 4f, 20f, 10.6f), 1.6f, 1.6f, p);
                cv.drawRoundRect(new RectF(4f, 13.4f, 10.6f, 20f), 1.6f, 1.6f, p);
                cv.drawRoundRect(new RectF(13.4f, 13.4f, 20f, 20f), 1.6f, 1.6f, p);
                break;
            case BAG:
                cv.drawRoundRect(new RectF(4.8f, 8.4f, 19.2f, 20.2f), 2.6f, 2.6f, p);
                cv.drawArc(new RectF(8.6f, 4.2f, 15.4f, 11.4f), 180f, 180f, false, p);
                break;
            case HEART:
                path.moveTo(12f, 19.8f);
                path.cubicTo(6.6f, 16.1f, 4f, 13.1f, 4f, 9.7f);
                path.cubicTo(4f, 7f, 6f, 5.1f, 8.4f, 5.1f);
                path.cubicTo(10.1f, 5.1f, 11.4f, 6.1f, 12f, 7.3f);
                path.cubicTo(12.6f, 6.1f, 13.9f, 5.1f, 15.6f, 5.1f);
                path.cubicTo(18f, 5.1f, 20f, 7f, 20f, 9.7f);
                path.cubicTo(20f, 13.1f, 17.4f, 16.1f, 12f, 19.8f);
                path.close();
                cv.drawPath(path, p);
                break;
            case USER:
                cv.drawCircle(12f, 8.4f, 3.5f, p);
                path.moveTo(5.6f, 19.9f);
                path.cubicTo(5.6f, 15.8f, 8.4f, 14f, 12f, 14f);
                path.cubicTo(15.6f, 14f, 18.4f, 15.8f, 18.4f, 19.9f);
                cv.drawPath(path, p);
                break;
            case BACK:
                if (rtl) { path.moveTo(9.6f, 5.4f); path.lineTo(16.4f, 12f); path.lineTo(9.6f, 18.6f); }
                else { path.moveTo(14.4f, 5.4f); path.lineTo(7.6f, 12f); path.lineTo(14.4f, 18.6f); }
                cv.drawPath(path, p);
                break;
            case PLUS:
                path.moveTo(12f, 5.4f); path.lineTo(12f, 18.6f);
                path.moveTo(5.4f, 12f); path.lineTo(18.6f, 12f);
                cv.drawPath(path, p);
                break;
            case MINUS:
                path.moveTo(5.4f, 12f); path.lineTo(18.6f, 12f);
                cv.drawPath(path, p);
                break;
            case ARROW:
                path.moveTo(4.6f, 12f); path.lineTo(19.4f, 12f);
                if (rtl) { path.moveTo(13.6f, 6.4f); path.lineTo(19.4f, 12f); path.lineTo(13.6f, 17.6f); }
                else { path.moveTo(13.6f, 6.4f); path.lineTo(19.4f, 12f); path.lineTo(13.6f, 17.6f); }
                cv.drawPath(path, p);
                break;
            case CLOSE:
                path.moveTo(6f, 6f); path.lineTo(18f, 18f);
                path.moveTo(18f, 6f); path.lineTo(6f, 18f);
                cv.drawPath(path, p);
                break;
            case SEARCH:
                cv.drawCircle(10.8f, 10.8f, 5.8f, p);
                path.moveTo(15f, 15f); path.lineTo(19.8f, 19.8f);
                cv.drawPath(path, p);
                break;
            case CHECK:
                path.moveTo(5.4f, 12.6f); path.lineTo(10f, 17.2f); path.lineTo(18.6f, 7f);
                cv.drawPath(path, p);
                break;
            case TICKET:
                cv.drawRoundRect(new RectF(3.6f, 6.4f, 20.4f, 17.6f), 2.2f, 2.2f, p);
                path.moveTo(12f, 6.4f); path.lineTo(12f, 17.6f);
                cv.drawPath(path, p);
                break;
            default:
                break;
        }
        cv.restore();

        if (badge > 0) {
            float r = s * 0.30f;
            float cx = rtl ? ox + r : ox + s - r;
            float cy = oy + r;
            Paint bp = new Paint(Paint.ANTI_ALIAS_FLAG);
            bp.setColor(Theme.ACCENT);
            cv.drawCircle(cx, cy, r, bp);
            tp.setColor(Theme.PAPER);
            tp.setTextAlign(Paint.Align.CENTER);
            tp.setTextSize(r * 1.35f);
            tp.setFakeBoldText(true);
            tp.setTypeface(Theme.bodyStrong(getContext()));
            float ty = cy - (tp.descent() + tp.ascent()) / 2f;
            cv.drawText(String.valueOf(Math.min(badge, 99)), cx, ty, tp);
        }
    }
}
