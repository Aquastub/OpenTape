package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class s21 {
    /* JADX WARN: Removed duplicated region for block: B:15:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0030 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final defpackage.r21 a(defpackage.dp0 r8, java.lang.String r9) {
        /*
            r9.getClass()
            java.nio.charset.Charset r0 = defpackage.gh.a
            if (r8 == 0) goto L51
            java.util.regex.Pattern r0 = defpackage.dp0.c
            java.lang.String[] r0 = r8.b
            int r1 = r0.length
            int r1 = r1 + (-1)
            r2 = 2
            r3 = 0
            int r1 = defpackage.xc.B(r3, r1, r2)
            r2 = 0
            if (r1 < 0) goto L2b
        L17:
            r4 = r0[r3]
            java.lang.String r5 = "charset"
            r6 = 1
            boolean r4 = defpackage.vb1.n0(r4, r5, r6)
            if (r4 == 0) goto L26
            int r3 = r3 + r6
            r0 = r0[r3]
            goto L2c
        L26:
            if (r3 == r1) goto L2b
            int r3 = r3 + 2
            goto L17
        L2b:
            r0 = r2
        L2c:
            if (r0 != 0) goto L30
        L2e:
            r0 = r2
            goto L34
        L30:
            java.nio.charset.Charset r0 = java.nio.charset.Charset.forName(r0)     // Catch: java.lang.IllegalArgumentException -> L2e
        L34:
            if (r0 != 0) goto L51
            java.nio.charset.Charset r0 = defpackage.gh.a
            java.util.regex.Pattern r1 = defpackage.dp0.c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r8)
            java.lang.String r8 = "; charset=utf-8"
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            dp0 r8 = defpackage.zu0.S(r8)     // Catch: java.lang.IllegalArgumentException -> L50
            goto L51
        L50:
            r8 = r2
        L51:
            byte[] r9 = r9.getBytes(r0)
            r9.getClass()
            int r0 = r9.length
            int r1 = r9.length
            long r2 = (long) r1
            r4 = 0
            long r6 = (long) r0
            defpackage.cl1.c(r2, r4, r6)
            r21 r1 = new r21
            r1.<init>(r8, r0, r9)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.s21.a(dp0, java.lang.String):r21");
    }
}
