package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class gk implements rj0 {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ gk(int i, Object obj, Object obj2) {
        this.p = i;
        this.q = obj;
        this.r = obj2;
    }

    @Override // defpackage.rj0
    public final void onStateChanged(uj0 uj0Var, lj0 lj0Var) {
        int i = this.p;
        Object obj = this.r;
        Object obj2 = this.q;
        switch (i) {
            case 0:
                ju0 ju0Var = (ju0) obj2;
                qk qkVar = (qk) obj;
                if (lj0Var == lj0.ON_CREATE) {
                    ju0Var.e = h1.b(qkVar);
                    ju0Var.d(ju0Var.g);
                    break;
                }
                break;
            default:
                qp0 qp0Var = (qp0) obj2;
                eq0 eq0Var = (eq0) obj;
                qp0Var.getClass();
                if (lj0Var == lj0.ON_DESTROY) {
                    qp0Var.b(eq0Var);
                    break;
                }
                break;
        }
    }
}
