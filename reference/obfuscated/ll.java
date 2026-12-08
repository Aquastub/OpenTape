package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ll extends jd {
    public final cd z;

    public ll(int i, cd cdVar) {
        super(i);
        this.z = cdVar;
        if (cdVar == cd.p) {
            te0.B(x11.a(jd.class).c(), " instead", "This implementation does not support suspension for senders, use ");
            throw null;
        }
        if (i >= 1) {
            return;
        }
        t0.h(fo.i(i, "Buffered channel capacity must be at least 1, but ", " was specified"));
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:53:0x00b4, code lost:
    
        return r8;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object K(java.lang.Object r16, boolean r17) {
        /*
            r15 = this;
            cd r1 = r15.z
            cd r2 = defpackage.cd.r
            ak1 r8 = defpackage.ak1.a
            if (r1 != r2) goto L17
            java.lang.Object r0 = super.b(r16)
            boolean r1 = r0 instanceof defpackage.yg
            if (r1 == 0) goto L16
            boolean r1 = r0 instanceof defpackage.xg
            if (r1 == 0) goto L15
            goto L16
        L15:
            return r8
        L16:
            return r0
        L17:
            my r6 = defpackage.ld.d
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = defpackage.jd.u
            java.lang.Object r1 = r1.get(r15)
            ah r1 = (defpackage.ah) r1
        L21:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = defpackage.jd.q
            long r2 = r2.getAndIncrement(r15)
            r4 = 1152921504606846975(0xfffffffffffffff, double:1.2882297539194265E-231)
            long r4 = r4 & r2
            r7 = 0
            boolean r7 = r15.v(r2, r7)
            int r9 = defpackage.ld.b
            long r10 = (long) r9
            long r2 = r4 / r10
            long r12 = r4 % r10
            int r12 = (int) r12
            long r13 = r1.r
            int r13 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r13 == 0) goto L53
            ah r2 = defpackage.jd.a(r15, r2, r1)
            if (r2 != 0) goto L52
            if (r7 == 0) goto L21
            java.lang.Throwable r0 = r15.s()
            xg r1 = new xg
            r1.<init>(r0)
            return r1
        L52:
            r1 = r2
        L53:
            r0 = r15
            r3 = r16
            r2 = r12
            int r12 = defpackage.jd.f(r0, r1, r2, r3, r4, r6, r7)
            if (r12 == 0) goto Lb5
            r3 = 1
            if (r12 == r3) goto Lb4
            r3 = 2
            r13 = 0
            if (r12 == r3) goto L8f
            r2 = 3
            if (r12 == r2) goto L89
            r2 = 4
            if (r12 == r2) goto L72
            r2 = 5
            if (r12 == r2) goto L6e
            goto L21
        L6e:
            r1.b()
            goto L21
        L72:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r2 = defpackage.jd.r
            long r2 = r2.get(r15)
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 >= 0) goto L7f
            r1.b()
        L7f:
            java.lang.Throwable r0 = r15.s()
            xg r1 = new xg
            r1.<init>(r0)
            return r1
        L89:
            java.lang.String r0 = "unexpected"
            defpackage.t0.o(r0)
            return r13
        L8f:
            if (r7 == 0) goto L9e
            r1.i()
            java.lang.Throwable r0 = r15.s()
            xg r1 = new xg
            r1.<init>(r0)
            return r1
        L9e:
            boolean r3 = r6 instanceof defpackage.do1
            if (r3 == 0) goto La5
            r13 = r6
            do1 r13 = (defpackage.do1) r13
        La5:
            if (r13 == 0) goto Lac
            int r12 = r2 + r9
            r13.b(r1, r12)
        Lac:
            long r3 = r1.r
            long r3 = r3 * r10
            long r1 = (long) r2
            long r3 = r3 + r1
            r15.n(r3)
        Lb4:
            return r8
        Lb5:
            r1.b()
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ll.K(java.lang.Object, boolean):java.lang.Object");
    }

    @Override // defpackage.jd, defpackage.s61
    public final Object b(Object obj) {
        return K(obj, false);
    }

    @Override // defpackage.jd, defpackage.s61
    public final Object d(rn rnVar, Object obj) {
        if (K(obj, true) instanceof xg) {
            throw s();
        }
        return ak1.a;
    }

    @Override // defpackage.jd
    public final boolean y() {
        return this.z == cd.q;
    }
}
