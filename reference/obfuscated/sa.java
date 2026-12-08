package defpackage;

import java.io.IOException;
import java.io.InputStream;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class sa implements ca1 {
    public final /* synthetic */ int p;
    public final Object q;
    public final Object r;

    public /* synthetic */ sa(int i, Object obj, Object obj2) {
        this.p = i;
        this.q = obj;
        this.r = obj2;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        int i = this.p;
        Object obj = this.q;
        switch (i) {
            case 0:
                x91 x91Var = (x91) obj;
                sa saVar = (sa) this.r;
                x91Var.h();
                try {
                    saVar.close();
                    if (x91Var.i()) {
                        throw x91Var.k(null);
                    }
                    return;
                } catch (IOException e) {
                    if (!x91Var.i()) {
                        throw e;
                    }
                    throw x91Var.k(e);
                } finally {
                    x91Var.i();
                }
            default:
                ((InputStream) obj).close();
                return;
        }
    }

    @Override // defpackage.ca1, defpackage.p91
    public final sf1 o() {
        switch (this.p) {
            case 0:
                return (x91) this.q;
            default:
                return (sf1) this.r;
        }
    }

    @Override // defpackage.ca1
    public final long s0(long j, bd bdVar) {
        int i = this.p;
        Object obj = this.q;
        Object obj2 = this.r;
        bdVar.getClass();
        switch (i) {
            case 0:
                x91 x91Var = (x91) obj;
                sa saVar = (sa) obj2;
                x91Var.h();
                try {
                    long s0 = saVar.s0(8192L, bdVar);
                    if (x91Var.i()) {
                        throw x91Var.k(null);
                    }
                    return s0;
                } catch (IOException e) {
                    if (x91Var.i()) {
                        throw x91Var.k(e);
                    }
                    throw e;
                } finally {
                    x91Var.i();
                }
            default:
                try {
                    ((sf1) obj2).f();
                    f61 A = bdVar.A(1);
                    int read = ((InputStream) obj).read(A.a, A.c, (int) Math.min(8192L, 8192 - A.c));
                    if (read == -1) {
                        if (A.b == A.c) {
                            bdVar.p = A.a();
                            h61.a(A);
                        }
                        return -1L;
                    }
                    A.c += read;
                    long j2 = read;
                    bdVar.q += j2;
                    return j2;
                } catch (AssertionError e2) {
                    if (qd.u(e2)) {
                        throw new IOException(e2);
                    }
                    throw e2;
                }
        }
    }

    public final String toString() {
        switch (this.p) {
            case 0:
                return "AsyncTimeout.source(" + ((sa) this.r) + ')';
            default:
                return "source(" + ((InputStream) this.q) + ')';
        }
    }
}
