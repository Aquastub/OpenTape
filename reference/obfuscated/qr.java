package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class qr extends hd1 implements s80 {
    public u11 p;
    public int q;
    public /* synthetic */ Object r;
    public final /* synthetic */ u11 s;
    public final /* synthetic */ rr t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ boolean v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qr(u11 u11Var, rr rrVar, Object obj, boolean z, rn rnVar) {
        super(2, rnVar);
        this.s = u11Var;
        this.t = rrVar;
        this.u = obj;
        this.v = z;
    }

    @Override // defpackage.nb
    public final rn create(Object obj, rn rnVar) {
        qr qrVar = new qr(this.s, this.t, this.u, this.v, rnVar);
        qrVar.r = obj;
        return qrVar;
    }

    @Override // defpackage.s80
    public final Object invoke(Object obj, Object obj2) {
        return ((qr) create((w10) obj, (rn) obj2)).invokeSuspend(ak1.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0054, code lost:
    
        if (r6.b(r2, r8) == r7) goto L16;
     */
    @Override // defpackage.nb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            int r0 = r8.q
            r1 = 0
            java.lang.Object r2 = r8.u
            rr r3 = r8.t
            u11 r4 = r8.s
            r5 = 2
            r6 = 1
            vo r7 = defpackage.vo.p
            if (r0 == 0) goto L27
            if (r0 == r6) goto L1d
            if (r0 != r5) goto L17
            defpackage.kr1.K(r9)
            goto L57
        L17:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r8)
            return r1
        L1d:
            u11 r0 = r8.p
            java.lang.Object r6 = r8.r
            w10 r6 = (defpackage.w10) r6
            defpackage.kr1.K(r9)
            goto L42
        L27:
            defpackage.kr1.K(r9)
            java.lang.Object r9 = r8.r
            w10 r9 = (defpackage.w10) r9
            af0 r0 = r3.g()
            r8.r = r9
            r8.p = r4
            r8.q = r6
            java.lang.Object r0 = r0.b(r8)
            if (r0 != r7) goto L3f
            goto L56
        L3f:
            r6 = r9
            r9 = r0
            r0 = r4
        L42:
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            r0.p = r9
            r8.r = r1
            r8.p = r1
            r8.q = r5
            java.lang.Object r9 = r6.b(r2, r8)
            if (r9 != r7) goto L57
        L56:
            return r7
        L57:
            boolean r8 = r8.v
            if (r8 == 0) goto L6f
            io1 r8 = r3.h
            pq r9 = new pq
            if (r2 == 0) goto L66
            int r0 = r2.hashCode()
            goto L67
        L66:
            r0 = 0
        L67:
            int r1 = r4.p
            r9.<init>(r0, r1, r2)
            r8.S(r9)
        L6f:
            ak1 r8 = defpackage.ak1.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qr.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
