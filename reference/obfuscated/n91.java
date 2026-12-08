package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class n91 extends hd1 implements s80 {
    @Override // defpackage.nb
    public final rn create(Object obj, rn rnVar) {
        return new n91(2, rnVar);
    }

    @Override // defpackage.s80
    public final Object invoke(Object obj, Object obj2) {
        n91 n91Var = (n91) create((v30) obj, (rn) obj2);
        ak1 ak1Var = ak1.a;
        n91Var.invokeSuspend(ak1Var);
        return ak1Var;
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        kr1.K(obj);
        return ak1.a;
    }
}
