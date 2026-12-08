package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class lt extends a00 implements Executor {
    public static final lt q = new lt();
    public static final lo r;

    static {
        ik1 ik1Var = ik1.q;
        int i = zd1.a;
        if (64 >= i) {
            i = 64;
        }
        r = ik1Var.T(ef0.H0("kotlinx.coroutines.io.parallelism", i, 12));
    }

    @Override // defpackage.lo
    public final void G(jo joVar, Runnable runnable) {
        r.G(joVar, runnable);
    }

    @Override // defpackage.lo
    public final void L(jo joVar, Runnable runnable) {
        r.L(joVar, runnable);
    }

    @Override // defpackage.lo
    public final lo T(int i) {
        return ik1.q.T(i);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        G(vy.p, runnable);
    }

    @Override // defpackage.lo
    public final String toString() {
        return "Dispatchers.IO";
    }

    @Override // defpackage.a00
    public final Executor Y() {
        return this;
    }
}
