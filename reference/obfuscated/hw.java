package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class hw extends ig0 {
    public final /* synthetic */ int t;
    public final Object u;

    public /* synthetic */ hw(Object obj, int i) {
        this.t = i;
        this.u = obj;
    }

    @Override // defpackage.ig0
    public final boolean j() {
        switch (this.t) {
        }
        return false;
    }

    @Override // defpackage.ig0
    public final void k(Throwable th) {
        int i = this.t;
        Object obj = this.u;
        switch (i) {
            case 0:
                ((gw) obj).e();
                break;
            case 1:
                ((o80) obj).invoke(th);
                break;
            default:
                Object obj2 = pg0.p.get(i());
                jg0 jg0Var = (jg0) obj;
                if (!(obj2 instanceof bk)) {
                    jg0Var.resumeWith(sc.Z(obj2));
                    break;
                } else {
                    jg0Var.resumeWith(kr1.n(((bk) obj2).a));
                    break;
                }
        }
    }
}
