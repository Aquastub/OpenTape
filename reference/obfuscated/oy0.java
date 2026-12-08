package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class oy0 extends k implements py0, mg {
    public final jd s;

    public oy0(jo joVar, jd jdVar) {
        super(joVar, true);
        this.s = jdVar;
    }

    @Override // defpackage.s61
    public final Object b(Object obj) {
        return this.s.b(obj);
    }

    @Override // defpackage.k
    public final void b0(Throwable th, boolean z) {
        if (this.s.j(th, false) || z) {
            return;
        }
        vs.P(this.r, th);
    }

    @Override // defpackage.k
    public final void c0(Object obj) {
        this.s.e(null);
    }

    @Override // defpackage.s61
    public final Object d(rn rnVar, Object obj) {
        return this.s.d(rnVar, obj);
    }

    @Override // defpackage.s61
    public final boolean e(Throwable th) {
        return this.s.j(th, false);
    }

    public final void e0(fl0 fl0Var) {
        jd jdVar = this.s;
        jdVar.getClass();
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = jd.y;
        while (!atomicReferenceFieldUpdater.compareAndSet(jdVar, null, fl0Var)) {
            if (atomicReferenceFieldUpdater.get(jdVar) != null) {
                while (true) {
                    Object obj = atomicReferenceFieldUpdater.get(jdVar);
                    my myVar = ld.q;
                    if (obj != myVar) {
                        if (obj == ld.r) {
                            t0.o("Another handler was already registered and successfully invoked");
                            return;
                        } else {
                            te0.j(obj, "Another handler is already registered: ");
                            return;
                        }
                    }
                    my myVar2 = ld.r;
                    while (!atomicReferenceFieldUpdater.compareAndSet(jdVar, myVar, myVar2)) {
                        if (atomicReferenceFieldUpdater.get(jdVar) != myVar) {
                            break;
                        }
                    }
                    fl0Var.invoke(jdVar.q());
                    return;
                }
            }
        }
    }

    @Override // defpackage.pg0, defpackage.dg0, defpackage.mg
    public final void g(CancellationException cancellationException) {
        if (isCancelled()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new eg0(v(), null, this);
        }
        t(cancellationException);
    }

    @Override // defpackage.mg
    public final Object h(tj tjVar) {
        jd jdVar = this.s;
        jdVar.getClass();
        return jd.C(jdVar, tjVar);
    }

    @Override // defpackage.mg
    public final ed iterator() {
        jd jdVar = this.s;
        jdVar.getClass();
        return new ed(jdVar);
    }

    @Override // defpackage.mg
    public final y4 l() {
        return this.s.l();
    }

    @Override // defpackage.mg
    public final Object m() {
        return this.s.m();
    }

    @Override // defpackage.pg0
    public final void t(CancellationException cancellationException) {
        this.s.j(cancellationException, true);
        s(cancellationException);
    }
}
