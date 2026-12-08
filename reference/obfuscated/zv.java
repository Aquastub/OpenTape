package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class zv implements Executor {
    public final lo p;

    public zv(lo loVar) {
        this.p = loVar;
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        lo loVar = this.p;
        vy vyVar = vy.p;
        if (ef0.z0(loVar, vyVar)) {
            ef0.y0(loVar, vyVar, runnable);
        } else {
            runnable.run();
        }
    }

    public final String toString() {
        return this.p.toString();
    }
}
