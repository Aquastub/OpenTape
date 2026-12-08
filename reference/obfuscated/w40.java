package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class w40 extends hd1 implements t80 {
    public final /* synthetic */ int p;
    public int q;
    public /* synthetic */ v30 r;
    public /* synthetic */ Object s;
    public final /* synthetic */ a90 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w40(a90 a90Var, rn rnVar, int i) {
        super(3, rnVar);
        this.p = i;
        this.t = a90Var;
    }

    @Override // defpackage.t80
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.p;
        ak1 ak1Var = ak1.a;
        a90 a90Var = this.t;
        v30 v30Var = (v30) obj;
        switch (i) {
            case 0:
                w40 w40Var = new w40((s80) a90Var, (rn) obj3, 0);
                w40Var.r = v30Var;
                w40Var.s = obj2;
                return w40Var.invokeSuspend(ak1Var);
            default:
                w40 w40Var2 = new w40((t80) a90Var, (rn) obj3, 1);
                w40Var2.r = v30Var;
                w40Var2.s = (Object[]) obj2;
                return w40Var2.invokeSuspend(ak1Var);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x003f, code lost:
    
        if (r9 == r4) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0076, code lost:
    
        if (r9 == r4) goto L30;
     */
    @Override // defpackage.nb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            int r0 = r8.p
            ak1 r1 = defpackage.ak1.a
            a90 r2 = r8.t
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            vo r4 = defpackage.vo.p
            r5 = 1
            r6 = 2
            r7 = 0
            switch(r0) {
                case 0: goto L4e;
                default: goto L10;
            }
        L10:
            int r0 = r8.q
            if (r0 == 0) goto L27
            if (r0 == r5) goto L21
            if (r0 != r6) goto L1c
            defpackage.kr1.K(r9)
            goto L4d
        L1c:
            defpackage.t0.o(r3)
            r1 = r7
            goto L4d
        L21:
            v30 r0 = r8.r
            defpackage.kr1.K(r9)
            goto L42
        L27:
            defpackage.kr1.K(r9)
            v30 r0 = r8.r
            java.lang.Object r9 = r8.s
            java.lang.Object[] r9 = (java.lang.Object[]) r9
            t80 r2 = (defpackage.t80) r2
            r3 = 0
            r3 = r9[r3]
            r9 = r9[r5]
            r8.r = r0
            r8.q = r5
            java.lang.Object r9 = r2.invoke(r3, r9, r8)
            if (r9 != r4) goto L42
            goto L4c
        L42:
            r8.r = r7
            r8.q = r6
            java.lang.Object r8 = r0.emit(r9, r8)
            if (r8 != r4) goto L4d
        L4c:
            r1 = r4
        L4d:
            return r1
        L4e:
            int r0 = r8.q
            if (r0 == 0) goto L65
            if (r0 == r5) goto L5f
            if (r0 != r6) goto L5a
            defpackage.kr1.K(r9)
            goto L84
        L5a:
            defpackage.t0.o(r3)
            r1 = r7
            goto L84
        L5f:
            v30 r0 = r8.r
            defpackage.kr1.K(r9)
            goto L79
        L65:
            defpackage.kr1.K(r9)
            v30 r0 = r8.r
            java.lang.Object r9 = r8.s
            s80 r2 = (defpackage.s80) r2
            r8.r = r0
            r8.q = r5
            java.lang.Object r9 = r2.invoke(r9, r8)
            if (r9 != r4) goto L79
            goto L83
        L79:
            r8.r = r7
            r8.q = r6
            java.lang.Object r8 = r0.emit(r9, r8)
            if (r8 != r4) goto L84
        L83:
            r1 = r4
        L84:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w40.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
