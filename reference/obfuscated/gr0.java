package defpackage;

import androidx.datastore.core.NativeSharedCounter;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class gr0 extends hd1 implements s80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ kr0 q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ gr0(kr0 kr0Var, rn rnVar, int i) {
        super(2, rnVar);
        this.p = i;
        this.q = kr0Var;
    }

    @Override // defpackage.nb
    public final rn create(Object obj, rn rnVar) {
        int i = this.p;
        kr0 kr0Var = this.q;
        switch (i) {
            case 0:
                return new gr0(kr0Var, rnVar, 0);
            default:
                return new gr0(kr0Var, rnVar, 1);
        }
    }

    @Override // defpackage.s80
    public final Object invoke(Object obj, Object obj2) {
        int i = this.p;
        ak1 ak1Var = ak1.a;
        uo uoVar = (uo) obj;
        rn rnVar = (rn) obj2;
        switch (i) {
        }
        return ((gr0) create(uoVar, rnVar)).invokeSuspend(ak1Var);
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        int i = this.p;
        NativeSharedCounter nativeSharedCounter = l81.b;
        kr0 kr0Var = this.q;
        kr1.K(obj);
        switch (i) {
            case 0:
                return new Integer(nativeSharedCounter.nativeGetCounterValue(((l81) kr0Var.i.getValue()).a));
            default:
                return new Integer(nativeSharedCounter.nativeIncrementAndGetCounterValue(((l81) kr0Var.i.getValue()).a));
        }
    }
}
