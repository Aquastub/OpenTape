package defpackage;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class el0 implements View.OnTouchListener {
    public static final int G = ViewConfiguration.getTapTimeout();
    public boolean A;
    public boolean B;
    public boolean C;
    public boolean D;
    public boolean E;
    public final ww F;
    public final za p;
    public final AccelerateInterpolator q;
    public final ww r;
    public ab s;
    public final float[] t;
    public final float[] u;
    public final int v;
    public final int w;
    public final float[] x;
    public final float[] y;
    public final float[] z;

    public el0(ww wwVar) {
        za zaVar = new za();
        zaVar.e = Long.MIN_VALUE;
        zaVar.g = -1L;
        zaVar.f = 0L;
        this.p = zaVar;
        this.q = new AccelerateInterpolator();
        float[] fArr = {UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT};
        this.t = fArr;
        float[] fArr2 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.u = fArr2;
        float[] fArr3 = {UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT};
        this.x = fArr3;
        float[] fArr4 = {UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT};
        this.y = fArr4;
        float[] fArr5 = {Float.MAX_VALUE, Float.MAX_VALUE};
        this.z = fArr5;
        this.r = wwVar;
        float f = Resources.getSystem().getDisplayMetrics().density;
        float f2 = ((int) ((1575.0f * f) + 0.5f)) / 1000.0f;
        fArr5[0] = f2;
        fArr5[1] = f2;
        float f3 = ((int) ((f * 315.0f) + 0.5f)) / 1000.0f;
        fArr4[0] = f3;
        fArr4[1] = f3;
        this.v = 1;
        fArr2[0] = Float.MAX_VALUE;
        fArr2[1] = Float.MAX_VALUE;
        fArr[0] = 0.2f;
        fArr[1] = 0.2f;
        fArr3[0] = 0.001f;
        fArr3[1] = 0.001f;
        this.w = G;
        zaVar.a = UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE;
        zaVar.b = UnityAdsConstants.RequestPolicy.RETRY_WAIT_BASE;
        this.F = wwVar;
    }

    public static float b(float f, float f2, float f3) {
        return f > f3 ? f3 : f < f2 ? f2 : f;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x003b A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:9:0x003c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float a(float r4, float r5, float r6, int r7) {
        /*
            r3 = this;
            float[] r0 = r3.t
            r0 = r0[r7]
            float[] r1 = r3.u
            r1 = r1[r7]
            float r0 = r0 * r5
            r2 = 0
            float r0 = b(r0, r2, r1)
            float r1 = r3.c(r4, r0)
            float r5 = r5 - r4
            float r4 = r3.c(r5, r0)
            float r4 = r4 - r1
            int r5 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            android.view.animation.AccelerateInterpolator r0 = r3.q
            if (r5 >= 0) goto L25
            float r4 = -r4
            float r4 = r0.getInterpolation(r4)
            float r4 = -r4
            goto L2d
        L25:
            int r5 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r5 <= 0) goto L36
            float r4 = r0.getInterpolation(r4)
        L2d:
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            r0 = 1065353216(0x3f800000, float:1.0)
            float r4 = b(r4, r5, r0)
            goto L37
        L36:
            r4 = r2
        L37:
            int r5 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r5 != 0) goto L3c
            return r2
        L3c:
            float[] r0 = r3.x
            r0 = r0[r7]
            float[] r1 = r3.y
            r1 = r1[r7]
            float[] r3 = r3.z
            r3 = r3[r7]
            float r0 = r0 * r6
            if (r5 <= 0) goto L51
            float r4 = r4 * r0
            float r3 = b(r4, r1, r3)
            return r3
        L51:
            float r4 = -r4
            float r4 = r4 * r0
            float r3 = b(r4, r1, r3)
            float r3 = -r3
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.el0.a(float, float, float, int):float");
    }

    public final float c(float f, float f2) {
        if (f2 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            int i = this.v;
            if (i == 0 || i == 1) {
                if (f < f2) {
                    if (f >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        return 1.0f - (f / f2);
                    }
                    if (this.D && i == 1) {
                        return 1.0f;
                    }
                }
            } else if (i == 2 && f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                return f / (-f2);
            }
        }
        return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public final void f() {
        int i = 0;
        if (this.B) {
            this.D = false;
            return;
        }
        long currentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        za zaVar = this.p;
        int i2 = (int) (currentAnimationTimeMillis - zaVar.e);
        int i3 = zaVar.b;
        if (i2 > i3) {
            i = i3;
        } else if (i2 >= 0) {
            i = i2;
        }
        zaVar.i = i;
        zaVar.h = zaVar.a(currentAnimationTimeMillis);
        zaVar.g = currentAnimationTimeMillis;
    }

    public final boolean g() {
        ww wwVar;
        int count;
        za zaVar = this.p;
        float f = zaVar.d;
        int abs = (int) (f / Math.abs(f));
        Math.abs(zaVar.c);
        if (abs != 0 && (count = (wwVar = this.F).getCount()) != 0) {
            int childCount = wwVar.getChildCount();
            int firstVisiblePosition = wwVar.getFirstVisiblePosition();
            int i = firstVisiblePosition + childCount;
            if (abs <= 0 ? !(abs >= 0 || (firstVisiblePosition <= 0 && wwVar.getChildAt(0).getTop() >= 0)) : !(i >= count && wwVar.getChildAt(childCount - 1).getBottom() <= wwVar.getHeight())) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0014, code lost:
    
        if (r0 != 3) goto L30;
     */
    @Override // android.view.View.OnTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onTouch(android.view.View r8, android.view.MotionEvent r9) {
        /*
            r7 = this;
            boolean r0 = r7.E
            r1 = 0
            if (r0 != 0) goto L7
            goto L7c
        L7:
            int r0 = r9.getActionMasked()
            r2 = 1
            if (r0 == 0) goto L1b
            if (r0 == r2) goto L17
            r3 = 2
            if (r0 == r3) goto L1f
            r8 = 3
            if (r0 == r8) goto L17
            goto L7c
        L17:
            r7.f()
            return r1
        L1b:
            r7.C = r2
            r7.A = r1
        L1f:
            float r0 = r9.getX()
            int r3 = r8.getWidth()
            float r3 = (float) r3
            ww r4 = r7.r
            int r5 = r4.getWidth()
            float r5 = (float) r5
            float r0 = r7.a(r0, r3, r5, r1)
            float r9 = r9.getY()
            int r8 = r8.getHeight()
            float r8 = (float) r8
            int r3 = r4.getHeight()
            float r3 = (float) r3
            float r8 = r7.a(r9, r8, r3, r2)
            za r9 = r7.p
            r9.c = r0
            r9.d = r8
            boolean r8 = r7.D
            if (r8 != 0) goto L7c
            boolean r8 = r7.g()
            if (r8 == 0) goto L7c
            ab r8 = r7.s
            if (r8 != 0) goto L60
            ab r8 = new ab
            r8.<init>(r7, r1)
            r7.s = r8
        L60:
            r7.D = r2
            r7.B = r2
            boolean r8 = r7.A
            if (r8 != 0) goto L75
            int r8 = r7.w
            if (r8 <= 0) goto L75
            ab r9 = r7.s
            long r5 = (long) r8
            java.util.WeakHashMap r8 = defpackage.pm1.a
            r4.postOnAnimationDelayed(r9, r5)
            goto L7a
        L75:
            ab r8 = r7.s
            r8.run()
        L7a:
            r7.A = r2
        L7c:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.el0.onTouch(android.view.View, android.view.MotionEvent):boolean");
    }
}
