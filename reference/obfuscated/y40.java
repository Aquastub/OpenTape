package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class y40 implements v30 {
    public final /* synthetic */ int p;
    public final /* synthetic */ w11 q;

    public /* synthetic */ y40(w11 w11Var, int i) {
        this.p = i;
        this.q = w11Var;
    }

    @Override // defpackage.v30
    public final Object emit(Object obj, rn rnVar) {
        int i = this.p;
        w11 w11Var = this.q;
        switch (i) {
            case 0:
                w11Var.p = obj;
                throw new d(this);
            case 1:
                w11Var.p = obj;
                throw new d(this);
            default:
                if (w11Var.p == zu0.g) {
                    w11Var.p = obj;
                    return ak1.a;
                }
                t0.k("Flow has more than one element");
                return null;
        }
    }
}
