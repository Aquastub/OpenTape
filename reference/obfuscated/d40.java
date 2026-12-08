package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class d40 implements t30 {
    public final /* synthetic */ t30 p;
    public final /* synthetic */ t80 q;

    public d40(t30 t30Var, t80 t80Var) {
        this.p = t30Var;
        this.q = t80Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(13:0|1|(2:3|(9:5|6|7|(1:(1:(1:(5:12|13|14|15|16)(2:22|23))(2:24|25))(2:26|27))(2:38|39)|28|29|30|(3:32|15|16)|33))|46|6|7|(0)(0)|28|29|30|(0)|33|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0060, code lost:
    
        if (r10.collect(r9, r0) == r6) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x004c, code lost:
    
        r9 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x004d, code lost:
    
        r9 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x0088, code lost:
    
        r10 = new defpackage.mf1(r9);
        r9 = r9.q;
        r0.s = r9;
        r0.t = null;
        r0.q = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0099, code lost:
    
        if (defpackage.us1.c(r10, r9, r9, r0) == r6) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:?, code lost:
    
        throw r9;
     */
    /* JADX WARN: Removed duplicated region for block: B:32:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0024  */
    @Override // defpackage.t30
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object collect(defpackage.v30 r9, defpackage.rn r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof defpackage.c40
            if (r0 == 0) goto L13
            r0 = r10
            c40 r0 = (defpackage.c40) r0
            int r1 = r0.q
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.q = r1
            goto L18
        L13:
            c40 r0 = new c40
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.p
            int r1 = r0.q
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            vo r6 = defpackage.vo.p
            if (r1 == 0) goto L51
            if (r1 == r4) goto L42
            if (r1 == r3) goto L3a
            if (r1 != r2) goto L34
            java.lang.Object r8 = r0.s
            p41 r8 = (defpackage.p41) r8
            defpackage.kr1.K(r10)     // Catch: java.lang.Throwable -> L32
            goto L7c
        L32:
            r9 = move-exception
            goto L84
        L34:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r8)
            return r5
        L3a:
            java.lang.Object r8 = r0.s
            java.lang.Throwable r8 = (java.lang.Throwable) r8
            defpackage.kr1.K(r10)
            goto L9c
        L42:
            v30 r9 = r0.t
            java.lang.Object r8 = r0.s
            d40 r8 = (defpackage.d40) r8
            defpackage.kr1.K(r10)     // Catch: java.lang.Throwable -> L4c
            goto L63
        L4c:
            r9 = move-exception
            r7 = r9
            r9 = r8
            r8 = r7
            goto L88
        L51:
            defpackage.kr1.K(r10)
            t30 r10 = r8.p     // Catch: java.lang.Throwable -> L4c
            r0.s = r8     // Catch: java.lang.Throwable -> L4c
            r0.t = r9     // Catch: java.lang.Throwable -> L4c
            r0.q = r4     // Catch: java.lang.Throwable -> L4c
            java.lang.Object r10 = r10.collect(r9, r0)     // Catch: java.lang.Throwable -> L4c
            if (r10 != r6) goto L63
            goto L9b
        L63:
            p41 r10 = new p41
            jo r1 = r0.getContext()
            r10.<init>(r9, r1)
            t80 r8 = r8.q     // Catch: java.lang.Throwable -> L82
            r0.s = r10     // Catch: java.lang.Throwable -> L82
            r0.t = r5     // Catch: java.lang.Throwable -> L82
            r0.q = r2     // Catch: java.lang.Throwable -> L82
            java.lang.Object r8 = r8.invoke(r10, r5, r0)     // Catch: java.lang.Throwable -> L82
            if (r8 != r6) goto L7b
            goto L9b
        L7b:
            r8 = r10
        L7c:
            r8.releaseIntercepted()
            ak1 r8 = defpackage.ak1.a
            return r8
        L82:
            r9 = move-exception
            r8 = r10
        L84:
            r8.releaseIntercepted()
            throw r9
        L88:
            mf1 r10 = new mf1
            r10.<init>(r8)
            t80 r9 = r9.q
            r0.s = r8
            r0.t = r5
            r0.q = r3
            java.lang.Object r9 = defpackage.us1.c(r10, r9, r8, r0)
            if (r9 != r6) goto L9c
        L9b:
            return r6
        L9c:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d40.collect(v30, rn):java.lang.Object");
    }
}
