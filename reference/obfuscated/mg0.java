package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class mg0 extends ig0 {
    public final l61 t;
    public final /* synthetic */ pg0 u;

    public mg0(pg0 pg0Var, l61 l61Var) {
        this.u = pg0Var;
        this.t = l61Var;
    }

    @Override // defpackage.ig0
    public final boolean j() {
        return false;
    }

    @Override // defpackage.ig0
    public final void k(Throwable th) {
        pg0 pg0Var = this.u;
        pg0Var.getClass();
        Object obj = pg0.p.get(pg0Var);
        if (!(obj instanceof bk)) {
            obj = sc.Z(obj);
        }
        this.t.h(pg0Var, obj);
    }
}
