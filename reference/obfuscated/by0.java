package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.graphics.drawable.Drawable;
import android.os.SystemClock;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class by0 extends Drawable {
    public final float d;
    public final int[] e;
    public SweepGradient g;
    public final Paint a = new Paint(1);
    public final Matrix b = new Matrix();
    public final RectF c = new RectF();
    public final long f = SystemClock.uptimeMillis();

    public by0(float f, int[] iArr) {
        this.d = f;
        this.e = iArr;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        if (this.g == null) {
            return;
        }
        RectF rectF = this.c;
        float centerX = rectF.centerX();
        float centerY = rectF.centerY();
        Matrix matrix = this.b;
        matrix.setRotate((((SystemClock.uptimeMillis() - this.f) % 6000) * 360.0f) / 6000.0f, centerX, centerY);
        this.g.setLocalMatrix(matrix);
        float f = this.d;
        canvas.drawRoundRect(rectF, f, f, this.a);
        if (b91.a()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        RectF rectF = this.c;
        rectF.set(rect);
        SweepGradient sweepGradient = new SweepGradient(rectF.centerX(), rectF.centerY(), this.e, (float[]) null);
        this.g = sweepGradient;
        this.a.setShader(sweepGradient);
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
