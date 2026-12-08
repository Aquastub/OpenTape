package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.Objects;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class hq1 {
    public static final hq1 b;
    public final eq1 a;

    static {
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            b = cq1.w;
        } else if (i >= 30) {
            b = aq1.v;
        } else {
            b = eq1.b;
        }
    }

    public hq1(WindowInsets windowInsets) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 35) {
            this.a = new dq1(this, windowInsets);
            return;
        }
        if (i >= 34) {
            this.a = new cq1(this, windowInsets);
            return;
        }
        if (i >= 31) {
            this.a = new bq1(this, windowInsets);
            return;
        }
        if (i >= 30) {
            this.a = new aq1(this, windowInsets);
            return;
        }
        if (i >= 29) {
            this.a = new zp1(this, windowInsets);
        } else if (i >= 28) {
            this.a = new yp1(this, windowInsets);
        } else {
            this.a = new xp1(this, windowInsets);
        }
    }

    public static le0 e(le0 le0Var, int i, int i2, int i3, int i4) {
        int max = Math.max(0, le0Var.a - i);
        int max2 = Math.max(0, le0Var.b - i2);
        int max3 = Math.max(0, le0Var.c - i3);
        int max4 = Math.max(0, le0Var.d - i4);
        return (max == i && max2 == i2 && max3 == i3 && max4 == i4) ? le0Var : le0.b(max, max2, max3, max4);
    }

    public static hq1 g(View view, WindowInsets windowInsets) {
        windowInsets.getClass();
        hq1 hq1Var = new hq1(windowInsets);
        if (view != null && view.isAttachedToWindow()) {
            WeakHashMap weakHashMap = pm1.a;
            hq1 a = hm1.a(view);
            eq1 eq1Var = hq1Var.a;
            eq1Var.u(a);
            View rootView = view.getRootView();
            eq1Var.d(rootView);
            eq1Var.n(rootView);
            eq1Var.o();
            eq1Var.w(view.getWindowSystemUiVisibility());
        }
        return hq1Var;
    }

    public final int a() {
        return this.a.l().d;
    }

    public final int b() {
        return this.a.l().a;
    }

    public final int c() {
        return this.a.l().c;
    }

    public final int d() {
        return this.a.l().b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof hq1) {
            return Objects.equals(this.a, ((hq1) obj).a);
        }
        return false;
    }

    public final WindowInsets f() {
        eq1 eq1Var = this.a;
        if (eq1Var instanceof wp1) {
            return ((wp1) eq1Var).c;
        }
        return null;
    }

    public final int hashCode() {
        eq1 eq1Var = this.a;
        if (eq1Var == null) {
            return 0;
        }
        return eq1Var.hashCode();
    }

    public hq1() {
        this.a = new eq1(this);
    }
}
