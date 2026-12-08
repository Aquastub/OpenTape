package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class lr extends hd1 implements s80 {
    public final /* synthetic */ int p;
    public int q;
    public /* synthetic */ boolean r;
    public final /* synthetic */ rr s;
    public final /* synthetic */ int t;
    public Object u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lr(rr rrVar, int i, rn rnVar, int i2) {
        super(2, rnVar);
        this.p = i2;
        this.s = rrVar;
        this.t = i;
    }

    @Override // defpackage.nb
    public final rn create(Object obj, rn rnVar) {
        int i = this.p;
        int i2 = this.t;
        rr rrVar = this.s;
        switch (i) {
            case 0:
                lr lrVar = new lr(rrVar, i2, rnVar, 0);
                lrVar.r = ((Boolean) obj).booleanValue();
                return lrVar;
            default:
                lr lrVar2 = new lr(rrVar, i2, rnVar, 1);
                lrVar2.r = ((Boolean) obj).booleanValue();
                return lrVar2;
        }
    }

    @Override // defpackage.s80
    public final Object invoke(Object obj, Object obj2) {
        int i = this.p;
        ak1 ak1Var = ak1.a;
        Boolean bool = (Boolean) obj;
        bool.booleanValue();
        rn rnVar = (rn) obj2;
        switch (i) {
        }
        return ((lr) create(bool, rnVar)).invokeSuspend(ak1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0035, code lost:
    
        if (r10 == r4) goto L17;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005d  */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v7 */
    @Override // defpackage.nb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            int r0 = r9.p
            int r1 = r9.t
            r2 = 0
            java.lang.String r3 = "call to 'resume' before 'invoke' with coroutine"
            vo r4 = defpackage.vo.p
            r5 = 1
            r6 = 2
            rr r7 = r9.s
            switch(r0) {
                case 0: goto L62;
                default: goto L10;
            }
        L10:
            int r0 = r9.q
            if (r0 == 0) goto L28
            if (r0 == r5) goto L22
            if (r0 != r6) goto L1e
            java.lang.Object r9 = r9.u
            defpackage.kr1.K(r10)
            goto L4d
        L1e:
            defpackage.t0.o(r3)
            goto L61
        L22:
            boolean r0 = r9.r
            defpackage.kr1.K(r10)
            goto L38
        L28:
            defpackage.kr1.K(r10)
            boolean r0 = r9.r
            r9.r = r0
            r9.q = r5
            java.lang.Object r10 = r7.i(r9)
            if (r10 != r4) goto L38
            goto L48
        L38:
            if (r0 == 0) goto L54
            af0 r0 = r7.g()
            r9.u = r10
            r9.q = r6
            java.lang.Object r9 = r0.e(r9)
            if (r9 != r4) goto L4a
        L48:
            r2 = r4
            goto L61
        L4a:
            r8 = r10
            r10 = r9
            r9 = r8
        L4d:
            java.lang.Number r10 = (java.lang.Number) r10
            int r1 = r10.intValue()
            r10 = r9
        L54:
            pq r2 = new pq
            if (r10 == 0) goto L5d
            int r9 = r10.hashCode()
            goto L5e
        L5d:
            r9 = 0
        L5e:
            r2.<init>(r9, r1, r10)
        L61:
            return r2
        L62:
            int r0 = r9.q
            if (r0 == 0) goto L80
            if (r0 == r5) goto L78
            if (r0 != r6) goto L74
            boolean r0 = r9.r
            java.lang.Object r9 = r9.u
            java.lang.Throwable r9 = (java.lang.Throwable) r9
            defpackage.kr1.K(r10)
            goto Laa
        L74:
            defpackage.t0.o(r3)
            goto Lc0
        L78:
            boolean r0 = r9.r
            defpackage.kr1.K(r10)     // Catch: java.lang.Throwable -> L7e
            goto L90
        L7e:
            r10 = move-exception
            goto L93
        L80:
            defpackage.kr1.K(r10)
            boolean r0 = r9.r
            r9.r = r0     // Catch: java.lang.Throwable -> L7e
            r9.q = r5     // Catch: java.lang.Throwable -> L7e
            java.lang.Object r10 = defpackage.rr.f(r7, r0, r9)     // Catch: java.lang.Throwable -> L7e
            if (r10 != r4) goto L90
            goto La5
        L90:
            za1 r10 = (defpackage.za1) r10     // Catch: java.lang.Throwable -> L7e
            goto Lb7
        L93:
            if (r0 == 0) goto Lb1
            af0 r1 = r7.g()
            r9.u = r10
            r9.r = r0
            r9.q = r6
            java.lang.Object r9 = r1.e(r9)
            if (r9 != r4) goto La7
        La5:
            r2 = r4
            goto Lc0
        La7:
            r8 = r10
            r10 = r9
            r9 = r8
        Laa:
            java.lang.Number r10 = (java.lang.Number) r10
            int r1 = r10.intValue()
            r10 = r9
        Lb1:
            zz0 r9 = new zz0
            r9.<init>(r10, r1)
            r10 = r9
        Lb7:
            java.lang.Boolean r9 = java.lang.Boolean.valueOf(r0)
            xv0 r2 = new xv0
            r2.<init>(r10, r9)
        Lc0:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lr.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
