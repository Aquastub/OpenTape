package defpackage;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class gi1 extends Drawable {
    public final Paint a;
    public final Path b;
    public final RectF c;
    public final float d;
    public final float e;
    public final float f;
    public int g;
    public float h;

    public gi1(float f, float f2, float f3, float f4) {
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Path();
        this.c = new RectF();
        this.g = 1;
        this.d = f;
        this.e = f2;
        this.f = f3;
        paint.setColor(-1);
        paint.setShadowLayer(f4, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.3f * f4, 1426063360);
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Rect bounds = getBounds();
        RectF rectF = this.c;
        rectF.set(bounds);
        Path path = this.b;
        path.reset();
        float f = this.d;
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
        int A = fo.A(this.g);
        float f2 = this.f;
        float f3 = this.e;
        if (A == 1) {
            float a = ii1.a(this.h, rectF.top + f2, rectF.bottom - f2);
            path.moveTo(rectF.right - 1.0f, a - f3);
            path.lineTo(rectF.right + f3, a);
            path.lineTo(rectF.right - 1.0f, a + f3);
        } else if (A == 2) {
            float a2 = ii1.a(this.h, rectF.top + f2, rectF.bottom - f2);
            path.moveTo(rectF.left + 1.0f, a2 - f3);
            path.lineTo(rectF.left - f3, a2);
            path.lineTo(rectF.left + 1.0f, a2 + f3);
        } else if (A != 3) {
            float a3 = ii1.a(this.h, rectF.left + f2, rectF.right - f2);
            path.moveTo(a3 - f3, rectF.bottom - 1.0f);
            path.lineTo(a3, rectF.bottom + f3);
            path.lineTo(a3 + f3, rectF.bottom - 1.0f);
        }
        path.close();
        canvas.drawPath(path, this.a);
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
        invalidateSelf();
    }
}
