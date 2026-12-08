package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class eu0 extends aj0 implements d80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ ju0 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eu0(ju0 ju0Var, int i) {
        super(0);
        this.p = i;
        this.q = ju0Var;
    }

    @Override // defpackage.d80
    public final Object invoke() {
        int i = this.p;
        ak1 ak1Var = ak1.a;
        ju0 ju0Var = this.q;
        switch (i) {
            case 0:
                ju0Var.c();
                break;
            case 1:
                ju0Var.b();
                break;
            default:
                ju0Var.c();
                break;
        }
        return ak1Var;
    }
}
