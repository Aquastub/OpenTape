package com.owner.tapee.Premium;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.View;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class TwinkleStar extends View {
    public static final /* synthetic */ int v = 0;
    public final Paint p;
    public final Paint q;
    public final Path r;
    public final float[] s;
    public final float t;
    public ValueAnimator u;

    public TwinkleStar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(-1);
        this.p = paint;
        this.q = d();
        Path path = new Path();
        this.r = path;
        this.s = new float[4];
        setImportantForAccessibility(2);
        this.t = getResources().getDisplayMetrics().density * 9.0f;
        b(path);
        setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    public static void b(Path path) {
        path.reset();
        path.moveTo(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.0f);
        path.quadTo(0.13f, -0.13f, 1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        path.quadTo(0.13f, 0.13f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
        path.quadTo(-0.13f, 0.13f, -1.0f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        path.quadTo(-0.13f, -0.13f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.0f);
        path.close();
    }

    public static void c(Canvas canvas, float f, Paint paint, Paint paint2, Path path) {
        canvas.save();
        float f2 = 1.9f * f;
        canvas.scale(f2, f2);
        canvas.drawCircle(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, paint);
        canvas.restore();
        canvas.save();
        canvas.scale(f, f);
        canvas.drawPath(path, paint2);
        canvas.restore();
    }

    public static Paint d() {
        Paint paint = new Paint(1);
        paint.setShader(new RadialGradient(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, new int[]{-1711276033, 16777215}, (float[]) null, Shader.TileMode.CLAMP));
        return paint;
    }

    public static void e(long j, float[] fArr) {
        float f;
        if (j < 1100) {
            float f2 = j / 1100.0f;
            if (f2 < 0.5f) {
                f = 2.0f * f2 * f2;
            } else {
                float f3 = 1.0f - f2;
                f = 1.0f - ((2.0f * f3) * f3);
            }
            fArr[0] = f;
            float f4 = 1.0f - f2;
            fArr[1] = 1.0f - (f4 * f4);
            fArr[2] = Math.min(1.0f, f2 * 1.6f);
        } else if (j < 1480) {
            float f5 = (j - 1100) / 380.0f;
            fArr[0] = 1.0f;
            fArr[1] = 1.0f - (f5 * f5);
            fArr[2] = 1.0f - f5;
        } else {
            fArr[0] = 1.0f;
            fArr[1] = 0.0f;
            fArr[2] = 0.0f;
        }
        fArr[3] = Math.min(1.0f, j / 1480.0f) * 140.0f;
    }

    public final void a(long j) {
        float width = ((View) getParent()) != null ? r0.getWidth() : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        float[] fArr = this.s;
        e(j, fArr);
        setTranslationX(width * fArr[0]);
        setScaleX(fArr[1]);
        setScaleY(fArr[1]);
        setAlpha(fArr[2]);
        setRotation(fArr[3]);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.u;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.u = null;
        }
        setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float width = getWidth() / 2.0f;
        float height = getHeight() / 2.0f;
        float min = Math.min(this.t, Math.min(width, height) / 1.9f);
        canvas.save();
        canvas.translate(width, height);
        c(canvas, min, this.q, this.p, this.r);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onVisibilityAggregated(boolean z) {
        super.onVisibilityAggregated(z);
        if (z) {
            return;
        }
        ValueAnimator valueAnimator = this.u;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.u = null;
        }
        setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }
}
