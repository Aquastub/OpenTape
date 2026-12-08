package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sf implements t80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;

    public /* synthetic */ sf(xr0 xr0Var, wr0 wr0Var) {
        this.p = 1;
        this.q = xr0Var;
    }

    @Override // defpackage.t80
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.p;
        ak1 ak1Var = ak1.a;
        Object obj4 = this.q;
        switch (i) {
            case 0:
                ((c) obj4).invoke((Throwable) obj);
                break;
            case 1:
                xr0 xr0Var = (xr0) obj4;
                xr0.g.set(xr0Var, null);
                xr0Var.f(null);
                break;
            default:
                ((p61) obj4).b();
                break;
        }
        return ak1Var;
    }

    public /* synthetic */ sf(Object obj, int i) {
        this.p = i;
        this.q = obj;
    }
}
