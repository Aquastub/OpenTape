package com.owner.tapee.Onboarding;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.os.Build;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.owner.tapee.R;
import com.unity3d.services.UnityAdsConstants;
import defpackage.e31;
import defpackage.o4;
import defpackage.wb;
import defpackage.xb;
import defpackage.yb;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class BeforeAfterView extends View {
    public static final /* synthetic */ int H = 0;
    public final RectF A;
    public final float B;
    public float C;
    public float D;
    public ValueAnimator E;
    public boolean F;
    public final o4 G;
    public Bitmap p;
    public Bitmap q;
    public final Matrix r;
    public final Matrix s;
    public final Paint t;
    public final Paint u;
    public final Paint v;
    public final Paint w;
    public final Paint x;
    public final Paint y;
    public final Path z;

    public BeforeAfterView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.r = new Matrix();
        this.s = new Matrix();
        this.t = new Paint(2);
        Paint paint = new Paint(1);
        this.u = paint;
        Paint paint2 = new Paint(1);
        this.v = paint2;
        Paint paint3 = new Paint(1);
        this.w = paint3;
        Paint paint4 = new Paint(1);
        this.x = paint4;
        Paint paint5 = new Paint(1);
        this.y = paint5;
        this.z = new Path();
        this.A = new RectF();
        this.C = 20.0f;
        this.D = 0.5f;
        this.G = new o4(this, 3);
        float f = getResources().getDisplayMetrics().density;
        this.B = f;
        paint.setColor(-1);
        float f2 = 2.0f * f;
        paint.setStrokeWidth(f2);
        paint2.setColor(-1);
        paint2.setShadowLayer(6.0f * f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f2, 1711276032);
        paint3.setColor(-16777216);
        paint3.setStyle(Paint.Style.STROKE);
        paint3.setStrokeWidth(2.2f * f);
        paint3.setStrokeCap(Paint.Cap.ROUND);
        paint3.setStrokeJoin(Paint.Join.ROUND);
        paint4.setColor(-1728053248);
        paint5.setColor(-1);
        paint5.setTextSize(f * 11.0f);
        paint5.setLetterSpacing(0.12f);
        paint5.setTypeface(e31.a(getContext(), R.font.figtree_w700));
        if (Build.VERSION.SDK_INT < 28) {
            setLayerType(1, null);
        }
        setOutlineProvider(new xb(this));
        setClipToOutline(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setPos(float f) {
        this.D = Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Math.min(1.0f, f));
        invalidate();
    }

    public final void c(Bitmap bitmap, Matrix matrix) {
        int width = getWidth();
        int height = getHeight();
        if (bitmap == null || width == 0 || height == 0) {
            return;
        }
        float f = width;
        float f2 = height;
        float max = Math.max(f / bitmap.getWidth(), f2 / bitmap.getHeight());
        matrix.setScale(max, max);
        matrix.postTranslate((f - (bitmap.getWidth() * max)) / 2.0f, (f2 - (bitmap.getHeight() * max)) / 2.0f);
    }

    public final void d(Canvas canvas, String str, float f, float f2, boolean z, float f3) {
        if (f3 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return;
        }
        float f4 = this.B;
        float f5 = 9.0f * f4;
        Paint paint = this.y;
        float measureText = paint.measureText(str);
        float f6 = f4 * 24.0f;
        if (z) {
            f = (f - measureText) - (f5 * 2.0f);
        }
        RectF rectF = this.A;
        rectF.set(f, f2, (f5 * 2.0f) + measureText + f, f2 + f6);
        int round = Math.round(255.0f * f3);
        int round2 = Math.round(f3 * 153.0f);
        Paint paint2 = this.x;
        paint2.setAlpha(round2);
        paint.setAlpha(round);
        float f7 = f6 / 2.0f;
        canvas.drawRoundRect(rectF, f7, f7, paint2);
        float f8 = f + f5;
        canvas.drawText(str, f8, rectF.centerY() - ((paint.ascent() + paint.descent()) / 2.0f), paint);
    }

    public final void e() {
        if (this.F) {
            ValueAnimator valueAnimator = this.E;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            float f = this.D;
            float f2 = f < 0.5f ? 0.82f : 0.18f;
            float f3 = f2 != 0.82f ? 0.82f : 0.18f;
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, f2);
            ofFloat.setDuration((long) ((Math.abs(f2 - this.D) * 2600.0f) / 0.64f));
            ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            ofFloat.addUpdateListener(new wb(this, 0));
            ofFloat.addListener(new yb(this, f2, f3));
            this.E = ofFloat;
            ofFloat.start();
        }
    }

    public final void f() {
        this.F = false;
        removeCallbacks(this.G);
        ValueAnimator valueAnimator = this.E;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.E = null;
        }
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        f();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        if (this.p == null || this.q == null) {
            return;
        }
        int width = getWidth();
        int height = getHeight();
        float f = width;
        float f2 = f * this.D;
        Bitmap bitmap = this.q;
        Matrix matrix = this.s;
        Paint paint = this.t;
        canvas.drawBitmap(bitmap, matrix, paint);
        int save = canvas.save();
        float f3 = height;
        canvas.clipRect(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f2, f3);
        canvas.drawBitmap(this.p, this.r, paint);
        canvas.restoreToCount(save);
        float f4 = this.B;
        float f5 = f4 * 12.0f;
        float f6 = f * 0.2f;
        d(canvas, "PHONE", f5, f5, false, Math.min(1.0f, (f2 - f5) / f6));
        d(canvas, "TAPEE", f - f5, f5, true, Math.min(1.0f, ((f - f2) - f5) / f6));
        canvas.drawLine(f2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f2, f3, this.u);
        float f7 = f3 / 2.0f;
        canvas.drawCircle(f2, f7, f4 * 18.0f, this.v);
        int save2 = canvas.save();
        canvas.translate(f2, f7);
        canvas.drawPath(this.z, this.w);
        canvas.restoreToCount(save2);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        c(this.p, this.r);
        c(this.q, this.s);
        float f = this.B * 5.0f;
        Path path = this.z;
        path.reset();
        float f2 = (3.0f * f) / 2.0f;
        float f3 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT - f2;
        float f4 = f3 + f;
        float f5 = -f;
        path.moveTo(f4, f5);
        path.lineTo(f3, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        path.lineTo(f4, f);
        float f6 = f2 + UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        float f7 = f6 - f;
        path.moveTo(f7, f5);
        path.lineTo(f6, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        path.lineTo(f7, f);
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        o4 o4Var = this.G;
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                super.performClick();
            } else {
                if (actionMasked == 2) {
                    setPos(motionEvent.getX() / Math.max(1, getWidth()));
                    return true;
                }
                if (actionMasked != 3) {
                    return super.onTouchEvent(motionEvent);
                }
            }
            postDelayed(o4Var, 1800L);
            return true;
        }
        removeCallbacks(o4Var);
        ValueAnimator valueAnimator = this.E;
        if (valueAnimator != null) {
            valueAnimator.cancel();
            this.E = null;
        }
        if (getParent() != null) {
            getParent().requestDisallowInterceptTouchEvent(true);
        }
        setPos(motionEvent.getX() / Math.max(1, getWidth()));
        return true;
    }

    public void setCornerRadiusDp(float f) {
        this.C = f;
        invalidateOutline();
    }
}
