package defpackage;

import java.util.concurrent.Callable;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ap extends hd1 implements s80 {
    public final /* synthetic */ int p = 1;
    public /* synthetic */ Object q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ap(Callable callable, rn rnVar) {
        super(2, rnVar);
        this.q = callable;
    }

    @Override // defpackage.nb
    public final rn create(Object obj, rn rnVar) {
        switch (this.p) {
            case 0:
                return new ap((Callable) this.q, rnVar);
            default:
                ap apVar = new ap(2, rnVar);
                apVar.q = obj;
                return apVar;
        }
    }

    @Override // defpackage.s80
    public final Object invoke(Object obj, Object obj2) {
        int i = this.p;
        ak1 ak1Var = ak1.a;
        switch (i) {
            case 0:
                return ((ap) create((uo) obj, (rn) obj2)).invokeSuspend(ak1Var);
            default:
                return ((ap) create((za1) obj, (rn) obj2)).invokeSuspend(ak1Var);
        }
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        switch (this.p) {
            case 0:
                kr1.K(obj);
                return ((Callable) this.q).call();
            default:
                kr1.K(obj);
                return Boolean.valueOf(!(((za1) this.q) instanceof f30));
        }
    }

    public /* synthetic */ ap(int i, rn rnVar) {
        super(i, rnVar);
    }
}
