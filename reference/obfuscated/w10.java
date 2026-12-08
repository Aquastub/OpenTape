package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class w10 extends g10 {
    /* JADX WARN: Removed duplicated region for block: B:26:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(java.lang.Object r5, defpackage.sn r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof defpackage.v10
            if (r0 == 0) goto L13
            r0 = r6
            v10 r0 = (defpackage.v10) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            v10 r0 = new v10
            r0.<init>(r4, r6)
        L18:
            java.lang.Object r6 = r0.r
            int r1 = r0.t
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L32
            if (r1 != r2) goto L2c
            java.io.FileOutputStream r4 = r0.q
            java.io.FileOutputStream r5 = r0.p
            defpackage.kr1.K(r6)     // Catch: java.lang.Throwable -> L2a
            goto L5c
        L2a:
            r4 = move-exception
            goto L6b
        L2c:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r4)
            return r3
        L32:
            defpackage.kr1.K(r6)
            java.util.concurrent.atomic.AtomicBoolean r6 = r4.c
            boolean r6 = r6.get()
            if (r6 != 0) goto L71
            java.io.FileOutputStream r6 = new java.io.FileOutputStream
            java.io.File r1 = r4.a
            r6.<init>(r1)
            i71 r4 = r4.b     // Catch: java.lang.Throwable -> L69
            vj1 r1 = new vj1     // Catch: java.lang.Throwable -> L69
            r1.<init>(r6)     // Catch: java.lang.Throwable -> L69
            r0.p = r6     // Catch: java.lang.Throwable -> L69
            r0.q = r6     // Catch: java.lang.Throwable -> L69
            r0.t = r2     // Catch: java.lang.Throwable -> L69
            java.lang.Object r4 = r4.writeTo(r5, r1, r0)     // Catch: java.lang.Throwable -> L69
            vo r5 = defpackage.vo.p
            if (r4 != r5) goto L5a
            return r5
        L5a:
            r4 = r6
            r5 = r4
        L5c:
            java.io.FileDescriptor r4 = r4.getFD()     // Catch: java.lang.Throwable -> L2a
            r4.sync()     // Catch: java.lang.Throwable -> L2a
            defpackage.sc.s(r5, r3)
            ak1 r4 = defpackage.ak1.a
            return r4
        L69:
            r4 = move-exception
            r5 = r6
        L6b:
            throw r4     // Catch: java.lang.Throwable -> L6c
        L6c:
            r6 = move-exception
            defpackage.sc.s(r5, r4)
            throw r6
        L71:
            java.lang.String r4 = "This scope has already been closed."
            defpackage.t0.o(r4)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.w10.b(java.lang.Object, sn):java.lang.Object");
    }
}
