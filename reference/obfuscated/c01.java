package defpackage;

import java.nio.ByteBuffer;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class c01 implements md {
    public final p91 p;
    public final bd q;
    public boolean r;

    public c01(p91 p91Var) {
        p91Var.getClass();
        this.p = p91Var;
        this.q = new bd();
    }

    @Override // defpackage.md
    public final md F(String str) {
        str.getClass();
        if (this.r) {
            t0.o("closed");
            return null;
        }
        this.q.c0(str);
        g();
        return this;
    }

    @Override // defpackage.md
    public final md I(xd xdVar) {
        xdVar.getClass();
        if (this.r) {
            t0.o("closed");
            return null;
        }
        xdVar.n(this.q, xdVar.e());
        g();
        return this;
    }

    @Override // defpackage.p91
    public final void P(long j, bd bdVar) {
        bdVar.getClass();
        if (this.r) {
            t0.o("closed");
        } else {
            this.q.P(j, bdVar);
            g();
        }
    }

    @Override // defpackage.p91, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        p91 p91Var = this.p;
        if (this.r) {
            return;
        }
        try {
            bd bdVar = this.q;
            long j = bdVar.q;
            if (j > 0) {
                p91Var.P(j, bdVar);
            }
            th = null;
        } catch (Throwable th) {
            th = th;
        }
        try {
            p91Var.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.r = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // defpackage.md, defpackage.p91, java.io.Flushable
    public final void flush() {
        if (this.r) {
            t0.o("closed");
            return;
        }
        bd bdVar = this.q;
        long j = bdVar.q;
        p91 p91Var = this.p;
        if (j > 0) {
            p91Var.P(j, bdVar);
        }
        p91Var.flush();
    }

    public final md g() {
        if (this.r) {
            t0.o("closed");
            return null;
        }
        bd bdVar = this.q;
        long j = bdVar.q;
        if (j == 0) {
            j = 0;
        } else {
            f61 f61Var = bdVar.p;
            f61Var.getClass();
            f61 f61Var2 = f61Var.g;
            f61Var2.getClass();
            if (f61Var2.c < 8192 && f61Var2.e) {
                j -= r6 - f61Var2.b;
            }
        }
        if (j > 0) {
            this.p.P(j, bdVar);
        }
        return this;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.r;
    }

    @Override // defpackage.md
    public final md m0(int i, byte[] bArr) {
        bArr.getClass();
        if (this.r) {
            t0.o("closed");
            return null;
        }
        this.q.G(i, bArr);
        g();
        return this;
    }

    @Override // defpackage.p91
    public final sf1 o() {
        return this.p.o();
    }

    public final String toString() {
        return "buffer(" + this.p + ')';
    }

    @Override // defpackage.md
    public final md u0(long j) {
        if (this.r) {
            t0.o("closed");
            return null;
        }
        this.q.T(j);
        g();
        return this;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        if (this.r) {
            t0.o("closed");
            return 0;
        }
        int write = this.q.write(byteBuffer);
        g();
        return write;
    }

    @Override // defpackage.md
    public final md writeByte(int i) {
        if (this.r) {
            t0.o("closed");
            return null;
        }
        this.q.O(i);
        g();
        return this;
    }

    @Override // defpackage.md
    public final md writeInt(int i) {
        if (this.r) {
            t0.o("closed");
            return null;
        }
        this.q.Y(i);
        g();
        return this;
    }

    @Override // defpackage.md
    public final md writeShort(int i) {
        if (this.r) {
            t0.o("closed");
            return null;
        }
        this.q.b0(i);
        g();
        return this;
    }

    @Override // defpackage.md
    public final md write(byte[] bArr) {
        if (!this.r) {
            this.q.G(bArr.length, bArr);
            g();
            return this;
        }
        t0.o("closed");
        return null;
    }
}
