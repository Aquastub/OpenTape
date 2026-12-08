package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import com.unity3d.services.UnityAdsConstants;
import java.util.Objects;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class hp1 implements View.OnApplyWindowInsetsListener {
    public final gt0 a;
    public hq1 b;

    public hp1(View view, gt0 gt0Var) {
        hq1 hq1Var;
        this.a = gt0Var;
        WeakHashMap weakHashMap = pm1.a;
        hq1 a = hm1.a(view);
        if (a != null) {
            int i = Build.VERSION.SDK_INT;
            hq1Var = (i >= 36 ? new up1(a) : i >= 35 ? new tp1(a) : i >= 34 ? new sp1(a) : i >= 31 ? new rp1(a) : i >= 30 ? new qp1(a) : i >= 29 ? new pp1(a) : new np1(a)).b();
        } else {
            hq1Var = null;
        }
        this.b = hq1Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        int[] iArr;
        boolean z;
        if (!view.isLaidOut()) {
            this.b = hq1.g(view, windowInsets);
            return ip1.i(view, windowInsets);
        }
        hq1 g = hq1.g(view, windowInsets);
        eq1 eq1Var = g.a;
        if (this.b == null) {
            WeakHashMap weakHashMap = pm1.a;
            this.b = hm1.a(view);
        }
        if (this.b == null) {
            this.b = g;
            return ip1.i(view, windowInsets);
        }
        gt0 j = ip1.j(view);
        if (j != null && Objects.equals((hq1) j.a, g)) {
            return ip1.i(view, windowInsets);
        }
        int[] iArr2 = new int[1];
        int[] iArr3 = new int[1];
        hq1 hq1Var = this.b;
        int i = 1;
        while (i <= 512) {
            le0 h = eq1Var.h(i);
            le0 h2 = hq1Var.a.h(i);
            int i2 = h.a;
            int i3 = h.d;
            int i4 = h.c;
            int i5 = h.b;
            int i6 = h2.a;
            int i7 = h2.d;
            int i8 = h2.c;
            int i9 = h2.b;
            if (i2 > i6 || i5 > i9 || i4 > i8 || i3 > i7) {
                iArr = iArr2;
                z = true;
            } else {
                iArr = iArr2;
                z = false;
            }
            if (z != (i2 < i6 || i5 < i9 || i4 < i8 || i3 < i7)) {
                if (z) {
                    iArr[0] = iArr[0] | i;
                } else {
                    iArr3[0] = iArr3[0] | i;
                }
            }
            i <<= 1;
            iArr2 = iArr;
        }
        int i10 = iArr2[0];
        int i11 = iArr3[0];
        int i12 = i10 | i11;
        if (i12 == 0) {
            this.b = g;
            return ip1.i(view, windowInsets);
        }
        hq1 hq1Var2 = this.b;
        mp1 mp1Var = new mp1(i12, (i10 & 8) != 0 ? ip1.e : (i11 & 8) != 0 ? ip1.f : (i10 & 519) != 0 ? ip1.g : (i11 & 519) != 0 ? ip1.h : null, (i12 & 8) != 0 ? 160L : 250L);
        mp1Var.a.d(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        ValueAnimator duration = ValueAnimator.ofFloat(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f).setDuration(mp1Var.a.a());
        le0 h3 = eq1Var.h(i12);
        le0 h4 = hq1Var2.a.h(i12);
        int min = Math.min(h3.a, h4.a);
        int i13 = h3.b;
        int i14 = h4.b;
        int min2 = Math.min(i13, i14);
        int i15 = h3.c;
        int i16 = h4.c;
        int min3 = Math.min(i15, i16);
        int i17 = h3.d;
        int i18 = h4.d;
        n8 n8Var = new n8(29, le0.b(min, min2, min3, Math.min(i17, i18)), le0.b(Math.max(h3.a, h4.a), Math.max(i13, i14), Math.max(i15, i16), Math.max(i17, i18)));
        ip1.f(view, mp1Var, g, false);
        duration.addUpdateListener(new gp1(mp1Var, g, hq1Var2, i12, view));
        duration.addListener(new jh1(mp1Var, view, 2));
        xu0.a(view, new ag(view, mp1Var, n8Var, duration));
        this.b = g;
        return ip1.i(view, windowInsets);
    }
}
