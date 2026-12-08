package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class r extends oi1 {
    public final AtomicReferenceFieldUpdater n;
    public final AtomicReferenceFieldUpdater o;
    public final AtomicReferenceFieldUpdater p;
    public final AtomicReferenceFieldUpdater q;
    public final AtomicReferenceFieldUpdater r;

    public r(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.n = atomicReferenceFieldUpdater;
        this.o = atomicReferenceFieldUpdater2;
        this.p = atomicReferenceFieldUpdater3;
        this.q = atomicReferenceFieldUpdater4;
        this.r = atomicReferenceFieldUpdater5;
    }

    @Override // defpackage.oi1
    public final void O(w wVar, w wVar2) {
        this.o.lazySet(wVar, wVar2);
    }

    @Override // defpackage.oi1
    public final void P(w wVar, Thread thread) {
        this.n.lazySet(wVar, thread);
    }

    @Override // defpackage.oi1
    public final boolean j(x xVar, q qVar, q qVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.q;
            if (atomicReferenceFieldUpdater.compareAndSet(xVar, qVar, qVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(xVar) == qVar);
        return false;
    }

    @Override // defpackage.oi1
    public final boolean k(x xVar, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.r;
            if (atomicReferenceFieldUpdater.compareAndSet(xVar, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(xVar) == obj);
        return false;
    }

    @Override // defpackage.oi1
    public final boolean l(x xVar, w wVar, w wVar2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.p;
            if (atomicReferenceFieldUpdater.compareAndSet(xVar, wVar, wVar2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(xVar) == wVar);
        return false;
    }
}
