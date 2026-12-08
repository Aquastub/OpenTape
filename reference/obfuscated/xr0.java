package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlinx.coroutines.sync.Mutex;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class xr0 extends p61 implements Mutex {
    public static final /* synthetic */ AtomicReferenceFieldUpdater g = AtomicReferenceFieldUpdater.newUpdater(xr0.class, Object.class, "owner$volatile");
    private volatile /* synthetic */ Object owner$volatile = ef0.d;

    public final boolean c() {
        return Math.max(p61.f.get(this), 0) == 0;
    }

    public final Object d(rn rnVar) {
        boolean e = e();
        ak1 ak1Var = ak1.a;
        if (!e) {
            tf B = us1.B(oi1.D(rnVar));
            try {
                a(new wr0(this, B));
                Object q = B.q();
                vo voVar = vo.p;
                if (q != voVar) {
                    q = ak1Var;
                }
                if (q == voVar) {
                    return q;
                }
            } catch (Throwable th) {
                B.y();
                throw th;
            }
        }
        return ak1Var;
    }

    public final boolean e() {
        int i;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = p61.f;
            int i2 = atomicIntegerFieldUpdater.get(this);
            if (i2 > 1) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i > 1) {
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 1));
            } else {
                if (i2 <= 0) {
                    return false;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i2, i2 - 1)) {
                    g.set(this, null);
                    return true;
                }
            }
        }
    }

    public final void f(Object obj) {
        while (c()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            my myVar = ef0.d;
            if (obj2 != myVar) {
                if (obj2 != obj && obj != null) {
                    te0.k("This mutex is locked by ", obj2, ", but ", obj, " is expected");
                    return;
                }
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, myVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                b();
                return;
            }
        }
        t0.o("This mutex is not locked");
    }

    public final String toString() {
        return "Mutex@" + vs.J(this) + "[isLocked=" + c() + ",owner=" + g.get(this) + ']';
    }
}
