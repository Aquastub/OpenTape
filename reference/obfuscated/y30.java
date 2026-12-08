package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class y30 extends hd1 implements s80 {
    public final /* synthetic */ int p;
    public int q;
    public /* synthetic */ Object r;
    public final /* synthetic */ v30 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ y30(v30 v30Var, rn rnVar, int i) {
        super(2, rnVar);
        this.p = i;
        this.s = v30Var;
    }

    @Override // defpackage.nb
    public final rn create(Object obj, rn rnVar) {
        switch (this.p) {
            case 0:
                y30 y30Var = new y30(this.s, rnVar, 0);
                y30Var.r = obj;
                return y30Var;
            default:
                y30 y30Var2 = new y30(this.s, rnVar, 1);
                y30Var2.r = obj;
                return y30Var2;
        }
    }

    @Override // defpackage.s80
    public final Object invoke(Object obj, Object obj2) {
        int i = this.p;
        ak1 ak1Var = ak1.a;
        switch (i) {
            case 0:
                return ((y30) create(new zg(((zg) obj).a), (rn) obj2)).invokeSuspend(ak1Var);
            default:
                return ((y30) create(obj, (rn) obj2)).invokeSuspend(ak1Var);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0067  */
    @Override // defpackage.nb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r7) {
        /*
            r6 = this;
            int r0 = r6.p
            v30 r1 = r6.s
            r2 = 0
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            vo r4 = defpackage.vo.p
            r5 = 1
            switch(r0) {
                case 0: goto L2d;
                default: goto Ld;
            }
        Ld:
            int r0 = r6.q
            if (r0 == 0) goto L1b
            if (r0 != r5) goto L17
            defpackage.kr1.K(r7)
            goto L2a
        L17:
            defpackage.t0.o(r3)
            goto L2c
        L1b:
            defpackage.kr1.K(r7)
            java.lang.Object r7 = r6.r
            r6.q = r5
            java.lang.Object r6 = r1.emit(r7, r6)
            if (r6 != r4) goto L2a
            r2 = r4
            goto L2c
        L2a:
            ak1 r2 = defpackage.ak1.a
        L2c:
            return r2
        L2d:
            int r0 = r6.q
            if (r0 == 0) goto L3d
            if (r0 != r5) goto L39
            java.lang.Object r6 = r6.r
            defpackage.kr1.K(r7)
            goto L57
        L39:
            defpackage.t0.o(r3)
            goto L69
        L3d:
            defpackage.kr1.K(r7)
            java.lang.Object r7 = r6.r
            zg r7 = (defpackage.zg) r7
            java.lang.Object r7 = r7.a
            boolean r0 = r7 instanceof defpackage.yg
            if (r0 != 0) goto L58
            r6.r = r7
            r6.q = r5
            java.lang.Object r6 = r1.emit(r7, r6)
            if (r6 != r4) goto L56
            r2 = r4
            goto L69
        L56:
            r6 = r7
        L57:
            r7 = r6
        L58:
            boolean r6 = r7 instanceof defpackage.xg
            if (r6 == 0) goto L67
            xg r7 = (defpackage.xg) r7
            java.lang.Throwable r6 = r7.a
            if (r6 != 0) goto L66
            java.lang.Boolean r2 = java.lang.Boolean.FALSE
            goto L69
        L66:
            throw r6
        L67:
            java.lang.Boolean r2 = java.lang.Boolean.TRUE
        L69:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.y30.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
