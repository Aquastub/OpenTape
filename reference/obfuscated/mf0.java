package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class mf0 extends ig0 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater u = AtomicIntegerFieldUpdater.newUpdater(mf0.class, "_invoked$volatile");
    private volatile /* synthetic */ int _invoked$volatile;
    public final gg0 t;

    public mf0(gg0 gg0Var) {
        this.t = gg0Var;
    }

    @Override // defpackage.ig0
    public final boolean j() {
        return true;
    }

    @Override // defpackage.ig0
    public final void k(Throwable th) {
        if (u.compareAndSet(this, 0, 1)) {
            this.t.invoke(th);
        }
    }
}
