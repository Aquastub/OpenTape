package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class kg0 extends ig0 {
    public final pg0 t;
    public final lg0 u;
    public final kh v;
    public final Object w;

    public kg0(pg0 pg0Var, lg0 lg0Var, kh khVar, Object obj) {
        this.t = pg0Var;
        this.u = lg0Var;
        this.v = khVar;
        this.w = obj;
    }

    @Override // defpackage.ig0
    public final boolean j() {
        return false;
    }

    @Override // defpackage.ig0
    public final void k(Throwable th) {
        kh khVar = this.v;
        kh R = pg0.R(khVar);
        pg0 pg0Var = this.t;
        lg0 lg0Var = this.u;
        Object obj = this.w;
        if (R == null || !pg0Var.a0(lg0Var, R, obj)) {
            lg0Var.p.b(new sk0(2), 2);
            kh R2 = pg0.R(khVar);
            if (R2 == null || !pg0Var.a0(lg0Var, R2, obj)) {
                pg0Var.n(pg0Var.B(lg0Var, obj));
            }
        }
    }
}
