package defpackage;

import com.google.protobuf.DescriptorProtos;
import com.sun.jna.Function;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class rc0 implements Closeable {
    public static final Logger u = Logger.getLogger(zb0.class.getName());
    public final md p;
    public final bd q;
    public int r;
    public boolean s;
    public final qb0 t;

    public rc0(c01 c01Var) {
        c01Var.getClass();
        this.p = c01Var;
        bd bdVar = new bd();
        this.q = bdVar;
        this.r = 16384;
        this.t = new qb0(bdVar);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final synchronized void close() {
        this.s = true;
        this.p.close();
    }

    public final synchronized void flush() {
        if (this.s) {
            throw new IOException("closed");
        }
        this.p.flush();
    }

    public final synchronized void g(g81 g81Var) {
        try {
            g81Var.getClass();
            if (this.s) {
                throw new IOException("closed");
            }
            int i = this.r;
            int i2 = g81Var.a;
            if ((i2 & 32) != 0) {
                i = g81Var.b[5];
            }
            this.r = i;
            if (((i2 & 2) != 0 ? g81Var.b[1] : -1) != -1) {
                qb0 qb0Var = this.t;
                int i3 = (i2 & 2) != 0 ? g81Var.b[1] : -1;
                qb0Var.getClass();
                int min = Math.min(i3, 16384);
                int i4 = qb0Var.d;
                if (i4 != min) {
                    if (min < i4) {
                        qb0Var.b = Math.min(qb0Var.b, min);
                    }
                    qb0Var.c = true;
                    qb0Var.d = min;
                    int i5 = qb0Var.h;
                    if (min < i5) {
                        if (min == 0) {
                            eb0[] eb0VarArr = qb0Var.e;
                            na.f0(eb0VarArr, null, 0, eb0VarArr.length);
                            qb0Var.f = qb0Var.e.length - 1;
                            qb0Var.g = 0;
                            qb0Var.h = 0;
                        } else {
                            qb0Var.a(i5 - min);
                        }
                    }
                }
            }
            j(0, 0, 4, 1);
            this.p.flush();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void i(boolean z, int i, bd bdVar, int i2) {
        if (this.s) {
            throw new IOException("closed");
        }
        j(i, i2, 0, z ? 1 : 0);
        if (i2 > 0) {
            md mdVar = this.p;
            bdVar.getClass();
            mdVar.P(i2, bdVar);
        }
    }

    public final void j(int i, int i2, int i3, int i4) {
        Level level = Level.FINE;
        Logger logger = u;
        if (logger.isLoggable(level)) {
            logger.fine(zb0.a(false, i, i2, i3, i4));
        }
        if (i2 > this.r) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.r + ": " + i2).toString());
        }
        if ((Integer.MIN_VALUE & i) != 0) {
            t0.h(ev.m(i, "reserved bit set: "));
            return;
        }
        byte[] bArr = cl1.a;
        md mdVar = this.p;
        mdVar.getClass();
        mdVar.writeByte((i2 >>> 16) & Function.USE_VARARGS);
        mdVar.writeByte((i2 >>> 8) & Function.USE_VARARGS);
        mdVar.writeByte(i2 & Function.USE_VARARGS);
        mdVar.writeByte(i3 & Function.USE_VARARGS);
        mdVar.writeByte(i4 & Function.USE_VARARGS);
        mdVar.writeInt(i & DescriptorProtos.Edition.EDITION_MAX_VALUE);
    }

    public final synchronized void k(byte[] bArr, int i, int i2) {
        if (i2 == 0) {
            throw null;
        }
        if (this.s) {
            throw new IOException("closed");
        }
        if (fo.A(i2) == -1) {
            throw new IllegalArgumentException("errorCode.httpCode == -1");
        }
        j(0, bArr.length + 8, 7, 0);
        this.p.writeInt(i);
        this.p.writeInt(fo.A(i2));
        if (bArr.length != 0) {
            this.p.write(bArr);
        }
        this.p.flush();
    }

    public final synchronized void m(boolean z, int i, ArrayList arrayList) {
        if (this.s) {
            throw new IOException("closed");
        }
        this.t.d(arrayList);
        long j = this.q.q;
        long min = Math.min(this.r, j);
        int i2 = j == min ? 4 : 0;
        if (z) {
            i2 |= 1;
        }
        j(i, (int) min, 1, i2);
        this.p.P(min, this.q);
        if (j > min) {
            long j2 = j - min;
            while (j2 > 0) {
                long min2 = Math.min(this.r, j2);
                j2 -= min2;
                j(i, (int) min2, 9, j2 == 0 ? 4 : 0);
                this.p.P(min2, this.q);
            }
        }
    }

    public final synchronized void p(int i, int i2, boolean z) {
        if (this.s) {
            throw new IOException("closed");
        }
        j(0, 8, 6, z ? 1 : 0);
        this.p.writeInt(i);
        this.p.writeInt(i2);
        this.p.flush();
    }

    public final synchronized void q(int i, int i2) {
        if (i2 == 0) {
            throw null;
        }
        if (this.s) {
            throw new IOException("closed");
        }
        if (fo.A(i2) == -1) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        j(i, 4, 3, 0);
        this.p.writeInt(fo.A(i2));
        this.p.flush();
    }

    public final synchronized void w(int i, long j) {
        if (this.s) {
            throw new IOException("closed");
        }
        if (j == 0 || j > 2147483647L) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
        }
        j(i, 4, 8, 0);
        this.p.writeInt((int) j);
        this.p.flush();
    }
}
