package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class yl0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater a = AtomicReferenceFieldUpdater.newUpdater(yl0.class, Object.class, "_cur$volatile");
    private volatile /* synthetic */ Object _cur$volatile = new am0(8, false);

    public final boolean a(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            am0 am0Var = (am0) atomicReferenceFieldUpdater.get(this);
            int a2 = am0Var.a(runnable);
            if (a2 == 0) {
                return true;
            }
            if (a2 == 1) {
                am0 c = am0Var.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, am0Var, c) && atomicReferenceFieldUpdater.get(this) == am0Var) {
                }
            } else if (a2 == 2) {
                return false;
            }
        }
    }

    public final void b() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            am0 am0Var = (am0) atomicReferenceFieldUpdater.get(this);
            if (am0Var.b()) {
                return;
            }
            am0 c = am0Var.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, am0Var, c) && atomicReferenceFieldUpdater.get(this) == am0Var) {
            }
        }
    }

    public final int c() {
        am0 am0Var = (am0) a.get(this);
        am0Var.getClass();
        long j = am0.f.get(am0Var);
        return 1073741823 & (((int) ((j & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j)));
    }

    public final Object d() {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = a;
            am0 am0Var = (am0) atomicReferenceFieldUpdater.get(this);
            Object d = am0Var.d();
            if (d != am0.g) {
                return d;
            }
            am0 c = am0Var.c();
            while (!atomicReferenceFieldUpdater.compareAndSet(this, am0Var, c) && atomicReferenceFieldUpdater.get(this) == am0Var) {
            }
        }
    }
}
