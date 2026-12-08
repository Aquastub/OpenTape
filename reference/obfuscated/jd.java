package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class jd implements mg {
    public static final /* synthetic */ AtomicLongFieldUpdater q = AtomicLongFieldUpdater.newUpdater(jd.class, "sendersAndCloseStatus$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater r = AtomicLongFieldUpdater.newUpdater(jd.class, "receivers$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater s = AtomicLongFieldUpdater.newUpdater(jd.class, "bufferEnd$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater t = AtomicLongFieldUpdater.newUpdater(jd.class, "completedExpandBuffersAndPauseFlag$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater u = AtomicReferenceFieldUpdater.newUpdater(jd.class, Object.class, "sendSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater v = AtomicReferenceFieldUpdater.newUpdater(jd.class, Object.class, "receiveSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater w = AtomicReferenceFieldUpdater.newUpdater(jd.class, Object.class, "bufferEndSegment$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater x = AtomicReferenceFieldUpdater.newUpdater(jd.class, Object.class, "_closeCause$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater y = AtomicReferenceFieldUpdater.newUpdater(jd.class, Object.class, "closeHandler$volatile");
    private volatile /* synthetic */ Object _closeCause$volatile;
    private volatile /* synthetic */ long bufferEnd$volatile;
    private volatile /* synthetic */ Object bufferEndSegment$volatile;
    private volatile /* synthetic */ Object closeHandler$volatile;
    private volatile /* synthetic */ long completedExpandBuffersAndPauseFlag$volatile;
    public final int p;
    private volatile /* synthetic */ Object receiveSegment$volatile;
    private volatile /* synthetic */ long receivers$volatile;
    private volatile /* synthetic */ Object sendSegment$volatile;
    private volatile /* synthetic */ long sendersAndCloseStatus$volatile;

    public jd(int i) {
        this.p = i;
        if (i < 0) {
            t0.h(fo.i(i, "Invalid channel capacity: ", ", should be >=0"));
            throw null;
        }
        ah ahVar = ld.a;
        this.bufferEnd$volatile = i != 0 ? i != Integer.MAX_VALUE ? i : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag$volatile = s.get(this);
        ah ahVar2 = new ah(0L, null, this, 3);
        this.sendSegment$volatile = ahVar2;
        this.receiveSegment$volatile = ahVar2;
        if (z()) {
            ahVar2 = ld.a;
            ahVar2.getClass();
        }
        this.bufferEndSegment$volatile = ahVar2;
        this._closeCause$volatile = ld.s;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.Object C(defpackage.jd r13, defpackage.sn r14) {
        /*
            boolean r0 = r14 instanceof defpackage.hd
            if (r0 == 0) goto L14
            r0 = r14
            hd r0 = (defpackage.hd) r0
            int r1 = r0.r
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L14
            int r1 = r1 - r2
            r0.r = r1
        L12:
            r6 = r0
            goto L1a
        L14:
            hd r0 = new hd
            r0.<init>(r13, r14)
            goto L12
        L1a:
            java.lang.Object r14 = r6.p
            int r0 = r6.r
            r1 = 0
            r2 = 1
            if (r0 == 0) goto L32
            if (r0 != r2) goto L2c
            defpackage.kr1.K(r14)
            zg r14 = (defpackage.zg) r14
            java.lang.Object r13 = r14.a
            return r13
        L2c:
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r13)
            return r1
        L32:
            defpackage.kr1.K(r14)
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r14 = defpackage.jd.v
            java.lang.Object r14 = r14.get(r13)
            ah r14 = (defpackage.ah) r14
        L3d:
            boolean r0 = r13.w()
            if (r0 == 0) goto L4d
            java.lang.Throwable r13 = r13.q()
            xg r14 = new xg
            r14.<init>(r13)
            return r14
        L4d:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = defpackage.jd.r
            long r4 = r0.getAndIncrement(r13)
            int r0 = defpackage.ld.b
            long r7 = (long) r0
            long r9 = r4 / r7
            long r7 = r4 % r7
            int r3 = (int) r7
            long r7 = r14.r
            int r0 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r0 == 0) goto L6a
            ah r0 = r13.p(r9, r14)
            if (r0 != 0) goto L68
            goto L3d
        L68:
            r8 = r0
            goto L6b
        L6a:
            r8 = r14
        L6b:
            r12 = 0
            r7 = r13
            r9 = r3
            r10 = r4
            java.lang.Object r13 = r7.H(r8, r9, r10, r12)
            my r14 = defpackage.ld.m
            if (r13 == r14) goto L9f
            my r14 = defpackage.ld.o
            if (r13 != r14) goto L89
            long r13 = r7.t()
            int r13 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r13 >= 0) goto L86
            r8.b()
        L86:
            r13 = r7
            r14 = r8
            goto L3d
        L89:
            my r14 = defpackage.ld.n
            if (r13 != r14) goto L9b
            r6.r = r2
            r1 = r7
            r2 = r8
            java.lang.Object r13 = r1.D(r2, r3, r4, r6)
            vo r14 = defpackage.vo.p
            if (r13 != r14) goto L9a
            return r14
        L9a:
            return r13
        L9b:
            r8.b()
            return r13
        L9f:
            java.lang.String r13 = "unexpected"
            defpackage.t0.o(r13)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jd.C(jd, sn):java.lang.Object");
    }

    public static final ah a(jd jdVar, long j, ah ahVar) {
        Object x2;
        jd jdVar2;
        ah ahVar2 = ld.a;
        kd kdVar = kd.p;
        loop0: while (true) {
            x2 = sc.x(ahVar, j, kdVar);
            if (!qd.v(x2)) {
                g61 q2 = qd.q(x2);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = u;
                    g61 g61Var = (g61) atomicReferenceFieldUpdater.get(jdVar);
                    if (g61Var.r >= q2.r) {
                        break loop0;
                    }
                    if (!q2.j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(jdVar, g61Var, q2)) {
                        if (atomicReferenceFieldUpdater.get(jdVar) != g61Var) {
                            if (q2.f()) {
                                q2.e();
                            }
                        }
                    }
                    if (g61Var.f()) {
                        g61Var.e();
                    }
                }
            } else {
                break;
            }
        }
        boolean v2 = qd.v(x2);
        AtomicLongFieldUpdater atomicLongFieldUpdater = r;
        if (v2) {
            jdVar.x();
            if (ahVar.r * ld.b < atomicLongFieldUpdater.get(jdVar)) {
                ahVar.b();
                return null;
            }
        } else {
            ah ahVar3 = (ah) qd.q(x2);
            long j2 = ahVar3.r;
            if (j2 <= j) {
                return ahVar3;
            }
            long j3 = ld.b * j2;
            while (true) {
                long j4 = q.get(jdVar);
                long j5 = 1152921504606846975L & j4;
                if (j5 >= j3) {
                    jdVar2 = jdVar;
                    break;
                }
                jdVar2 = jdVar;
                if (q.compareAndSet(jdVar2, j4, (((int) (j4 >> 60)) << 60) + j5)) {
                    break;
                }
                jdVar = jdVar2;
            }
            if (j2 * ld.b < atomicLongFieldUpdater.get(jdVar2)) {
                ahVar3.b();
            }
        }
        return null;
    }

    public static final void c(jd jdVar, Object obj, tf tfVar) {
        tfVar.resumeWith(new l31(jdVar.s()));
    }

    public static final int f(jd jdVar, ah ahVar, int i, Object obj, long j, Object obj2, boolean z) {
        ahVar.n(i, obj);
        if (z) {
            return jdVar.I(ahVar, i, obj, j, obj2, z);
        }
        Object l = ahVar.l(i);
        if (l == null) {
            if (jdVar.i(j)) {
                if (ahVar.k(i, null, ld.d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (ahVar.k(i, null, obj2)) {
                    return 2;
                }
            }
        } else if (l instanceof do1) {
            ahVar.n(i, null);
            if (jdVar.F(l, obj)) {
                ahVar.o(i, ld.i);
                return 0;
            }
            my myVar = ld.k;
            if (ahVar.u.getAndSet((i * 2) + 1, myVar) == myVar) {
                return 5;
            }
            ahVar.m(i, true);
            return 5;
        }
        return jdVar.I(ahVar, i, obj, j, obj2, z);
    }

    public static void u(jd jdVar) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = t;
        if ((atomicLongFieldUpdater.addAndGet(jdVar, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(jdVar) & 4611686018427387904L) != 0) {
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x0011, code lost:
    
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void A(long r5, defpackage.ah r7) {
        /*
            r4 = this;
        L0:
            long r0 = r7.r
            int r0 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r0 >= 0) goto L11
            cl r0 = r7.c()
            ah r0 = (defpackage.ah) r0
            if (r0 != 0) goto Lf
            goto L11
        Lf:
            r7 = r0
            goto L0
        L11:
            boolean r5 = r7.d()
            if (r5 == 0) goto L22
            cl r5 = r7.c()
            ah r5 = (defpackage.ah) r5
            if (r5 != 0) goto L20
            goto L22
        L20:
            r7 = r5
            goto L11
        L22:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = defpackage.jd.w
            java.lang.Object r6 = r5.get(r4)
            g61 r6 = (defpackage.g61) r6
            long r0 = r6.r
            long r2 = r7.r
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 < 0) goto L33
            goto L49
        L33:
            boolean r0 = r7.j()
            if (r0 != 0) goto L3a
            goto L11
        L3a:
            boolean r0 = r5.compareAndSet(r4, r6, r7)
            if (r0 == 0) goto L4a
            boolean r4 = r6.f()
            if (r4 == 0) goto L49
            r6.e()
        L49:
            return
        L4a:
            java.lang.Object r0 = r5.get(r4)
            if (r0 == r6) goto L3a
            boolean r5 = r7.f()
            if (r5 == 0) goto L22
            r7.e()
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jd.A(long, ah):void");
    }

    public final Object B(rn rnVar, Object obj) {
        tf tfVar = new tf(1, oi1.D(rnVar));
        tfVar.r();
        tfVar.resumeWith(new l31(s()));
        Object q2 = tfVar.q();
        return q2 == vo.p ? q2 : ak1.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object D(defpackage.ah r10, int r11, long r12, defpackage.sn r14) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jd.D(ah, int, long, sn):java.lang.Object");
    }

    public final void E(do1 do1Var, boolean z) {
        if (do1Var instanceof rf) {
            ((rn) do1Var).resumeWith(new l31(z ? r() : s()));
            return;
        }
        if (do1Var instanceof n01) {
            ((n01) do1Var).p.resumeWith(new zg(new xg(q())));
            return;
        }
        if (!(do1Var instanceof ed)) {
            if (do1Var instanceof l61) {
                ((l61) do1Var).h(this, ld.l);
                return;
            } else {
                te0.j(do1Var, "Unexpected waiter: ");
                return;
            }
        }
        ed edVar = (ed) do1Var;
        tf tfVar = edVar.q;
        tfVar.getClass();
        edVar.q = null;
        edVar.p = ld.l;
        Throwable q2 = edVar.r.q();
        if (q2 == null) {
            tfVar.resumeWith(Boolean.FALSE);
        } else {
            tfVar.resumeWith(new l31(q2));
        }
    }

    public final boolean F(Object obj, Object obj2) {
        if (obj instanceof l61) {
            return ((l61) obj).h(this, obj2) == 0;
        }
        if (obj instanceof n01) {
            return ld.a(((n01) obj).p, new zg(obj2), null);
        }
        if (!(obj instanceof ed)) {
            if (obj instanceof rf) {
                return ld.a((rf) obj, obj2, null);
            }
            te0.j(obj, "Unexpected receiver type: ");
            return false;
        }
        ed edVar = (ed) obj;
        tf tfVar = edVar.q;
        tfVar.getClass();
        edVar.q = null;
        edVar.p = obj2;
        return ld.a(tfVar, Boolean.TRUE, null);
    }

    public final boolean G(Object obj, ah ahVar, int i) {
        yh1 yh1Var;
        boolean z = obj instanceof rf;
        ak1 ak1Var = ak1.a;
        if (z) {
            return ld.a((rf) obj, ak1Var, null);
        }
        if (!(obj instanceof l61)) {
            te0.j(obj, "Unexpected waiter: ");
            return false;
        }
        int h = ((l61) obj).h(this, ak1Var);
        yh1 yh1Var2 = yh1.p;
        yh1 yh1Var3 = yh1.q;
        if (h == 0) {
            yh1Var = yh1Var2;
        } else if (h == 1) {
            yh1Var = yh1Var3;
        } else if (h == 2) {
            yh1Var = yh1.r;
        } else {
            if (h != 3) {
                throw new IllegalStateException(("Unexpected internal result: " + h).toString());
            }
            yh1Var = yh1.s;
        }
        if (yh1Var == yh1Var3) {
            ahVar.n(i, null);
        }
        return yh1Var == yh1Var2;
    }

    public final Object H(ah ahVar, int i, long j, Object obj) {
        Object l = ahVar.l(i);
        AtomicReferenceArray atomicReferenceArray = ahVar.u;
        AtomicLongFieldUpdater atomicLongFieldUpdater = q;
        if (l == null) {
            if (j >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return ld.n;
                }
                if (ahVar.k(i, l, obj)) {
                    o();
                    return ld.m;
                }
            }
        } else if (l == ld.d && ahVar.k(i, l, ld.i)) {
            o();
            Object obj2 = atomicReferenceArray.get(i * 2);
            ahVar.n(i, null);
            return obj2;
        }
        while (true) {
            Object l2 = ahVar.l(i);
            if (l2 == null || l2 == ld.e) {
                if (j < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (ahVar.k(i, l2, ld.h)) {
                        o();
                        return ld.o;
                    }
                } else {
                    if (obj == null) {
                        return ld.n;
                    }
                    if (ahVar.k(i, l2, obj)) {
                        o();
                        return ld.m;
                    }
                }
            } else if (l2 != ld.d) {
                my myVar = ld.j;
                if (l2 == myVar) {
                    return ld.o;
                }
                if (l2 == ld.h) {
                    return ld.o;
                }
                if (l2 == ld.l) {
                    o();
                    return ld.o;
                }
                if (l2 != ld.g && ahVar.k(i, l2, ld.f)) {
                    boolean z = l2 instanceof eo1;
                    if (z) {
                        l2 = ((eo1) l2).a;
                    }
                    if (G(l2, ahVar, i)) {
                        ahVar.o(i, ld.i);
                        o();
                        Object obj3 = atomicReferenceArray.get(i * 2);
                        ahVar.n(i, null);
                        return obj3;
                    }
                    ahVar.o(i, myVar);
                    ahVar.i();
                    if (z) {
                        o();
                    }
                    return ld.o;
                }
            } else if (ahVar.k(i, l2, ld.i)) {
                o();
                Object obj4 = atomicReferenceArray.get(i * 2);
                ahVar.n(i, null);
                return obj4;
            }
        }
    }

    public final int I(ah ahVar, int i, Object obj, long j, Object obj2, boolean z) {
        while (true) {
            Object l = ahVar.l(i);
            if (l == null) {
                if (!i(j) || z) {
                    if (z) {
                        if (ahVar.k(i, null, ld.j)) {
                            ahVar.i();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (ahVar.k(i, null, obj2)) {
                            return 2;
                        }
                    }
                } else if (ahVar.k(i, null, ld.d)) {
                    break;
                }
            } else {
                if (l != ld.e) {
                    my myVar = ld.k;
                    if (l == myVar) {
                        ahVar.n(i, null);
                        return 5;
                    }
                    if (l == ld.h) {
                        ahVar.n(i, null);
                        return 5;
                    }
                    if (l == ld.l) {
                        ahVar.n(i, null);
                        x();
                        return 4;
                    }
                    ahVar.n(i, null);
                    if (l instanceof eo1) {
                        l = ((eo1) l).a;
                    }
                    if (F(l, obj)) {
                        ahVar.o(i, ld.i);
                        return 0;
                    }
                    if (ahVar.u.getAndSet((i * 2) + 1, myVar) != myVar) {
                        ahVar.m(i, true);
                    }
                    return 5;
                }
                if (ahVar.k(i, l, ld.d)) {
                    break;
                }
            }
        }
        return 1;
    }

    public final void J(long j) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        jd jdVar = this;
        if (jdVar.z()) {
            return;
        }
        while (true) {
            atomicLongFieldUpdater = s;
            if (atomicLongFieldUpdater.get(jdVar) > j) {
                break;
            } else {
                jdVar = this;
            }
        }
        int i = ld.c;
        int i2 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = t;
            if (i2 < i) {
                long j2 = atomicLongFieldUpdater.get(jdVar);
                if (j2 == (4611686018427387903L & atomicLongFieldUpdater2.get(jdVar)) && j2 == atomicLongFieldUpdater.get(jdVar)) {
                    return;
                } else {
                    i2++;
                }
            } else {
                while (true) {
                    long j3 = atomicLongFieldUpdater2.get(jdVar);
                    if (atomicLongFieldUpdater2.compareAndSet(jdVar, j3, (j3 & 4611686018427387903L) + 4611686018427387904L)) {
                        break;
                    } else {
                        jdVar = this;
                    }
                }
                while (true) {
                    long j4 = atomicLongFieldUpdater.get(jdVar);
                    long j5 = atomicLongFieldUpdater2.get(jdVar);
                    long j6 = j5 & 4611686018427387903L;
                    boolean z = (j5 & 4611686018427387904L) != 0;
                    if (j4 == j6 && j4 == atomicLongFieldUpdater.get(jdVar)) {
                        break;
                    }
                    if (z) {
                        jdVar = this;
                    } else {
                        jdVar = this;
                        atomicLongFieldUpdater2.compareAndSet(jdVar, j5, 4611686018427387904L + j6);
                    }
                }
                while (true) {
                    long j7 = atomicLongFieldUpdater2.get(jdVar);
                    if (atomicLongFieldUpdater2.compareAndSet(jdVar, j7, j7 & 4611686018427387903L)) {
                        return;
                    } else {
                        jdVar = this;
                    }
                }
            }
        }
    }

    @Override // defpackage.s61
    public Object b(Object obj) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = q;
        boolean z = false;
        long j = 1152921504606846975L;
        boolean z2 = v(atomicLongFieldUpdater.get(this), false) ? false : !i(r1 & 1152921504606846975L);
        yg ygVar = zg.b;
        if (z2) {
            return ygVar;
        }
        Object obj2 = ld.j;
        ah ahVar = (ah) u.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j2 = andIncrement & j;
            boolean v2 = v(andIncrement, z);
            int i = ld.b;
            long j3 = i;
            long j4 = j2 / j3;
            int i2 = (int) (j2 % j3);
            if (ahVar.r != j4) {
                ah a = a(this, j4, ahVar);
                if (a != null) {
                    ahVar = a;
                } else {
                    if (v2) {
                        return new xg(s());
                    }
                    z = false;
                    j = 1152921504606846975L;
                }
            }
            int f = f(this, ahVar, i2, obj, j2, obj2, v2);
            ak1 ak1Var = ak1.a;
            if (f == 0) {
                ahVar.b();
                return ak1Var;
            }
            if (f == 1) {
                return ak1Var;
            }
            if (f == 2) {
                if (v2) {
                    ahVar.i();
                    return new xg(s());
                }
                do1 do1Var = obj2 instanceof do1 ? (do1) obj2 : null;
                if (do1Var != null) {
                    do1Var.b(ahVar, i2 + i);
                }
                ahVar.i();
                return ygVar;
            }
            if (f == 3) {
                t0.o("unexpected");
                return null;
            }
            if (f == 4) {
                if (j2 < r.get(this)) {
                    ahVar.b();
                }
                return new xg(s());
            }
            if (f == 5) {
                ahVar.b();
            }
            z = false;
            j = 1152921504606846975L;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0144 A[RETURN] */
    @Override // defpackage.s61
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object d(defpackage.rn r24, java.lang.Object r25) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jd.d(rn, java.lang.Object):java.lang.Object");
    }

    @Override // defpackage.s61
    public final boolean e(Throwable th) {
        return j(th, false);
    }

    @Override // defpackage.mg
    public final void g(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        j(cancellationException, true);
    }

    @Override // defpackage.mg
    public final Object h(tj tjVar) {
        return C(this, tjVar);
    }

    public final boolean i(long j) {
        return j < s.get(this) || j < r.get(this) + ((long) this.p);
    }

    @Override // defpackage.mg
    public final ed iterator() {
        return new ed(this);
    }

    public final boolean j(Throwable th, boolean z) {
        jd jdVar;
        boolean z2;
        long j;
        long j2;
        Object obj;
        long j3;
        AtomicLongFieldUpdater atomicLongFieldUpdater = q;
        if (z) {
            while (true) {
                long j4 = atomicLongFieldUpdater.get(this);
                if (((int) (j4 >> 60)) != 0) {
                    break;
                }
                ah ahVar = ld.a;
                jdVar = this;
                if (atomicLongFieldUpdater.compareAndSet(jdVar, j4, (j4 & 1152921504606846975L) + 1152921504606846976L)) {
                    break;
                }
                this = jdVar;
            }
        }
        jdVar = this;
        my myVar = ld.s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = x;
            if (atomicReferenceFieldUpdater.compareAndSet(jdVar, myVar, th)) {
                z2 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(jdVar) != myVar) {
                z2 = false;
                break;
            }
        }
        if (z) {
            do {
                j3 = atomicLongFieldUpdater.get(jdVar);
            } while (!atomicLongFieldUpdater.compareAndSet(jdVar, j3, 3458764513820540928L + (j3 & 1152921504606846975L)));
        } else {
            do {
                j = atomicLongFieldUpdater.get(jdVar);
                int i = (int) (j >> 60);
                if (i == 0) {
                    j2 = (j & 1152921504606846975L) + 2305843009213693952L;
                } else {
                    if (i != 1) {
                        break;
                    }
                    j2 = (j & 1152921504606846975L) + 3458764513820540928L;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(jdVar, j, j2));
        }
        jdVar.x();
        if (z2) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = y;
                obj = atomicReferenceFieldUpdater2.get(jdVar);
                my myVar2 = obj == null ? ld.q : ld.r;
                while (!atomicReferenceFieldUpdater2.compareAndSet(jdVar, obj, myVar2)) {
                    if (atomicReferenceFieldUpdater2.get(jdVar) != obj) {
                        break;
                    }
                }
            }
            if (obj != null) {
                oi1.f(1, obj);
                ((o80) obj).invoke(jdVar.q());
                return z2;
            }
        }
        return z2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x008d, code lost:
    
        r1 = (defpackage.ah) ((defpackage.cl) defpackage.cl.q.get(r1));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.ah k(long r13) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jd.k(long):ah");
    }

    @Override // defpackage.mg
    public final y4 l() {
        fd fdVar = fd.p;
        oi1.f(3, fdVar);
        gd gdVar = gd.p;
        oi1.f(3, gdVar);
        return new y4(this, fdVar, gdVar, null);
    }

    @Override // defpackage.mg
    public final Object m() {
        ah ahVar;
        AtomicLongFieldUpdater atomicLongFieldUpdater = r;
        long j = atomicLongFieldUpdater.get(this);
        long j2 = q.get(this);
        if (v(j2, true)) {
            return new xg(q());
        }
        long j3 = j2 & 1152921504606846975L;
        yg ygVar = zg.b;
        if (j >= j3) {
            return ygVar;
        }
        Object obj = ld.k;
        ah ahVar2 = (ah) v.get(this);
        while (!this.w()) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j4 = ld.b;
            long j5 = andIncrement / j4;
            int i = (int) (andIncrement % j4);
            if (ahVar2.r != j5) {
                ah p = this.p(j5, ahVar2);
                if (p == null) {
                    continue;
                } else {
                    ahVar = p;
                }
            } else {
                ahVar = ahVar2;
            }
            jd jdVar = this;
            Object H = jdVar.H(ahVar, i, andIncrement, obj);
            ahVar2 = ahVar;
            if (H == ld.m) {
                do1 do1Var = obj instanceof do1 ? (do1) obj : null;
                if (do1Var != null) {
                    do1Var.b(ahVar2, i);
                }
                jdVar.J(andIncrement);
                ahVar2.i();
                return ygVar;
            }
            if (H != ld.o) {
                if (H != ld.n) {
                    ahVar2.b();
                    return H;
                }
                t0.o("unexpected");
                return null;
            }
            if (andIncrement < jdVar.t()) {
                ahVar2.b();
            }
            this = jdVar;
        }
        return new xg(this.q());
    }

    public final void n(long j) {
        ah ahVar = (ah) v.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = r;
            long j2 = atomicLongFieldUpdater.get(this);
            if (j < Math.max(this.p + j2, s.get(this))) {
                return;
            }
            jd jdVar = this;
            if (atomicLongFieldUpdater.compareAndSet(jdVar, j2, 1 + j2)) {
                long j3 = ld.b;
                long j4 = j2 / j3;
                int i = (int) (j2 % j3);
                if (ahVar.r != j4) {
                    ah p = jdVar.p(j4, ahVar);
                    if (p != null) {
                        ahVar = p;
                    }
                }
                ah ahVar2 = ahVar;
                if (jdVar.H(ahVar2, i, j2, null) != ld.o) {
                    ahVar2.b();
                } else if (j2 < jdVar.t()) {
                    ahVar2.b();
                }
                this = jdVar;
                ahVar = ahVar2;
            }
            this = jdVar;
        }
    }

    public final void o() {
        Object x2;
        if (z()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = w;
        ah ahVar = (ah) atomicReferenceFieldUpdater.get(this);
        loop0: while (true) {
            long andIncrement = s.getAndIncrement(this);
            long j = andIncrement / ld.b;
            if (t() <= andIncrement) {
                if (ahVar.r < j && ahVar.c() != null) {
                    A(j, ahVar);
                }
                u(this);
                return;
            }
            if (ahVar.r != j) {
                kd kdVar = kd.p;
                while (true) {
                    x2 = sc.x(ahVar, j, kdVar);
                    if (!qd.v(x2)) {
                        g61 q2 = qd.q(x2);
                        while (true) {
                            g61 g61Var = (g61) atomicReferenceFieldUpdater.get(this);
                            if (g61Var.r >= q2.r) {
                                break;
                            }
                            if (!q2.j()) {
                                break;
                            }
                            while (!atomicReferenceFieldUpdater.compareAndSet(this, g61Var, q2)) {
                                if (atomicReferenceFieldUpdater.get(this) != g61Var) {
                                    if (q2.f()) {
                                        q2.e();
                                    }
                                }
                            }
                            if (g61Var.f()) {
                                g61Var.e();
                            }
                        }
                    } else {
                        break;
                    }
                }
                ah ahVar2 = null;
                if (qd.v(x2)) {
                    x();
                    A(j, ahVar);
                    u(this);
                } else {
                    ah ahVar3 = (ah) qd.q(x2);
                    long j2 = ahVar3.r;
                    if (j2 > j) {
                        long j3 = j2 * ld.b;
                        if (s.compareAndSet(this, 1 + andIncrement, j3)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = t;
                            if ((atomicLongFieldUpdater.addAndGet(this, j3 - andIncrement) & 4611686018427387904L) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                                }
                            }
                        } else {
                            u(this);
                        }
                    } else {
                        ahVar2 = ahVar3;
                    }
                }
                if (ahVar2 == null) {
                    continue;
                } else {
                    ahVar = ahVar2;
                }
            }
            int i = (int) (andIncrement % ld.b);
            Object l = ahVar.l(i);
            boolean z = l instanceof do1;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = r;
            if (!z || andIncrement < atomicLongFieldUpdater2.get(this) || !ahVar.k(i, l, ld.g)) {
                while (true) {
                    Object l2 = ahVar.l(i);
                    if (!(l2 instanceof do1)) {
                        if (l2 != ld.j) {
                            if (l2 != null) {
                                if (l2 == ld.d || l2 == ld.h || l2 == ld.i || l2 == ld.k || l2 == ld.l) {
                                    break loop0;
                                } else if (l2 != ld.f) {
                                    te0.j(l2, "Unexpected cell state: ");
                                    return;
                                }
                            } else if (ahVar.k(i, l2, ld.e)) {
                                break loop0;
                            }
                        } else {
                            break;
                        }
                    } else if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                        if (ahVar.k(i, l2, new eo1((do1) l2))) {
                            break loop0;
                        }
                    } else if (ahVar.k(i, l2, ld.g)) {
                        if (G(l2, ahVar, i)) {
                            ahVar.o(i, ld.d);
                            break;
                        } else {
                            ahVar.o(i, ld.j);
                            ahVar.i();
                        }
                    }
                }
            } else if (G(l, ahVar, i)) {
                ahVar.o(i, ld.d);
                break;
            } else {
                ahVar.o(i, ld.j);
                ahVar.i();
                u(this);
            }
        }
        u(this);
    }

    public final ah p(long j, ah ahVar) {
        Object x2;
        jd jdVar;
        ah ahVar2 = ld.a;
        kd kdVar = kd.p;
        loop0: while (true) {
            x2 = sc.x(ahVar, j, kdVar);
            if (!qd.v(x2)) {
                g61 q2 = qd.q(x2);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = v;
                    g61 g61Var = (g61) atomicReferenceFieldUpdater.get(this);
                    if (g61Var.r >= q2.r) {
                        break loop0;
                    }
                    if (!q2.j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, g61Var, q2)) {
                        if (atomicReferenceFieldUpdater.get(this) != g61Var) {
                            if (q2.f()) {
                                q2.e();
                            }
                        }
                    }
                    if (g61Var.f()) {
                        g61Var.e();
                    }
                }
            } else {
                break;
            }
        }
        if (qd.v(x2)) {
            x();
            if (ahVar.r * ld.b < t()) {
                ahVar.b();
                return null;
            }
        } else {
            ah ahVar3 = (ah) qd.q(x2);
            long j2 = ahVar3.r;
            if (!z() && j <= s.get(this) / ld.b) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = w;
                    g61 g61Var2 = (g61) atomicReferenceFieldUpdater2.get(this);
                    if (g61Var2.r >= j2 || !ahVar3.j()) {
                        break;
                    }
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, g61Var2, ahVar3)) {
                        if (atomicReferenceFieldUpdater2.get(this) != g61Var2) {
                            if (ahVar3.f()) {
                                ahVar3.e();
                            }
                        }
                    }
                    if (g61Var2.f()) {
                        g61Var2.e();
                    }
                }
            }
            if (j2 <= j) {
                return ahVar3;
            }
            long j3 = j2 * ld.b;
            while (true) {
                long j4 = r.get(this);
                if (j4 >= j3) {
                    jdVar = this;
                    break;
                }
                jdVar = this;
                if (r.compareAndSet(jdVar, j4, j3)) {
                    break;
                }
                this = jdVar;
            }
            if (j2 * ld.b < jdVar.t()) {
                ahVar3.b();
            }
        }
        return null;
    }

    public final Throwable q() {
        return (Throwable) x.get(this);
    }

    public final Throwable r() {
        Throwable q2 = q();
        return q2 == null ? new ti("Channel was closed") : q2;
    }

    public final Throwable s() {
        Throwable q2 = q();
        return q2 == null ? new ui("Channel was closed") : q2;
    }

    public final long t() {
        return q.get(this) & 1152921504606846975L;
    }

    /* JADX WARN: Code restructure failed: missing block: B:101:0x01ae, code lost:
    
        r3 = (defpackage.ah) r3.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x01b5, code lost:
    
        if (r3 != null) goto L90;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 475
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jd.toString():java.lang.String");
    }

    /* JADX WARN: Code restructure failed: missing block: B:84:0x00a2, code lost:
    
        r0 = (defpackage.ah) ((defpackage.cl) defpackage.cl.q.get(r0));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean v(long r14, boolean r16) {
        /*
            Method dump skipped, instructions count: 362
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jd.v(long, boolean):boolean");
    }

    public final boolean w() {
        return v(q.get(this), true);
    }

    public final boolean x() {
        return v(q.get(this), false);
    }

    public boolean y() {
        return false;
    }

    public final boolean z() {
        long j = s.get(this);
        return j == 0 || j == Long.MAX_VALUE;
    }
}
