package defpackage;

import android.view.WindowInsets;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class pp1 extends vp1 {
    public final WindowInsets.Builder e;

    public pp1(hq1 hq1Var) {
        super(hq1Var);
        WindowInsets f = hq1Var.f();
        this.e = f != null ? op1.h(f) : op1.g();
    }

    @Override // defpackage.vp1
    public hq1 b() {
        WindowInsets build;
        a();
        build = this.e.build();
        hq1 g = hq1.g(null, build);
        le0[] le0VarArr = this.b;
        eq1 eq1Var = g.a;
        eq1Var.t(le0VarArr);
        eq1Var.s(null);
        eq1Var.x(this.c);
        eq1Var.y(this.d);
        return g;
    }

    @Override // defpackage.vp1
    public void e(le0 le0Var) {
        this.e.setMandatorySystemGestureInsets(le0Var.d());
    }

    @Override // defpackage.vp1
    public void f(le0 le0Var) {
        this.e.setStableInsets(le0Var.d());
    }

    @Override // defpackage.vp1
    public void g(le0 le0Var) {
        this.e.setSystemGestureInsets(le0Var.d());
    }

    @Override // defpackage.vp1
    public void h(le0 le0Var) {
        this.e.setSystemWindowInsets(le0Var.d());
    }

    @Override // defpackage.vp1
    public void i(le0 le0Var) {
        this.e.setTappableElementInsets(le0Var.d());
    }

    public pp1() {
        this.e = op1.g();
    }
}
