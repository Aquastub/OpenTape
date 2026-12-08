package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ar extends hd1 implements s80 {
    public final /* synthetic */ int p;
    public int q;
    public final /* synthetic */ rr r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ar(rr rrVar, rn rnVar, int i) {
        super(2, rnVar);
        this.p = i;
        this.r = rrVar;
    }

    @Override // defpackage.nb
    public final rn create(Object obj, rn rnVar) {
        int i = this.p;
        rr rrVar = this.r;
        switch (i) {
            case 0:
                return new ar(rrVar, rnVar, 0);
            case 1:
                return new ar(rrVar, rnVar, 1);
            default:
                return new ar(rrVar, rnVar, 2);
        }
    }

    @Override // defpackage.s80
    public final Object invoke(Object obj, Object obj2) {
        int i = this.p;
        ak1 ak1Var = ak1.a;
        switch (i) {
        }
        return ((ar) create((uo) obj, (rn) obj2)).invokeSuspend(ak1Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
    
        if (r10 == r5) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:?, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x003f, code lost:
    
        if (r6.h(r9) == r5) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x007f, code lost:
    
        if (r10 == r5) goto L41;
     */
    @Override // defpackage.nb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r10) {
        /*
            r9 = this;
            int r0 = r9.p
            ak1 r1 = defpackage.ak1.a
            r2 = -1
            r3 = 0
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            vo r5 = defpackage.vo.p
            rr r6 = r9.r
            r7 = 1
            r8 = 2
            switch(r0) {
                case 0: goto L9d;
                case 1: goto L57;
                default: goto L11;
            }
        L11:
            io1 r0 = r6.h
            int r1 = r9.q
            if (r1 == 0) goto L29
            if (r1 == r7) goto L23
            if (r1 != r8) goto L1f
            defpackage.kr1.K(r10)
            goto L4d
        L1f:
            defpackage.t0.o(r4)
            goto L56
        L23:
            defpackage.kr1.K(r10)     // Catch: java.lang.Throwable -> L27
            goto L42
        L27:
            r9 = move-exception
            goto L51
        L29:
            defpackage.kr1.K(r10)
            za1 r10 = r0.z()
            boolean r10 = r10 instanceof defpackage.f30
            if (r10 == 0) goto L39
            za1 r3 = r0.z()
            goto L56
        L39:
            r9.q = r7     // Catch: java.lang.Throwable -> L27
            java.lang.Object r10 = r6.h(r9)     // Catch: java.lang.Throwable -> L27
            if (r10 != r5) goto L42
            goto L4b
        L42:
            r9.q = r8
            r10 = 0
            java.lang.Object r10 = defpackage.rr.e(r6, r10, r9)
            if (r10 != r5) goto L4d
        L4b:
            r3 = r5
            goto L56
        L4d:
            r3 = r10
            za1 r3 = (defpackage.za1) r3
            goto L56
        L51:
            zz0 r3 = new zz0
            r3.<init>(r9, r2)
        L56:
            return r3
        L57:
            int r0 = r9.q
            if (r0 == 0) goto L6c
            if (r0 == r7) goto L68
            if (r0 != r8) goto L63
            defpackage.kr1.K(r10)
            goto L9c
        L63:
            defpackage.t0.o(r4)
            r1 = r3
            goto L9c
        L68:
            defpackage.kr1.K(r10)
            goto L82
        L6c:
            defpackage.kr1.K(r10)
            y4 r10 = r6.i
            r9.q = r7
            java.lang.Object r10 = r10.q
            xj r10 = (defpackage.xj) r10
            java.lang.Object r10 = r10.r(r9)
            if (r10 != r5) goto L7e
            goto L7f
        L7e:
            r10 = r1
        L7f:
            if (r10 != r5) goto L82
            goto L9b
        L82:
            af0 r10 = r6.g()
            t30 r10 = r10.d()
            t30 r10 = defpackage.oi1.g(r10, r2)
            dr r0 = new dr
            r0.<init>(r6, r8)
            r9.q = r8
            java.lang.Object r9 = r10.collect(r0, r9)
            if (r9 != r5) goto L9c
        L9b:
            r1 = r5
        L9c:
            return r1
        L9d:
            int r0 = r9.q
            if (r0 == 0) goto Lac
            if (r0 != r7) goto La7
            defpackage.kr1.K(r10)
            goto Lb8
        La7:
            defpackage.t0.o(r4)
            r1 = r3
            goto Lb8
        Lac:
            defpackage.kr1.K(r10)
            r9.q = r7
            java.lang.Object r9 = defpackage.rr.d(r6, r9)
            if (r9 != r5) goto Lb8
            r1 = r5
        Lb8:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ar.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
