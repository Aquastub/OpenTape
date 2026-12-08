package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class au extends a00 {
    public static final au r;
    public to q;

    static {
        int i = me1.c;
        int i2 = me1.d;
        long j = me1.e;
        String str = me1.a;
        au auVar = new au();
        auVar.q = new to(i, i2, j, str);
        r = auVar;
    }

    @Override // defpackage.lo
    public final void G(jo joVar, Runnable runnable) {
        to.j(this.q, runnable, 6);
    }

    @Override // defpackage.lo
    public final void L(jo joVar, Runnable runnable) {
        to.j(this.q, runnable, 2);
    }

    @Override // defpackage.a00
    public final Executor Y() {
        return this.q;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new UnsupportedOperationException("Dispatchers.Default cannot be closed");
    }

    @Override // defpackage.lo
    public final String toString() {
        return "Dispatchers.Default";
    }
}
