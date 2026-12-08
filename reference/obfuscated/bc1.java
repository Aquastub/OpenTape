package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class bc1 implements v30 {
    public final v30 p;
    public final s80 q;

    public bc1(v30 v30Var, s80 s80Var) {
        this.p = v30Var;
        this.q = s80Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(defpackage.sn r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof defpackage.ac1
            if (r0 == 0) goto L13
            r0 = r10
            ac1 r0 = (defpackage.ac1) r0
            int r1 = r0.t
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.t = r1
            goto L18
        L13:
            ac1 r0 = new ac1
            r0.<init>(r9, r10)
        L18:
            java.lang.Object r10 = r0.r
            int r1 = r0.t
            ak1 r2 = defpackage.ak1.a
            r3 = 0
            r4 = 2
            r5 = 1
            vo r6 = defpackage.vo.p
            if (r1 == 0) goto L3d
            if (r1 == r5) goto L33
            if (r1 != r4) goto L2d
            defpackage.kr1.K(r10)
            return r2
        L2d:
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r9)
            return r3
        L33:
            p41 r9 = r0.q
            bc1 r1 = r0.p
            defpackage.kr1.K(r10)     // Catch: java.lang.Throwable -> L3b
            goto L5c
        L3b:
            r10 = move-exception
            goto L79
        L3d:
            defpackage.kr1.K(r10)
            p41 r10 = new p41
            v30 r1 = r9.p
            jo r7 = r0.getContext()
            r10.<init>(r1, r7)
            s80 r1 = r9.q     // Catch: java.lang.Throwable -> L75
            r0.p = r9     // Catch: java.lang.Throwable -> L75
            r0.q = r10     // Catch: java.lang.Throwable -> L75
            r0.t = r5     // Catch: java.lang.Throwable -> L75
            java.lang.Object r1 = r1.invoke(r10, r0)     // Catch: java.lang.Throwable -> L75
            if (r1 != r6) goto L5a
            goto L73
        L5a:
            r1 = r9
            r9 = r10
        L5c:
            r9.releaseIntercepted()
            v30 r9 = r1.p
            boolean r10 = r9 instanceof defpackage.bc1
            if (r10 == 0) goto L74
            bc1 r9 = (defpackage.bc1) r9
            r0.p = r3
            r0.q = r3
            r0.t = r4
            java.lang.Object r9 = r9.a(r0)
            if (r9 != r6) goto L74
        L73:
            return r6
        L74:
            return r2
        L75:
            r9 = move-exception
            r8 = r10
            r10 = r9
            r9 = r8
        L79:
            r9.releaseIntercepted()
            throw r10
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bc1.a(sn):java.lang.Object");
    }

    @Override // defpackage.v30
    public final Object emit(Object obj, rn rnVar) {
        return this.p.emit(obj, rnVar);
    }
}
