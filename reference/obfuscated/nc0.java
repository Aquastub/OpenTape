package defpackage;

import java.io.InterruptedIOException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class nc0 implements p91 {
    public final boolean p;
    public final bd q = new bd();
    public boolean r;
    public final /* synthetic */ qc0 s;

    public nc0(qc0 qc0Var, boolean z) {
        this.s = qc0Var;
        this.p = z;
    }

    @Override // defpackage.p91
    public final void P(long j, bd bdVar) {
        byte[] bArr = cl1.a;
        bd bdVar2 = this.q;
        bdVar2.P(j, bdVar);
        while (bdVar2.q >= 16384) {
            g(false);
        }
    }

    @Override // defpackage.p91, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        boolean z;
        qc0 qc0Var = this.s;
        byte[] bArr = cl1.a;
        synchronized (qc0Var) {
            if (this.r) {
                return;
            }
            synchronized (qc0Var) {
                z = qc0Var.m == 0;
            }
            qc0 qc0Var2 = this.s;
            if (!qc0Var2.j.p) {
                if (this.q.q > 0) {
                    while (this.q.q > 0) {
                        g(true);
                    }
                } else if (z) {
                    qc0Var2.b.p(qc0Var2.a, true, null, 0L);
                }
            }
            synchronized (this.s) {
                this.r = true;
            }
            this.s.b.flush();
            this.s.a();
        }
    }

    @Override // defpackage.p91, java.io.Flushable
    public final void flush() {
        qc0 qc0Var = this.s;
        byte[] bArr = cl1.a;
        synchronized (qc0Var) {
            qc0Var.b();
        }
        while (this.q.q > 0) {
            g(false);
            this.s.b.flush();
        }
    }

    /* JADX WARN: Finally extract failed */
    public final void g(boolean z) {
        long min;
        boolean z2;
        qc0 qc0Var = this.s;
        synchronized (qc0Var) {
            qc0Var.l.h();
            while (qc0Var.e >= qc0Var.f && !this.p && !this.r) {
                try {
                    synchronized (qc0Var) {
                        int i = qc0Var.m;
                        if (i != 0) {
                            break;
                        }
                        try {
                            qc0Var.wait();
                        } catch (InterruptedException unused) {
                            Thread.currentThread().interrupt();
                            throw new InterruptedIOException();
                        }
                    }
                } catch (Throwable th) {
                    qc0Var.l.k();
                    throw th;
                }
            }
            qc0Var.l.k();
            qc0Var.b();
            min = Math.min(qc0Var.f - qc0Var.e, this.q.q);
            qc0Var.e += min;
            z2 = z && min == this.q.q;
        }
        this.s.l.h();
        try {
            qc0 qc0Var2 = this.s;
            qc0Var2.b.p(qc0Var2.a, z2, this.q, min);
        } finally {
            this.s.l.k();
        }
    }

    @Override // defpackage.p91
    public final sf1 o() {
        return this.s.l;
    }
}
