package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class sq extends hd1 implements o80 {
    public final /* synthetic */ int p;
    public int q;
    public final /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sq(Object obj, rn rnVar, int i) {
        super(1, rnVar);
        this.p = i;
        this.r = obj;
    }

    @Override // defpackage.nb
    public final rn create(rn rnVar) {
        int i = this.p;
        Object obj = this.r;
        switch (i) {
            case 0:
                return new sq((qq) obj, rnVar, 0);
            default:
                return new sq((nr) obj, rnVar, 1);
        }
    }

    @Override // defpackage.o80
    public final Object invoke(Object obj) {
        int i = this.p;
        ak1 ak1Var = ak1.a;
        rn rnVar = (rn) obj;
        switch (i) {
        }
        return ((sq) create(rnVar)).invokeSuspend(ak1Var);
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        int i = this.p;
        Object obj2 = this.r;
        vo voVar = vo.p;
        switch (i) {
            case 0:
                int i2 = this.q;
                if (i2 == 0) {
                    kr1.K(obj);
                    this.q = 1;
                    if (((qq) obj2).cleanUp(this) == voVar) {
                        return voVar;
                    }
                } else {
                    if (i2 != 1) {
                        t0.o("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    kr1.K(obj);
                }
                return ak1.a;
            default:
                int i3 = this.q;
                if (i3 == 0) {
                    kr1.K(obj);
                    this.q = 1;
                    Object invoke = ((nr) obj2).invoke(this);
                    return invoke == voVar ? voVar : invoke;
                }
                if (i3 == 1) {
                    kr1.K(obj);
                    return obj;
                }
                t0.o("call to 'resume' before 'invoke' with coroutine");
                return null;
        }
    }
}
