package defpackage;

import android.animation.ValueAnimator;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.SystemClock;
import com.sun.jna.Function;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class b91 extends Drawable {
    public final Paint a;
    public final Paint b;
    public final Matrix c;
    public final RectF d;
    public final float e;
    public final long f;
    public LinearGradient g;
    public float h;

    public b91(int i, float f) {
        Paint paint = new Paint(1);
        this.a = paint;
        this.b = new Paint(1);
        this.c = new Matrix();
        this.d = new RectF();
        this.f = SystemClock.uptimeMillis();
        this.e = f;
        paint.setColor(i);
    }

    public static boolean a() {
        boolean areAnimatorsEnabled;
        if (Build.VERSION.SDK_INT < 26) {
            return true;
        }
        areAnimatorsEnabled = ValueAnimator.areAnimatorsEnabled();
        return areAnimatorsEnabled;
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Paint paint = this.a;
        RectF rectF = this.d;
        float f = this.e;
        canvas.drawRoundRect(rectF, f, f, paint);
        if (this.g == null) {
            return;
        }
        float width = rectF.left + (((this.h * 2.0f) + rectF.width()) * (((SystemClock.uptimeMillis() - this.f) % 1300) / 1300.0f)) + (-this.h);
        float f2 = rectF.top;
        Matrix matrix = this.c;
        matrix.setTranslate(width, f2);
        this.g.setLocalMatrix(matrix);
        canvas.drawRoundRect(rectF, f, f, this.b);
        if (a()) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -3;
    }

    @Override // android.graphics.drawable.Drawable
    public final void onBoundsChange(Rect rect) {
        RectF rectF = this.d;
        rectF.set(rect);
        this.h = Math.max(1.0f, Math.min(rectF.width(), rectF.height()) * 0.55f);
        float f = this.h;
        LinearGradient linearGradient = new LinearGradient(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, f, new int[]{0, Color.argb(51, Function.USE_VARARGS, Function.USE_VARARGS, Function.USE_VARARGS), 0}, new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.5f, 1.0f}, Shader.TileMode.CLAMP);
        this.g = linearGradient;
        this.b.setShader(linearGradient);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        this.a.setAlpha(i);
        this.b.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
        this.a.setColorFilter(colorFilter);
        this.b.setColorFilter(colorFilter);
    }
}
