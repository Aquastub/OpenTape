package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class oc0 implements ca1 {
    public final long p;
    public boolean q;
    public final bd r = new bd();
    public final bd s = new bd();
    public boolean t;
    public final /* synthetic */ qc0 u;

    public oc0(qc0 qc0Var, long j, boolean z) {
        this.u = qc0Var;
        this.p = j;
        this.q = z;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        long j;
        qc0 qc0Var = this.u;
        synchronized (qc0Var) {
            this.t = true;
            bd bdVar = this.s;
            j = bdVar.q;
            bdVar.skip(j);
            qc0Var.notifyAll();
        }
        if (j > 0) {
            qc0 qc0Var2 = this.u;
            byte[] bArr = cl1.a;
            qc0Var2.b.m(j);
        }
        this.u.a();
    }

    @Override // defpackage.ca1, defpackage.p91
    public final sf1 o() {
        return this.u.k;
    }

    @Override // defpackage.ca1
    public final long s0(long j, bd bdVar) {
        int i;
        Throwable th;
        boolean z;
        long j2;
        bdVar.getClass();
        do {
            qc0 qc0Var = this.u;
            synchronized (qc0Var) {
                qc0Var.k.h();
                try {
                    synchronized (qc0Var) {
                        i = qc0Var.m;
                    }
                } catch (Throwable th2) {
                    qc0Var.k.k();
                    throw th2;
                }
            }
            th = null;
            if (i != 0 && !this.q) {
                Throwable th3 = qc0Var.n;
                if (th3 == null) {
                    synchronized (qc0Var) {
                        int i2 = qc0Var.m;
                        if (i2 == 0) {
                            throw null;
                        }
                        th3 = new hb1(i2);
                    }
                }
                th = th3;
            }
            if (this.t) {
                throw new IOException("stream closed");
            }
            bd bdVar2 = this.s;
            long j3 = bdVar2.q;
            z = false;
            if (j3 > 0) {
                j2 = bdVar2.s0(Math.min(8192L, j3), bdVar);
                long j4 = qc0Var.c + j2;
                qc0Var.c = j4;
                long j5 = j4 - qc0Var.d;
                if (th == null && j5 >= qc0Var.b.E.a() / 2) {
                    qc0Var.b.w(qc0Var.a, j5);
                    qc0Var.d = qc0Var.c;
                }
            } else {
                if (!this.q && th == null) {
                    try {
                        qc0Var.wait();
                        z = true;
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                }
                j2 = -1;
            }
            qc0Var.k.k();
        } while (z);
        if (j2 != -1) {
            return j2;
        }
        if (th == null) {
            return -1L;
        }
        throw th;
    }
}
