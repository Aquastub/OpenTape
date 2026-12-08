package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class oj0 implements rj0, uo {
    public final nj0 p;
    public final jo q;

    public oj0(nj0 nj0Var, jo joVar) {
        dg0 dg0Var;
        joVar.getClass();
        this.p = nj0Var;
        this.q = joVar;
        if (((xj0) nj0Var).i != mj0.p || (dg0Var = (dg0) joVar.get(wa.v)) == null) {
            return;
        }
        dg0Var.g(null);
    }

    @Override // defpackage.uo
    public final jo getCoroutineContext() {
        return this.q;
    }

    @Override // defpackage.rj0
    public final void onStateChanged(uj0 uj0Var, lj0 lj0Var) {
        nj0 nj0Var = this.p;
        if (((xj0) nj0Var).i.compareTo(mj0.p) <= 0) {
            nj0Var.b(this);
            dg0 dg0Var = (dg0) this.q.get(wa.v);
            if (dg0Var != null) {
                dg0Var.g(null);
            }
        }
    }
}
