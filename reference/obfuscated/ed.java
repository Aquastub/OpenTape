package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ed implements do1 {
    public Object p = ld.p;
    public tf q;
    public final /* synthetic */ jd r;

    public ed(jd jdVar) {
        this.r = jdVar;
    }

    public final Object a(sn snVar) {
        ah ahVar;
        ah ahVar2;
        Object obj = this.p;
        boolean z = true;
        if (obj == ld.p || obj == ld.l) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = jd.v;
            jd jdVar = this.r;
            ah ahVar3 = (ah) atomicReferenceFieldUpdater.get(jdVar);
            while (true) {
                if (jdVar.w()) {
                    this.p = ld.l;
                    Throwable q = jdVar.q();
                    if (q != null) {
                        int i = na1.a;
                        throw q;
                    }
                    z = false;
                } else {
                    long andIncrement = jd.r.getAndIncrement(jdVar);
                    long j = ld.b;
                    long j2 = andIncrement / j;
                    int i2 = (int) (andIncrement % j);
                    if (ahVar3.r != j2) {
                        ah p = jdVar.p(j2, ahVar3);
                        if (p == null) {
                            continue;
                        } else {
                            ahVar = p;
                        }
                    } else {
                        ahVar = ahVar3;
                    }
                    Object H = jdVar.H(ahVar, i2, andIncrement, null);
                    my myVar = ld.m;
                    if (H == myVar) {
                        t0.o("unreachable");
                        return null;
                    }
                    my myVar2 = ld.o;
                    if (H == myVar2) {
                        if (andIncrement < jdVar.t()) {
                            ahVar.b();
                        }
                        ahVar3 = ahVar;
                    } else {
                        if (H == ld.n) {
                            tf B = us1.B(oi1.D(snVar));
                            try {
                                this.q = B;
                                Object H2 = jdVar.H(ahVar, i2, andIncrement, this);
                                if (H2 == myVar) {
                                    b(ahVar, i2);
                                } else {
                                    if (H2 == myVar2) {
                                        if (andIncrement < jdVar.t()) {
                                            ahVar.b();
                                        }
                                        ah ahVar4 = (ah) jd.v.get(jdVar);
                                        while (true) {
                                            if (jdVar.w()) {
                                                tf tfVar = this.q;
                                                tfVar.getClass();
                                                this.q = null;
                                                this.p = ld.l;
                                                Throwable q2 = jdVar.q();
                                                if (q2 == null) {
                                                    tfVar.resumeWith(Boolean.FALSE);
                                                } else {
                                                    tfVar.resumeWith(new l31(q2));
                                                }
                                            } else {
                                                long andIncrement2 = jd.r.getAndIncrement(jdVar);
                                                long j3 = ld.b;
                                                long j4 = andIncrement2 / j3;
                                                int i3 = (int) (andIncrement2 % j3);
                                                if (ahVar4.r != j4) {
                                                    ah p2 = jdVar.p(j4, ahVar4);
                                                    if (p2 != null) {
                                                        ahVar2 = p2;
                                                    }
                                                } else {
                                                    ahVar2 = ahVar4;
                                                }
                                                Object H3 = jdVar.H(ahVar2, i3, andIncrement2, this);
                                                ah ahVar5 = ahVar2;
                                                if (H3 == ld.m) {
                                                    b(ahVar5, i3);
                                                    break;
                                                }
                                                if (H3 == ld.o) {
                                                    if (andIncrement2 < jdVar.t()) {
                                                        ahVar5.b();
                                                    }
                                                    ahVar4 = ahVar5;
                                                } else {
                                                    if (H3 == ld.n) {
                                                        throw new IllegalStateException("unexpected");
                                                    }
                                                    ahVar5.b();
                                                    this.p = H3;
                                                    this.q = null;
                                                }
                                            }
                                        }
                                    } else {
                                        ahVar.b();
                                        this.p = H2;
                                        this.q = null;
                                    }
                                    B.z(Boolean.TRUE, null);
                                }
                                return B.q();
                            } catch (Throwable th) {
                                B.y();
                                throw th;
                            }
                        }
                        ahVar.b();
                        this.p = H;
                    }
                }
            }
        }
        return Boolean.valueOf(z);
    }

    @Override // defpackage.do1
    public final void b(g61 g61Var, int i) {
        tf tfVar = this.q;
        if (tfVar != null) {
            tfVar.b(g61Var, i);
        }
    }

    public final Object c() {
        Object obj = this.p;
        my myVar = ld.p;
        if (obj == myVar) {
            t0.o("`hasNext()` has not been invoked");
            return null;
        }
        this.p = myVar;
        if (obj != ld.l) {
            return obj;
        }
        Throwable r = this.r.r();
        int i = na1.a;
        throw r;
    }
}
