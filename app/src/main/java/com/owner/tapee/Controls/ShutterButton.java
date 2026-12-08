package com.owner.tapee.Controls;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import com.unity3d.services.UnityAdsConstants;
import defpackage.us1;
import defpackage.wb;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class ShutterButton extends View {
    public static final int[] D = {-37278, -1562338, -5435383};
    public static final int[] E = {-1, -1644820, -3552815};
    public float A;
    public float B;
    public LayerDrawable C;
    public final Paint p;
    public final Paint q;
    public final Paint r;
    public final RectF s;
    public final Path t;
    public int u;
    public float v;
    public ValueAnimator w;
    public RadialGradient x;
    public RadialGradient y;
    public float z;

    public ShutterButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Paint paint = new Paint(1);
        this.p = paint;
        this.q = new Paint(1);
        Paint paint2 = new Paint(1);
        this.r = paint2;
        this.s = new RectF();
        this.t = new Path();
        this.u = 0;
        setClickable(true);
        setFocusable(true);
        Paint.Style style = Paint.Style.STROKE;
        paint.setStyle(style);
        paint2.setStyle(style);
    }

    public final RadialGradient a(float f, int[] iArr) {
        RadialGradient radialGradient = new RadialGradient(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, iArr, new float[]{UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.55f, 1.0f}, Shader.TileMode.CLAMP);
        Matrix matrix = new Matrix();
        matrix.setScale(1.1f * f, 0.95f * f);
        matrix.postTranslate(this.z, (f * 0.2f) + (this.A - (f / 2.0f)));
        radialGradient.setLocalMatrix(matrix);
        return radialGradient;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.x == null) {
            return;
        }
        float f = getResources().getDisplayMetrics().density;
        this.C.draw(canvas);
        float f2 = this.z;
        float f3 = this.A;
        float f4 = this.B;
        float f5 = (3.5f * f4) / 62.0f;
        float f6 = (f4 - f5) / 2.0f;
        Paint paint = this.p;
        paint.setStrokeWidth((1.5f * f * 2.0f) + f5);
        paint.setColor(-16316664);
        canvas.drawCircle(f2, f3, f6, paint);
        paint.setStrokeWidth(f5);
        paint.setColor(-1907992);
        canvas.drawCircle(f2, f3, f6, paint);
        Paint paint2 = this.r;
        paint2.setStrokeWidth(f);
        paint2.setColor(1073741824);
        canvas.drawCircle(f2, f3, (f4 / 2.0f) - f5, paint2);
        paint2.setColor(620756991);
        int i = this.u;
        Paint paint3 = this.q;
        if (i == 2) {
            float f7 = (f4 * 24.0f) / 62.0f;
            paint3.setShader(this.y);
            canvas.drawCircle(f2, f3, f7, paint3);
            canvas.drawCircle(f2, f3, f7 - (f / 2.0f), paint2);
            return;
        }
        paint3.setShader(this.x);
        if (this.u == 3) {
            float f8 = (f4 * 24.0f) / 62.0f;
            float f9 = 0.9f * f8;
            Path path = this.t;
            path.reset();
            float f10 = f2 - (0.4f * f9);
            float f11 = f8 / 2.0f;
            path.moveTo(f10, f3 - f11);
            path.lineTo((f9 * 0.6f) + f2, f3);
            path.lineTo(f10, f3 + f11);
            path.close();
            canvas.drawPath(path, paint3);
            return;
        }
        float f12 = (48.0f * f4) / 62.0f;
        float f13 = this.v;
        float f14 = (((((24.0f * f4) / 62.0f) - f12) * f13) + f12) / 2.0f;
        float f15 = ((((f4 * 7.0f) / 62.0f) - f14) * f13) + f14;
        RectF rectF = this.s;
        rectF.set(f2 - f14, f3 - f14, f2 + f14, f3 + f14);
        canvas.drawRoundRect(rectF, f15, f15, paint3);
        float f16 = f / 2.0f;
        rectF.inset(f16, f16);
        float f17 = f15 - f16;
        canvas.drawRoundRect(rectF, f17, f17, paint2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        float f = getResources().getDisplayMetrics().density;
        float min = Math.min(i, i2);
        this.z = i / 2.0f;
        float f2 = min / 2.0f;
        LayerDrawable P = us1.P(getContext(), f2);
        this.C = P;
        float f3 = i2 / 2.0f;
        P.setBounds(Math.round(this.z - f2), Math.round(f3 - f2), Math.round(this.z + f2), Math.round(f2 + f3));
        float f4 = f * 3.0f;
        float f5 = (min - (2.0f * f4)) - f4;
        this.B = f5;
        this.A = f3;
        this.x = a((f5 * 48.0f) / 62.0f, D);
        this.y = a((this.B * 48.0f) / 62.0f, E);
    }

    public void setState(int i) {
        int i2 = this.u;
        if (i == i2) {
            return;
        }
        this.u = i;
        float f = i == 1 ? 1.0f : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        boolean z = (i2 == 0 || i2 == 1) && (i == 0 || i == 1) && isAttachedToWindow();
        ValueAnimator valueAnimator = this.w;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (!z) {
            this.v = f;
            invalidate();
            return;
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(this.v, f);
        this.w = ofFloat;
        ofFloat.setDuration(180L);
        this.w.setInterpolator(new DecelerateInterpolator());
        this.w.addUpdateListener(new wb(this, 5));
        this.w.start();
    }
}
