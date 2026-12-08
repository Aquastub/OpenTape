package defpackage;

import com.sun.jna.Function;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class d01 implements nd {
    public final ca1 p;
    public final bd q;
    public boolean r;

    public d01(ca1 ca1Var) {
        ca1Var.getClass();
        this.p = ca1Var;
        this.q = new bd();
    }

    @Override // defpackage.nd
    public final String C(long j) {
        if (j < 0) {
            t0.g(j, "limit < 0: ");
            return null;
        }
        long j2 = j == Long.MAX_VALUE ? Long.MAX_VALUE : j + 1;
        long i = i(0L, j2, (byte) 10);
        bd bdVar = this.q;
        if (i != -1) {
            return b.a(i, bdVar);
        }
        if (j2 < Long.MAX_VALUE && k(j2) && bdVar.k(j2 - 1) == 13 && k(j2 + 1) && bdVar.k(j2) == 10) {
            return b.a(j2, bdVar);
        }
        bd bdVar2 = new bd();
        bdVar.i(bdVar2, 0L, Math.min(32L, bdVar.q));
        throw new EOFException("\\n not found: limit=" + Math.min(bdVar.q, j) + " content=" + bdVar2.Z(bdVar2.q).g() + (char) 8230);
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0031, code lost:
    
        if (r0 == 0) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0034, code lost:
    
        defpackage.oi1.p(16);
        defpackage.oi1.p(16);
        r0 = java.lang.Integer.toString(r2, 16);
        r0.getClass();
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x004e, code lost:
    
        throw new java.lang.NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x".concat(r0));
     */
    @Override // defpackage.nd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long K0() {
        /*
            r6 = this;
            r0 = 1
            r6.V(r0)
            r0 = 0
        L6:
            int r1 = r0 + 1
            long r2 = (long) r1
            boolean r2 = r6.k(r2)
            bd r3 = r6.q
            if (r2 == 0) goto L4f
            long r4 = (long) r0
            byte r2 = r3.k(r4)
            r4 = 48
            if (r2 < r4) goto L1e
            r4 = 57
            if (r2 <= r4) goto L2f
        L1e:
            r4 = 97
            if (r2 < r4) goto L26
            r4 = 102(0x66, float:1.43E-43)
            if (r2 <= r4) goto L2f
        L26:
            r4 = 65
            if (r2 < r4) goto L31
            r4 = 70
            if (r2 <= r4) goto L2f
            goto L31
        L2f:
            r0 = r1
            goto L6
        L31:
            if (r0 == 0) goto L34
            goto L4f
        L34:
            java.lang.NumberFormatException r6 = new java.lang.NumberFormatException
            r0 = 16
            defpackage.oi1.p(r0)
            defpackage.oi1.p(r0)
            java.lang.String r0 = java.lang.Integer.toString(r2, r0)
            r0.getClass()
            java.lang.String r1 = "Expected leading [0-9a-fA-F] character but was 0x"
            java.lang.String r0 = r1.concat(r0)
            r6.<init>(r0)
            throw r6
        L4f:
            long r0 = r3.K0()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.d01.K0():long");
    }

    @Override // defpackage.nd
    public final InputStream L0() {
        return new ad(this, 1);
    }

    @Override // defpackage.nd
    public final String N() {
        return C(Long.MAX_VALUE);
    }

    @Override // defpackage.nd
    public final void V(long j) {
        if (!k(j)) {
            throw new EOFException();
        }
    }

    @Override // defpackage.nd
    public final xd Z(long j) {
        V(j);
        return this.q.Z(j);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel
    public final void close() {
        if (this.r) {
            return;
        }
        this.r = true;
        this.p.close();
        bd bdVar = this.q;
        bdVar.skip(bdVar.q);
    }

    public final boolean g() {
        if (this.r) {
            t0.o("closed");
            return false;
        }
        bd bdVar = this.q;
        return bdVar.j() && this.p.s0(8192L, bdVar) == -1;
    }

    @Override // defpackage.nd
    public final byte[] h0() {
        ca1 ca1Var = this.p;
        bd bdVar = this.q;
        bdVar.L(ca1Var);
        return bdVar.p(bdVar.q);
    }

    public final long i(long j, long j2, byte b) {
        if (this.r) {
            t0.o("closed");
            return 0L;
        }
        if (0 > j2) {
            t0.g(j2, "fromIndex=0 toIndex=");
            return 0L;
        }
        long j3 = 0;
        while (j3 < j2) {
            bd bdVar = this.q;
            long j4 = j2;
            byte b2 = b;
            long m = bdVar.m(j3, j4, b2);
            if (m == -1) {
                long j5 = bdVar.q;
                if (j5 >= j4 || this.p.s0(8192L, bdVar) == -1) {
                    break;
                }
                j3 = Math.max(j3, j5);
                j2 = j4;
                b = b2;
            } else {
                return m;
            }
        }
        return -1L;
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return !this.r;
    }

    public final int j() {
        V(4L);
        int readInt = this.q.readInt();
        return ((readInt & Function.USE_VARARGS) << 24) | (((-16777216) & readInt) >>> 24) | ((16711680 & readInt) >>> 8) | ((65280 & readInt) << 8);
    }

    public final boolean k(long j) {
        bd bdVar;
        if (j < 0) {
            t0.g(j, "byteCount < 0: ");
            return false;
        }
        if (this.r) {
            t0.o("closed");
            return false;
        }
        do {
            bdVar = this.q;
            if (bdVar.q >= j) {
                return true;
            }
        } while (this.p.s0(8192L, bdVar) != -1);
        return false;
    }

    @Override // defpackage.ca1, defpackage.p91
    public final sf1 o() {
        return this.p.o();
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        bd bdVar = this.q;
        if (bdVar.q == 0 && this.p.s0(8192L, bdVar) == -1) {
            return -1;
        }
        return bdVar.read(byteBuffer);
    }

    @Override // defpackage.nd
    public final byte readByte() {
        V(1L);
        return this.q.readByte();
    }

    @Override // defpackage.nd
    public final int readInt() {
        V(4L);
        return this.q.readInt();
    }

    @Override // defpackage.nd
    public final short readShort() {
        V(2L);
        return this.q.readShort();
    }

    @Override // defpackage.ca1
    public final long s0(long j, bd bdVar) {
        bdVar.getClass();
        if (j < 0) {
            t0.g(j, "byteCount < 0: ");
            return 0L;
        }
        if (this.r) {
            t0.o("closed");
            return 0L;
        }
        bd bdVar2 = this.q;
        if (bdVar2.q == 0 && this.p.s0(8192L, bdVar2) == -1) {
            return -1L;
        }
        return bdVar2.s0(Math.min(j, bdVar2.q), bdVar);
    }

    @Override // defpackage.nd
    public final void skip(long j) {
        if (this.r) {
            t0.o("closed");
            return;
        }
        while (j > 0) {
            bd bdVar = this.q;
            if (bdVar.q == 0 && this.p.s0(8192L, bdVar) == -1) {
                throw new EOFException();
            }
            long min = Math.min(j, bdVar.q);
            bdVar.skip(min);
            j -= min;
        }
    }

    public final String toString() {
        return "buffer(" + this.p + ')';
    }
}
