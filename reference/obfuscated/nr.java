package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class nr extends hd1 implements o80 {
    public final /* synthetic */ int p = 1;
    public int q;
    public final /* synthetic */ rr r;
    public Object s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nr(w11 w11Var, rr rrVar, u11 u11Var, rn rnVar) {
        super(1, rnVar);
        this.t = w11Var;
        this.r = rrVar;
        this.u = u11Var;
    }

    @Override // defpackage.nb
    public final rn create(rn rnVar) {
        int i = this.p;
        Object obj = this.u;
        Object obj2 = this.t;
        rr rrVar = this.r;
        switch (i) {
            case 0:
                return new nr((w11) obj2, rrVar, (u11) obj, rnVar);
            default:
                return new nr(rrVar, (jo) obj2, (s80) obj, rnVar);
        }
    }

    @Override // defpackage.o80
    public final Object invoke(Object obj) {
        int i = this.p;
        ak1 ak1Var = ak1.a;
        rn rnVar = (rn) obj;
        switch (i) {
        }
        return ((nr) create(rnVar)).invokeSuspend(ak1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0061  */
    @Override // defpackage.nb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nr.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nr(rr rrVar, jo joVar, s80 s80Var, rn rnVar) {
        super(1, rnVar);
        this.r = rrVar;
        this.t = joVar;
        this.u = s80Var;
    }
}
