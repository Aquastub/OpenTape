package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ck0 extends lo implements nu {
    public static final /* synthetic */ AtomicIntegerFieldUpdater v = AtomicIntegerFieldUpdater.newUpdater(ck0.class, "runningWorkers$volatile");
    public final /* synthetic */ nu q;
    public final lo r;
    private volatile /* synthetic */ int runningWorkers$volatile;
    public final int s;
    public final yl0 t;
    public final Object u;

    /* JADX WARN: Multi-variable type inference failed */
    public ck0(lo loVar, int i) {
        nu nuVar = loVar instanceof nu ? (nu) loVar : null;
        this.q = nuVar == null ? gt.a : nuVar;
        this.r = loVar;
        this.s = i;
        this.t = new yl0();
        this.u = new Object();
    }

    @Override // defpackage.lo
    public final void G(jo joVar, Runnable runnable) {
        Runnable Y;
        this.t.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = v;
        if (atomicIntegerFieldUpdater.get(this) >= this.s || !b0() || (Y = Y()) == null) {
            return;
        }
        try {
            ef0.y0(this.r, this, new k2(9, this, Y));
        } catch (Throwable th) {
            atomicIntegerFieldUpdater.decrementAndGet(this);
            throw th;
        }
    }

    @Override // defpackage.lo
    public final void L(jo joVar, Runnable runnable) {
        Runnable Y;
        this.t.a(runnable);
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = v;
        if (atomicIntegerFieldUpdater.get(this) >= this.s || !b0() || (Y = Y()) == null) {
            return;
        }
        try {
            this.r.L(this, new k2(9, this, Y));
        } catch (Throwable th) {
            atomicIntegerFieldUpdater.decrementAndGet(this);
            throw th;
        }
    }

    public final Runnable Y() {
        while (true) {
            Runnable runnable = (Runnable) this.t.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.u) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = v;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.t.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }

    public final boolean b0() {
        synchronized (this.u) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = v;
            if (atomicIntegerFieldUpdater.get(this) >= this.s) {
                return false;
            }
            atomicIntegerFieldUpdater.incrementAndGet(this);
            return true;
        }
    }

    @Override // defpackage.nu
    public final void m(long j, tf tfVar) {
        this.q.m(j, tfVar);
    }

    @Override // defpackage.lo
    public final String toString() {
        return this.r + ".limitedParallelism(" + this.s + ')';
    }

    @Override // defpackage.nu
    public final gw w(long j, Runnable runnable, jo joVar) {
        return this.q.w(j, runnable, joVar);
    }
}
