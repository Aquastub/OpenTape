package defpackage;

import java.io.IOException;
import java.net.ProtocolException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class uz implements p91 {
    public final p91 p;
    public final long q;
    public boolean r;
    public long s;
    public boolean t;
    public final /* synthetic */ wz u;

    public uz(wz wzVar, p91 p91Var, long j) {
        p91Var.getClass();
        this.u = wzVar;
        this.p = p91Var;
        this.q = j;
    }

    @Override // defpackage.p91
    public final void P(long j, bd bdVar) {
        if (this.t) {
            t0.o("closed");
            return;
        }
        long j2 = this.q;
        if (j2 == -1 || this.s + j <= j2) {
            try {
                this.p.P(j, bdVar);
                this.s += j;
                return;
            } catch (IOException e) {
                throw i(e);
            }
        }
        throw new ProtocolException("expected " + j2 + " bytes but received " + (this.s + j));
    }

    @Override // defpackage.p91, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.t) {
            return;
        }
        this.t = true;
        long j = this.q;
        if (j != -1 && this.s != j) {
            throw new ProtocolException("unexpected end of stream");
        }
        try {
            g();
            i(null);
        } catch (IOException e) {
            throw i(e);
        }
    }

    @Override // defpackage.p91, java.io.Flushable
    public final void flush() {
        try {
            j();
        } catch (IOException e) {
            throw i(e);
        }
    }

    public final void g() {
        this.p.close();
    }

    public final IOException i(IOException iOException) {
        if (this.r) {
            return iOException;
        }
        this.r = true;
        return this.u.a(false, true, iOException);
    }

    public final void j() {
        this.p.flush();
    }

    @Override // defpackage.p91
    public final sf1 o() {
        return this.p.o();
    }

    public final String toString() {
        return uz.class.getSimpleName() + '(' + this.p + ')';
    }
}
