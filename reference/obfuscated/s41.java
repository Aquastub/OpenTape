package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class s41 implements rn, wo {
    public static final AtomicReferenceFieldUpdater q = AtomicReferenceFieldUpdater.newUpdater(s41.class, Object.class, "result");
    public final rn p;
    private volatile Object result;

    public s41(rn rnVar) {
        vo voVar = vo.q;
        this.p = rnVar;
        this.result = voVar;
    }

    public final Object b() {
        Object obj = this.result;
        vo voVar = vo.q;
        if (obj == voVar) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = q;
            vo voVar2 = vo.p;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, voVar, voVar2)) {
                if (atomicReferenceFieldUpdater.get(this) != voVar) {
                    obj = this.result;
                }
            }
            return vo.p;
        }
        if (obj == vo.r) {
            return vo.p;
        }
        if (obj instanceof l31) {
            throw ((l31) obj).p;
        }
        return obj;
    }

    @Override // defpackage.wo
    public final wo getCallerFrame() {
        rn rnVar = this.p;
        if (rnVar instanceof wo) {
            return (wo) rnVar;
        }
        return null;
    }

    @Override // defpackage.rn
    public final jo getContext() {
        return this.p.getContext();
    }

    @Override // defpackage.rn
    public final void resumeWith(Object obj) {
        while (true) {
            Object obj2 = this.result;
            vo voVar = vo.q;
            if (obj2 == voVar) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = q;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, voVar, obj)) {
                    if (atomicReferenceFieldUpdater.get(this) != voVar) {
                        break;
                    }
                }
                return;
            }
            vo voVar2 = vo.p;
            if (obj2 != voVar2) {
                t0.o("Already resumed");
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = q;
            vo voVar3 = vo.r;
            while (!atomicReferenceFieldUpdater2.compareAndSet(this, voVar2, voVar3)) {
                if (atomicReferenceFieldUpdater2.get(this) != voVar2) {
                    break;
                }
            }
            this.p.resumeWith(obj);
            return;
        }
    }

    public final String toString() {
        return "SafeContinuation for " + this.p;
    }
}
