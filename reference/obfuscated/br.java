package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class br extends hd1 implements t80 {
    public final /* synthetic */ int p = 1;
    public int q;
    public /* synthetic */ Object r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public br(rr rrVar, rn rnVar) {
        super(3, rnVar);
        this.r = rrVar;
    }

    @Override // defpackage.t80
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.p;
        ak1 ak1Var = ak1.a;
        switch (i) {
            case 0:
                return new br((rr) this.r, (rn) obj3).invokeSuspend(ak1Var);
            default:
                ((Boolean) obj2).getClass();
                br brVar = new br(3, (rn) obj3);
                brVar.r = (g10) obj;
                return brVar.invokeSuspend(ak1Var);
        }
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        int i = this.p;
        vo voVar = vo.p;
        switch (i) {
            case 0:
                int i2 = this.q;
                if (i2 == 0) {
                    kr1.K(obj);
                    rr rrVar = (rr) this.r;
                    this.q = 1;
                    if (rr.b(rrVar, this) == voVar) {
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
                if (i3 != 0) {
                    if (i3 == 1) {
                        kr1.K(obj);
                        return obj;
                    }
                    t0.o("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                kr1.K(obj);
                g10 g10Var = (g10) this.r;
                this.q = 1;
                g10Var.getClass();
                Object a = g10.a(g10Var, this);
                return a == voVar ? voVar : a;
        }
    }

    public /* synthetic */ br(int i, rn rnVar) {
        super(i, rnVar);
    }
}
