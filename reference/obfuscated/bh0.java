package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class bh0 extends ef0 {
    public final mh k;
    public final p21 l;

    public bh0(mh mhVar, rg0 rg0Var) {
        rg0Var.getClass();
        this.k = mhVar;
        this.l = rg0Var.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029 A[Catch: IllegalArgumentException -> 0x0030, TryCatch #0 {IllegalArgumentException -> 0x0030, blocks: (B:3:0x0007, B:5:0x0010, B:8:0x001f, B:10:0x0029, B:13:0x002c, B:14:0x002f), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002c A[Catch: IllegalArgumentException -> 0x0030, TryCatch #0 {IllegalArgumentException -> 0x0030, blocks: (B:3:0x0007, B:5:0x0010, B:8:0x001f, B:10:0x0029, B:13:0x002c, B:14:0x002f), top: B:2:0x0007 }] */
    @Override // defpackage.ef0, defpackage.zs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final byte D() {
        /*
            r5 = this;
            mh r5 = r5.k
            java.lang.String r0 = r5.l()
            r1 = 0
            r0.getClass()     // Catch: java.lang.IllegalArgumentException -> L30
            fj1 r2 = defpackage.ef0.L0(r0)     // Catch: java.lang.IllegalArgumentException -> L30
            if (r2 == 0) goto L26
            int r2 = r2.p     // Catch: java.lang.IllegalArgumentException -> L30
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 ^ r2
            r4 = -2147483393(0xffffffff800000ff, float:-3.57E-43)
            int r3 = java.lang.Integer.compare(r3, r4)     // Catch: java.lang.IllegalArgumentException -> L30
            if (r3 <= 0) goto L1f
            goto L26
        L1f:
            byte r2 = (byte) r2     // Catch: java.lang.IllegalArgumentException -> L30
            aj1 r3 = new aj1     // Catch: java.lang.IllegalArgumentException -> L30
            r3.<init>(r2)     // Catch: java.lang.IllegalArgumentException -> L30
            goto L27
        L26:
            r3 = r1
        L27:
            if (r3 == 0) goto L2c
            byte r5 = r3.p     // Catch: java.lang.IllegalArgumentException -> L30
            return r5
        L2c:
            defpackage.ub1.i0(r0)     // Catch: java.lang.IllegalArgumentException -> L30
            throw r1     // Catch: java.lang.IllegalArgumentException -> L30
        L30:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Failed to parse type 'UByte' for input '"
            r2.<init>(r3)
            r2.append(r0)
            r0 = 39
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r2 = 0
            r3 = 6
            defpackage.mh.q(r5, r0, r2, r1, r3)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh0.D():byte");
    }

    @Override // defpackage.xk
    public final p21 c() {
        return this.l;
    }

    @Override // defpackage.ef0, defpackage.zs
    public final int j() {
        mh mhVar = this.k;
        String l = mhVar.l();
        try {
            l.getClass();
            fj1 L0 = ef0.L0(l);
            if (L0 != null) {
                return L0.p;
            }
            ub1.i0(l);
            throw null;
        } catch (IllegalArgumentException unused) {
            mh.q(mhVar, "Failed to parse type 'UInt' for input '" + l + '\'', 0, null, 6);
            throw null;
        }
    }

    @Override // defpackage.ef0, defpackage.zs
    public final long m() {
        mh mhVar = this.k;
        String l = mhVar.l();
        try {
            l.getClass();
            kj1 M0 = ef0.M0(l);
            if (M0 != null) {
                return M0.p;
            }
            ub1.i0(l);
            throw null;
        } catch (IllegalArgumentException unused) {
            mh.q(mhVar, "Failed to parse type 'ULong' for input '" + l + '\'', 0, null, 6);
            throw null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0029 A[Catch: IllegalArgumentException -> 0x0030, TryCatch #0 {IllegalArgumentException -> 0x0030, blocks: (B:3:0x0007, B:5:0x0010, B:8:0x001f, B:10:0x0029, B:13:0x002c, B:14:0x002f), top: B:2:0x0007 }] */
    /* JADX WARN: Removed duplicated region for block: B:13:0x002c A[Catch: IllegalArgumentException -> 0x0030, TryCatch #0 {IllegalArgumentException -> 0x0030, blocks: (B:3:0x0007, B:5:0x0010, B:8:0x001f, B:10:0x0029, B:13:0x002c, B:14:0x002f), top: B:2:0x0007 }] */
    @Override // defpackage.ef0, defpackage.zs
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final short o() {
        /*
            r5 = this;
            mh r5 = r5.k
            java.lang.String r0 = r5.l()
            r1 = 0
            r0.getClass()     // Catch: java.lang.IllegalArgumentException -> L30
            fj1 r2 = defpackage.ef0.L0(r0)     // Catch: java.lang.IllegalArgumentException -> L30
            if (r2 == 0) goto L26
            int r2 = r2.p     // Catch: java.lang.IllegalArgumentException -> L30
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r3 ^ r2
            r4 = -2147418113(0xffffffff8000ffff, float:-9.1834E-41)
            int r3 = java.lang.Integer.compare(r3, r4)     // Catch: java.lang.IllegalArgumentException -> L30
            if (r3 <= 0) goto L1f
            goto L26
        L1f:
            short r2 = (short) r2     // Catch: java.lang.IllegalArgumentException -> L30
            pj1 r3 = new pj1     // Catch: java.lang.IllegalArgumentException -> L30
            r3.<init>(r2)     // Catch: java.lang.IllegalArgumentException -> L30
            goto L27
        L26:
            r3 = r1
        L27:
            if (r3 == 0) goto L2c
            short r5 = r3.p     // Catch: java.lang.IllegalArgumentException -> L30
            return r5
        L2c:
            defpackage.ub1.i0(r0)     // Catch: java.lang.IllegalArgumentException -> L30
            throw r1     // Catch: java.lang.IllegalArgumentException -> L30
        L30:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Failed to parse type 'UShort' for input '"
            r2.<init>(r3)
            r2.append(r0)
            r0 = 39
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r2 = 0
            r3 = 6
            defpackage.mh.q(r5, r0, r2, r1, r3)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bh0.o():short");
    }

    @Override // defpackage.xk
    public final int w(a71 a71Var) {
        a71Var.getClass();
        throw new IllegalStateException("unsupported");
    }
}
