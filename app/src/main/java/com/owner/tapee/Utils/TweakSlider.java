package com.owner.tapee.Utils;

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.SeekBar;
import com.unity3d.services.UnityAdsConstants;
import defpackage.ki1;
import defpackage.x20;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class TweakSlider extends View {
    public static final /* synthetic */ int N = 0;
    public final int A;
    public final int B;
    public float C;
    public float D;
    public boolean E;
    public boolean F;
    public float G;
    public float H;
    public final int I;
    public final float J;
    public float K;
    public ValueAnimator L;
    public ki1 M;
    public final Paint p;
    public final RectF q;
    public final float r;
    public final float s;
    public final float t;
    public final float u;
    public final float v;
    public final float w;
    public final int x;
    public final int y;
    public final int z;

    public TweakSlider(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.p = new Paint(1);
        this.q = new RectF();
        this.x = -13669377;
        this.y = 872415231;
        this.z = 1493172224;
        this.A = 1308622847;
        this.B = -1;
        this.D = -1.0f;
        this.K = 1.0f;
        float f = getResources().getDisplayMetrics().density;
        this.r = 7.0f * f;
        this.s = 8.0f * f;
        this.t = 9.5f * f;
        this.u = 13.0f * f;
        float f2 = 2.0f * f;
        this.v = f2;
        this.w = f2;
        this.J = f * 40.0f;
        this.I = ViewConfiguration.get(context).getScaledTouchSlop();
        setClickable(true);
        setFocusable(true);
        setImportantForAccessibility(1);
    }

    public static float b(float f) {
        return Math.round(Math.max(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, Math.min(1.0f, f)) * 100.0f) / 100.0f;
    }

    private void setThumbScale(float f) {
        this.K = f;
        invalidate();
    }

    public final void a() {
        ValueAnimator valueAnimator = this.L;
        if (valueAnimator != null) {
            valueAnimator.removeAllUpdateListeners();
            this.L.removeAllListeners();
            this.L.cancel();
            this.L = null;
        }
    }

    public final boolean c(float f) {
        a();
        float b = b(f);
        if (b == this.C) {
            return false;
        }
        this.C = b;
        invalidate();
        ki1 ki1Var = this.M;
        if (ki1Var != null) {
            ((x20) ki1Var).a(this.C);
            ((x20) this.M).p(this.C);
        }
        sendAccessibilityEvent(4);
        return true;
    }

    public final void d(float f) {
        float paddingLeft = getPaddingLeft();
        float f2 = this.u;
        float f3 = paddingLeft + f2;
        float width = (getWidth() - getPaddingRight()) - f2;
        float b = width > f3 ? b((f - f3) / (width - f3)) : 0.0f;
        float f4 = this.C;
        if (b == f4) {
            return;
        }
        float f5 = this.D;
        if (f5 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            if ((b - f5) * (f4 - f5) < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT || b == f5) {
                performHapticFeedback(4);
            }
        }
        this.C = b;
        invalidate();
        ki1 ki1Var = this.M;
        if (ki1Var != null) {
            ((x20) ki1Var).a(this.C);
        }
    }

    @Override // android.view.View
    public CharSequence getAccessibilityClassName() {
        return SeekBar.class.getName();
    }

    public float getFraction() {
        return this.C;
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        a();
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float paddingLeft = getPaddingLeft();
        float f = this.u;
        float f2 = paddingLeft + f;
        float width = (getWidth() - getPaddingRight()) - f;
        if (width <= f2) {
            return;
        }
        float paddingTop = ((getPaddingTop() + getHeight()) - getPaddingBottom()) / 2.0f;
        float f3 = this.r / 2.0f;
        float f4 = width - f2;
        float f5 = (this.C * f4) + f2;
        int i = this.y;
        Paint paint = this.p;
        paint.setColor(i);
        float f6 = paddingTop - f3;
        float f7 = paddingTop + f3;
        RectF rectF = this.q;
        rectF.set(f2, f6, width, f7);
        canvas.drawRoundRect(rectF, f3, f3, paint);
        if (f5 > f2) {
            paint.setColor(this.x);
            rectF.set(f2, f6, f5, f7);
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        float f8 = this.v / 2.0f;
        for (int i2 = 0; i2 < 11; i2++) {
            float f9 = ((i2 / 10.0f) * f4) + f2;
            paint.setColor(f9 <= f5 ? this.z : this.A);
            float f10 = this.w;
            rectF.set(f9 - f8, paddingTop - f10, f9 + f8, f10 + paddingTop);
            canvas.drawRoundRect(rectF, f8, f8, paint);
        }
        float f11 = this.D;
        if (f11 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            float f12 = (f4 * f11) + f2;
            float f13 = (getResources().getDisplayMetrics().density * 2.5f) + f3;
            paint.setColor(1946157055);
            rectF.set(f12 - f8, paddingTop - f13, f12 + f8, f13 + paddingTop);
            canvas.drawRoundRect(rectF, f8, f8, paint);
        }
        float f14 = this.K;
        float f15 = this.s * f14;
        if (f14 > 1.001f) {
            paint.setColor(872415231);
            canvas.drawCircle(f5, paddingTop, f, paint);
        }
        paint.setColor(1493172224);
        canvas.drawCircle(f5, paddingTop, 1.5f + f15, paint);
        paint.setColor(this.B);
        canvas.drawCircle(f5, paddingTop, f15, paint);
    }

    @Override // android.view.View
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(2, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 100.0f, this.C * 100.0f));
        if (isEnabled()) {
            if (this.C > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_BACKWARD);
            }
            if (this.C < 1.0f) {
                accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_FORWARD);
            }
            accessibilityNodeInfo.addAction(AccessibilityNodeInfo.AccessibilityAction.ACTION_SET_PROGRESS);
        }
    }

    @Override // android.view.View, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (isEnabled()) {
            if (i == 22) {
                return c(this.C + 0.05f);
            }
            if (i == 21) {
                return c(this.C - 0.05f);
            }
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setMeasuredDimension(View.resolveSize(getSuggestedMinimumWidth(), i), View.resolveSize(getPaddingBottom() + getPaddingTop() + Math.round(Math.max(this.u * 2.0f, this.J)), i2));
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0089  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouchEvent(android.view.MotionEvent r7) {
        /*
            r6 = this;
            boolean r0 = r6.isEnabled()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            int r0 = r7.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L9c
            if (r0 == r2) goto L6a
            r3 = 2
            if (r0 == r3) goto L1c
            r3 = 3
            if (r0 == r3) goto L83
            boolean r6 = super.onTouchEvent(r7)
            return r6
        L1c:
            boolean r0 = r6.F
            if (r0 == 0) goto L5e
            float r0 = r7.getX()
            float r3 = r6.G
            float r0 = r0 - r3
            float r0 = java.lang.Math.abs(r0)
            float r3 = r7.getY()
            float r4 = r6.H
            float r3 = r3 - r4
            float r3 = java.lang.Math.abs(r3)
            int r4 = r6.I
            float r4 = (float) r4
            int r5 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
            if (r5 <= 0) goto L57
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 <= 0) goto L57
            r6.F = r1
            android.view.ViewParent r0 = r6.getParent()
            if (r0 == 0) goto L4c
            r0.requestDisallowInterceptTouchEvent(r2)
        L4c:
            r6.E = r2
            float r0 = r6.t
            float r1 = r6.s
            float r0 = r0 / r1
            r6.setThumbScale(r0)
            goto L5e
        L57:
            int r0 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r0 <= 0) goto L5e
            r6.F = r1
            return r1
        L5e:
            boolean r0 = r6.E
            if (r0 == 0) goto L9b
            float r7 = r7.getX()
            r6.d(r7)
            return r2
        L6a:
            boolean r0 = r6.F
            if (r0 == 0) goto L83
            r6.F = r1
            float r7 = r7.getX()
            r6.d(r7)
            ki1 r7 = r6.M
            if (r7 == 0) goto L9b
            float r6 = r6.C
            x20 r7 = (defpackage.x20) r7
            r7.p(r6)
            return r2
        L83:
            r6.F = r1
            boolean r7 = r6.E
            if (r7 == 0) goto L9b
            r6.E = r1
            r7 = 1065353216(0x3f800000, float:1.0)
            r6.setThumbScale(r7)
            ki1 r7 = r6.M
            if (r7 == 0) goto L9b
            float r6 = r6.C
            x20 r7 = (defpackage.x20) r7
            r7.p(r6)
        L9b:
            return r2
        L9c:
            r6.a()
            r6.F = r2
            float r0 = r7.getX()
            r6.G = r0
            float r7 = r7.getY()
            r6.H = r7
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.owner.tapee.Utils.TweakSlider.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // android.view.View
    public final boolean performAccessibilityAction(int i, Bundle bundle) {
        if (isEnabled()) {
            if (i == 4096) {
                return c(this.C + 0.05f);
            }
            if (i == 8192) {
                return c(this.C - 0.05f);
            }
            if (i == 16908349 && bundle != null) {
                return c(bundle.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE", this.C * 100.0f) / 100.0f);
            }
        }
        return super.performAccessibilityAction(i, bundle);
    }

    public void setDefaultFraction(float f) {
        this.D = f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? -1.0f : b(f);
        invalidate();
    }

    public void setFraction(float f) {
        a();
        this.C = b(f);
        invalidate();
    }

    public void setListener(ki1 ki1Var) {
        this.M = ki1Var;
    }
}
