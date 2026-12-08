package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ns0 extends am {
    public final int b;

    static {
        cm0.i("NetworkNotRoamingCtrlr");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ns0(sm smVar) {
        super(smVar);
        smVar.getClass();
        this.b = 7;
    }

    @Override // defpackage.am
    public final int a() {
        return this.b;
    }

    @Override // defpackage.am
    public final boolean b(ur1 ur1Var) {
        return ur1Var.j.a == 4;
    }

    @Override // defpackage.am
    public final boolean c(Object obj) {
        os0 os0Var = (os0) obj;
        os0Var.getClass();
        return (os0Var.a && os0Var.d) ? false : true;
    }
}
