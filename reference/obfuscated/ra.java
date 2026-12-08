package defpackage;

import java.io.IOException;
import java.io.OutputStream;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ra implements p91 {
    public final /* synthetic */ int p;
    public final Object q;
    public final Object r;

    public /* synthetic */ ra(int i, Object obj, Object obj2) {
        this.p = i;
        this.q = obj;
        this.r = obj2;
    }

    @Override // defpackage.p91
    public final void P(long j, bd bdVar) {
        long j2;
        int i = this.p;
        Object obj = this.q;
        Object obj2 = this.r;
        switch (i) {
            case 0:
                vs.C(bdVar.q, 0L, j);
                for (long j3 = j; j3 > 0; j3 -= j2) {
                    f61 f61Var = bdVar.p;
                    f61Var.getClass();
                    j2 = 0;
                    while (true) {
                        if (j2 < 65536) {
                            j2 += f61Var.c - f61Var.b;
                            if (j2 >= j3) {
                                j2 = j3;
                            } else {
                                f61Var = f61Var.f;
                                f61Var.getClass();
                            }
                        }
                    }
                    x91 x91Var = (x91) obj;
                    ra raVar = (ra) obj2;
                    x91Var.h();
                    try {
                        raVar.P(j2, bdVar);
                        if (x91Var.i()) {
                            throw x91Var.k(null);
                        }
                    } catch (IOException e) {
                        if (!x91Var.i()) {
                            throw e;
                        }
                        throw x91Var.k(e);
                    } finally {
                        x91Var.i();
                    }
                }
                return;
            default:
                vs.C(bdVar.q, 0L, j);
                long j4 = j;
                while (j4 > 0) {
                    ((sf1) obj2).f();
                    f61 f61Var2 = bdVar.p;
                    f61Var2.getClass();
                    int min = (int) Math.min(j4, f61Var2.c - f61Var2.b);
                    ((OutputStream) obj).write(f61Var2.a, f61Var2.b, min);
                    int i2 = f61Var2.b + min;
                    f61Var2.b = i2;
                    long j5 = min;
                    j4 -= j5;
                    bdVar.q -= j5;
                    if (i2 == f61Var2.c) {
                        bdVar.p = f61Var2.a();
                        h61.a(f61Var2);
                    }
                }
                return;
        }
    }

    @Override // defpackage.p91, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        int i = this.p;
        Object obj = this.q;
        switch (i) {
            case 0:
                x91 x91Var = (x91) obj;
                ra raVar = (ra) this.r;
                x91Var.h();
                try {
                    raVar.close();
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
                ((OutputStream) obj).close();
                return;
        }
    }

    @Override // defpackage.p91, java.io.Flushable
    public final void flush() {
        int i = this.p;
        Object obj = this.q;
        switch (i) {
            case 0:
                x91 x91Var = (x91) obj;
                ra raVar = (ra) this.r;
                x91Var.h();
                try {
                    raVar.flush();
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
                ((OutputStream) obj).flush();
                return;
        }
    }

    @Override // defpackage.p91
    public final sf1 o() {
        switch (this.p) {
            case 0:
                return (x91) this.q;
            default:
                return (sf1) this.r;
        }
    }

    public final String toString() {
        switch (this.p) {
            case 0:
                return "AsyncTimeout.sink(" + ((ra) this.r) + ')';
            default:
                return "sink(" + ((OutputStream) this.q) + ')';
        }
    }
}
