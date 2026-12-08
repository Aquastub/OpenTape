package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class tg extends hd1 implements s80 {
    public final /* synthetic */ int p = 0;
    public int q;
    public /* synthetic */ Object r;
    public final /* synthetic */ wg s;
    public final /* synthetic */ v30 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tg(wg wgVar, v30 v30Var, Object obj, rn rnVar) {
        super(2, rnVar);
        this.s = wgVar;
        this.t = v30Var;
        this.r = obj;
    }

    @Override // defpackage.nb
    public final rn create(Object obj, rn rnVar) {
        int i = this.p;
        v30 v30Var = this.t;
        wg wgVar = this.s;
        switch (i) {
            case 0:
                return new tg(wgVar, v30Var, this.r, rnVar);
            default:
                tg tgVar = new tg(wgVar, v30Var, rnVar);
                tgVar.r = obj;
                return tgVar;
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
        return ((tg) create(uoVar, rnVar)).invokeSuspend(ak1Var);
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        int i = this.p;
        ak1 ak1Var = ak1.a;
        v30 v30Var = this.t;
        wg wgVar = this.s;
        vo voVar = vo.p;
        switch (i) {
            case 0:
                int i2 = this.q;
                if (i2 == 0) {
                    kr1.K(obj);
                    w40 w40Var = wgVar.t;
                    Object obj2 = this.r;
                    this.q = 1;
                    if (w40Var.invoke(v30Var, obj2, this) == voVar) {
                        break;
                    }
                } else if (i2 != 1) {
                    t0.o("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    kr1.K(obj);
                    break;
                }
                break;
            default:
                int i3 = this.q;
                if (i3 == 0) {
                    kr1.K(obj);
                    uo uoVar = (uo) this.r;
                    w11 w11Var = new w11();
                    t30 t30Var = wgVar.s;
                    vg vgVar = new vg(w11Var, uoVar, wgVar, v30Var);
                    this.q = 1;
                    if (t30Var.collect(vgVar, this) == voVar) {
                        break;
                    }
                } else if (i3 != 1) {
                    t0.o("call to 'resume' before 'invoke' with coroutine");
                    break;
                } else {
                    kr1.K(obj);
                    break;
                }
                break;
        }
        return voVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tg(wg wgVar, v30 v30Var, rn rnVar) {
        super(2, rnVar);
        this.s = wgVar;
        this.t = v30Var;
    }
}
