package defpackage;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class vs0 extends l implements dg0 {
    public static final vs0 p = new vs0(wa.v);

    @Override // defpackage.dg0
    public final boolean isActive() {
        return true;
    }

    @Override // defpackage.dg0
    public final boolean isCancelled() {
        return false;
    }

    @Override // defpackage.dg0
    public final gw j(boolean z, boolean z2, gg0 gg0Var) {
        return ws0.p;
    }

    @Override // defpackage.dg0
    public final CancellationException k() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // defpackage.dg0
    public final Object p(sn snVar) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // defpackage.dg0
    public final jh q(pg0 pg0Var) {
        return ws0.p;
    }

    @Override // defpackage.dg0
    public final boolean start() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // defpackage.dg0
    public final gw y(o80 o80Var) {
        return ws0.p;
    }

    @Override // defpackage.dg0, defpackage.mg
    public final void g(CancellationException cancellationException) {
    }
}
