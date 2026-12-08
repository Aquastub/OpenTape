package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ie extends qg {
    public final s80 u;

    public ie(s80 s80Var, jo joVar, int i, cd cdVar) {
        super(s80Var, joVar, i, cdVar, 0);
        this.u = s80Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0022  */
    @Override // defpackage.qg, defpackage.pg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.py0 r5, defpackage.rn r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof defpackage.he
            if (r0 == 0) goto L13
            r0 = r6
            he r0 = (defpackage.he) r0
            int r1 = r0.s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.s = r1
            goto L1a
        L13:
            he r0 = new he
            sn r6 = (defpackage.sn) r6
            r0.<init>(r4, r6)
        L1a:
            java.lang.Object r6 = r0.q
            int r1 = r0.s
            r2 = 0
            r3 = 1
            if (r1 == 0) goto L30
            if (r1 != r3) goto L2a
            py0 r5 = r0.p
            defpackage.kr1.K(r6)
            goto L40
        L2a:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r4)
            return r2
        L30:
            defpackage.kr1.K(r6)
            r0.p = r5
            r0.s = r3
            java.lang.Object r4 = super.c(r5, r0)
            vo r6 = defpackage.vo.p
            if (r4 != r6) goto L40
            return r6
        L40:
            oy0 r5 = (defpackage.oy0) r5
            jd r4 = r5.s
            boolean r4 = r4.x()
            if (r4 == 0) goto L4d
            ak1 r4 = defpackage.ak1.a
            return r4
        L4d:
            java.lang.String r4 = "'awaitClose { yourCallbackOrListener.cancel() }' should be used in the end of callbackFlow block.\nOtherwise, a callback/listener may leak in case of external cancellation.\nSee callbackFlow API documentation for the details."
            defpackage.t0.o(r4)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ie.c(py0, rn):java.lang.Object");
    }

    @Override // defpackage.qg, defpackage.pg
    public final pg d(jo joVar, int i, cd cdVar) {
        return new ie(this.u, joVar, i, cdVar);
    }
}
