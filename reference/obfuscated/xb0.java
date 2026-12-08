package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class xb0 extends sb0 {
    public boolean s;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.q) {
            return;
        }
        if (!this.s) {
            g();
        }
        this.q = true;
    }

    @Override // defpackage.sb0, defpackage.ca1
    public final long s0(long j, bd bdVar) {
        bdVar.getClass();
        if (this.q) {
            t0.o("closed");
            return 0L;
        }
        if (this.s) {
            return -1L;
        }
        long s0 = super.s0(8192L, bdVar);
        if (s0 != -1) {
            return s0;
        }
        this.s = true;
        g();
        return -1L;
    }
}
