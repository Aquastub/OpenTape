package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class n0 extends sc {
    public final AtomicReferenceFieldUpdater o;
    public final AtomicReferenceFieldUpdater p;
    public final AtomicReferenceFieldUpdater q;
    public final AtomicReferenceFieldUpdater r;
    public final AtomicReferenceFieldUpdater s;

    public n0(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.o = atomicReferenceFieldUpdater;
        this.p = atomicReferenceFieldUpdater2;
        this.q = atomicReferenceFieldUpdater3;
        this.r = atomicReferenceFieldUpdater4;
        this.s = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.sc
    public final void R(p0 p0Var, p0 p0Var2) {
        this.p.lazySet(p0Var, p0Var2);
    }

    @Override // defpackage.sc
    public final void S(p0 p0Var, Thread thread) {
        this.o.lazySet(p0Var, thread);
    }

    @Override // defpackage.sc
    public final boolean l(q0 q0Var, m0 m0Var, m0 m0Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.r;
            if (atomicReferenceFieldUpdater.compareAndSet(q0Var, m0Var, m0Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(q0Var) == m0Var);
        return false;
    }

    @Override // defpackage.sc
    public final boolean m(q0 q0Var, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.s;
            if (atomicReferenceFieldUpdater.compareAndSet(q0Var, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(q0Var) == obj);
        return false;
    }

    @Override // defpackage.sc
    public final boolean n(q0 q0Var, p0 p0Var, p0 p0Var2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.q;
            if (atomicReferenceFieldUpdater.compareAndSet(q0Var, p0Var, p0Var2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(q0Var) == p0Var);
        return false;
    }
}
