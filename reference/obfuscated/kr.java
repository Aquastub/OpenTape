package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class kr extends hd1 implements o80 {
    public Throwable p;
    public int q;
    public final /* synthetic */ rr r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kr(rr rrVar, rn rnVar) {
        super(1, rnVar);
        this.r = rrVar;
    }

    @Override // defpackage.nb
    public final rn create(rn rnVar) {
        return new kr(this.r, rnVar);
    }

    @Override // defpackage.o80
    public final Object invoke(Object obj) {
        return ((kr) create((rn) obj)).invokeSuspend(ak1.a);
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        Throwable th;
        za1 za1Var;
        int i = this.q;
        rr rrVar = this.r;
        vo voVar = vo.p;
        try {
        } catch (Throwable th2) {
            af0 g = rrVar.g();
            this.p = th2;
            this.q = 2;
            Object e = g.e(this);
            if (e != voVar) {
                obj = e;
                th = th2;
            }
        }
        if (i == 0) {
            kr1.K(obj);
            this.q = 1;
            obj = rr.f(rrVar, true, this);
            if (obj == voVar) {
                return voVar;
            }
        } else {
            if (i != 1) {
                if (i != 2) {
                    t0.o("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                th = this.p;
                kr1.K(obj);
                za1Var = new zz0(th, ((Number) obj).intValue());
                return new xv0(za1Var, Boolean.TRUE);
            }
            kr1.K(obj);
        }
        za1Var = (za1) obj;
        return new xv0(za1Var, Boolean.TRUE);
    }
}
