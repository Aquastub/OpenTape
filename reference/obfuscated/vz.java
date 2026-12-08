package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class vz implements ca1 {
    public final ca1 p;
    public final long q;
    public long r;
    public boolean s;
    public boolean t;
    public boolean u;
    public final /* synthetic */ wz v;

    public vz(wz wzVar, ca1 ca1Var, long j) {
        ca1Var.getClass();
        this.v = wzVar;
        this.p = ca1Var;
        this.q = j;
        this.s = true;
        if (j == 0) {
            i(null);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        if (this.u) {
            return;
        }
        this.u = true;
        try {
            g();
            i(null);
        } catch (IOException e) {
            throw i(e);
        }
    }

    public final void g() {
        this.p.close();
    }

    public final IOException i(IOException iOException) {
        if (this.t) {
            return iOException;
        }
        this.t = true;
        if (iOException == null && this.s) {
            this.s = false;
        }
        return this.v.a(true, false, iOException);
    }

    @Override // defpackage.ca1, defpackage.p91
    public final sf1 o() {
        return this.p.o();
    }

    @Override // defpackage.ca1
    public final long s0(long j, bd bdVar) {
        bdVar.getClass();
        if (this.u) {
            t0.o("closed");
            return 0L;
        }
        try {
            long s0 = this.p.s0(8192L, bdVar);
            if (this.s) {
                this.s = false;
            }
            if (s0 == -1) {
                i(null);
                return -1L;
            }
            long j2 = this.r + s0;
            long j3 = this.q;
            if (j3 == -1 || j2 <= j3) {
                this.r = j2;
                if (j2 == j3) {
                    i(null);
                }
                return s0;
            }
            throw new ProtocolException("expected " + j3 + " bytes but received " + j2);
        } catch (IOException e) {
            throw i(e);
        }
    }

    public final String toString() {
        return vz.class.getSimpleName() + '(' + this.p + ')';
    }
}
