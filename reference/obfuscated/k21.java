package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class k21 implements rj0 {
    public final /* synthetic */ lj0 p;
    public final /* synthetic */ w11 q;
    public final /* synthetic */ uo r;
    public final /* synthetic */ lj0 s;
    public final /* synthetic */ tf t;
    public final /* synthetic */ xr0 u;
    public final /* synthetic */ s80 v;

    public k21(lj0 lj0Var, w11 w11Var, uo uoVar, lj0 lj0Var2, tf tfVar, xr0 xr0Var, s80 s80Var) {
        this.p = lj0Var;
        this.q = w11Var;
        this.r = uoVar;
        this.s = lj0Var2;
        this.t = tfVar;
        this.u = xr0Var;
        this.v = s80Var;
    }

    @Override // defpackage.rj0
    public final void onStateChanged(uj0 uj0Var, lj0 lj0Var) {
        lj0 lj0Var2 = this.p;
        w11 w11Var = this.q;
        if (lj0Var == lj0Var2) {
            w11Var.p = xc.H(this.r, null, null, new j21(this.u, this.v, null), 3);
            return;
        }
        if (lj0Var == this.s) {
            dg0 dg0Var = (dg0) w11Var.p;
            if (dg0Var != null) {
                dg0Var.g(null);
            }
            w11Var.p = null;
        }
        if (lj0Var == lj0.ON_DESTROY) {
            this.t.resumeWith(ak1.a);
        }
    }
}
