package defpackage;

import android.graphics.Rect;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class vp1 {
    public final hq1 a;
    public le0[] b;
    public final Rect[][] c;
    public final Rect[][] d;

    public vp1(hq1 hq1Var) {
        this.c = new Rect[10][];
        this.d = new Rect[10][];
        this.a = hq1Var;
        c(hq1Var);
    }

    public final void a() {
        le0[] le0VarArr = this.b;
        if (le0VarArr != null) {
            le0 le0Var = le0VarArr[0];
            le0 le0Var2 = le0VarArr[1];
            hq1 hq1Var = this.a;
            if (le0Var2 == null) {
                le0Var2 = hq1Var.a.h(2);
            }
            if (le0Var == null) {
                le0Var = hq1Var.a.h(1);
            }
            h(le0.a(le0Var, le0Var2));
            le0 le0Var3 = this.b[us1.D(16)];
            if (le0Var3 != null) {
                g(le0Var3);
            }
            le0 le0Var4 = this.b[us1.D(32)];
            if (le0Var4 != null) {
                e(le0Var4);
            }
            le0 le0Var5 = this.b[us1.D(64)];
            if (le0Var5 != null) {
                i(le0Var5);
            }
        }
    }

    public abstract hq1 b();

    public void c(hq1 hq1Var) {
        for (int i = 1; i <= 512; i <<= 1) {
            List<Rect> e = hq1Var.a.e(i);
            int D = us1.D(i);
            this.c[D] = (Rect[]) e.toArray(new Rect[e.size()]);
            if (i != 8) {
                List<Rect> f = hq1Var.a.f(i);
                this.d[D] = (Rect[]) f.toArray(new Rect[f.size()]);
            }
        }
    }

    public void d(int i, le0 le0Var) {
        if (this.b == null) {
            this.b = new le0[10];
        }
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            if ((i & i2) != 0) {
                this.b[us1.D(i2)] = le0Var;
            }
        }
    }

    public abstract void f(le0 le0Var);

    public abstract void h(le0 le0Var);

    public vp1() {
        this(new hq1());
    }

    public void e(le0 le0Var) {
    }

    public void g(le0 le0Var) {
    }

    public void i(le0 le0Var) {
    }
}
