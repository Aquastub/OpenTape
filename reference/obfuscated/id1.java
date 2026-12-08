package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class id1 extends Drawable {
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final float d;
    public final float e;
    public final boolean f;
    public final int g;
    public final int h;

    public id1(Context context, int i, boolean z) {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        this.c = paint3;
        float f = context.getResources().getDisplayMetrics().density;
        this.d = (20.0f * f) / 2.0f;
        this.e = f;
        this.g = qd.l(context, 3);
        this.h = qd.l(context, 20);
        this.f = z;
        paint.setColor(i);
        paint2.setColor(1291845632);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(f * 0.75f);
        paint3.setColor(637534208);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        float exactCenterX = bounds.exactCenterX();
        float exactCenterY = bounds.exactCenterY();
        float f = this.e;
        float f2 = this.d;
        canvas.drawCircle(exactCenterX, exactCenterY + f, (f * 0.5f) + f2, this.b);
        canvas.drawCircle(exactCenterX, exactCenterY, f2, this.a);
        if (this.f) {
            Paint paint = this.c;
            canvas.drawCircle(exactCenterX, exactCenterY, f2 - (paint.getStrokeWidth() / 2.0f), paint);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return (this.g * 2) + this.h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return (this.g * 2) + this.h;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final boolean getPadding(Rect rect) {
        int i = this.g;
        rect.set(i, 0, i, 0);
        return true;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
    }
}
