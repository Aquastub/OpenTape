package defpackage;

import com.sun.jna.Function;
import java.io.EOFException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class bd implements nd, md, Cloneable, ByteChannel {
    public f61 p;
    public long q;

    public final f61 A(int i) {
        if (i < 1 || i > 8192) {
            t0.k("unexpected capacity");
            return null;
        }
        f61 f61Var = this.p;
        if (f61Var == null) {
            f61 b = h61.b();
            this.p = b;
            b.g = b;
            b.f = b;
            return b;
        }
        f61 f61Var2 = f61Var.g;
        f61Var2.getClass();
        if (f61Var2.c + i <= 8192 && f61Var2.e) {
            return f61Var2;
        }
        f61 b2 = h61.b();
        f61Var2.b(b2);
        return b2;
    }

    @Override // defpackage.nd
    public final String C(long j) {
        if (j < 0) {
            t0.g(j, "limit < 0: ");
            return null;
        }
        long j2 = j != Long.MAX_VALUE ? j + 1 : Long.MAX_VALUE;
        long m = m(0L, j2, (byte) 10);
        if (m != -1) {
            return b.a(m, this);
        }
        if (j2 < this.q && k(j2 - 1) == 13 && k(j2) == 10) {
            return b.a(j2, this);
        }
        bd bdVar = new bd();
        i(bdVar, 0L, Math.min(32L, this.q));
        throw new EOFException("\\n not found: limit=" + Math.min(this.q, j) + " content=" + bdVar.Z(bdVar.q).g() + (char) 8230);
    }

    @Override // defpackage.md
    public final /* bridge */ /* synthetic */ md F(String str) {
        c0(str);
        return this;
    }

    public final void G(int i, byte[] bArr) {
        bArr.getClass();
        long j = i;
        vs.C(bArr.length, 0L, j);
        int i2 = 0;
        while (i2 < i) {
            f61 A = A(1);
            int min = Math.min(i - i2, 8192 - A.c);
            int i3 = i2 + min;
            na.d0(bArr, A.c, A.a, i2, i3);
            A.c += min;
            i2 = i3;
        }
        this.q += j;
    }

    @Override // defpackage.md
    public final md I(xd xdVar) {
        xdVar.getClass();
        xdVar.n(this, xdVar.e());
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a6 A[EDGE_INSN: B:40:0x00a6->B:37:0x00a6 BREAK  A[LOOP:0: B:4:0x000c->B:39:?], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009e  */
    @Override // defpackage.nd
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long K0() {
        /*
            r15 = this;
            long r0 = r15.q
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 == 0) goto Lad
            r0 = 0
            r1 = r0
            r6 = r1
            r4 = r2
        Lc:
            f61 r7 = r15.p
            r7.getClass()
            byte[] r8 = r7.a
            int r9 = r7.b
            int r10 = r7.c
        L17:
            if (r9 >= r10) goto L92
            r11 = r8[r9]
            r12 = 48
            if (r11 < r12) goto L26
            r12 = 57
            if (r11 > r12) goto L26
            int r12 = r11 + (-48)
            goto L3b
        L26:
            r12 = 97
            if (r11 < r12) goto L31
            r12 = 102(0x66, float:1.43E-43)
            if (r11 > r12) goto L31
            int r12 = r11 + (-87)
            goto L3b
        L31:
            r12 = 65
            if (r11 < r12) goto L6a
            r12 = 70
            if (r11 > r12) goto L6a
            int r12 = r11 + (-55)
        L3b:
            r13 = -1152921504606846976(0xf000000000000000, double:-3.105036184601418E231)
            long r13 = r13 & r4
            int r13 = (r13 > r2 ? 1 : (r13 == r2 ? 0 : -1))
            if (r13 != 0) goto L4b
            r11 = 4
            long r4 = r4 << r11
            long r11 = (long) r12
            long r4 = r4 | r11
            int r9 = r9 + 1
            int r1 = r1 + 1
            goto L17
        L4b:
            bd r15 = new bd
            r15.<init>()
            r15.T(r4)
            r15.O(r11)
            java.lang.NumberFormatException r0 = new java.lang.NumberFormatException
            long r1 = r15.q
            java.nio.charset.Charset r3 = defpackage.gh.a
            java.lang.String r15 = r15.w(r1, r3)
            java.lang.String r1 = "Number too large: "
            java.lang.String r15 = r1.concat(r15)
            r0.<init>(r15)
            throw r0
        L6a:
            r6 = 1
            if (r1 == 0) goto L6e
            goto L92
        L6e:
            java.lang.NumberFormatException r15 = new java.lang.NumberFormatException
            char[] r1 = defpackage.sc.a
            int r2 = r11 >> 4
            r2 = r2 & 15
            char r2 = r1[r2]
            r3 = r11 & 15
            char r1 = r1[r3]
            r3 = 2
            char[] r3 = new char[r3]
            r3[r0] = r2
            r3[r6] = r1
            java.lang.String r0 = new java.lang.String
            r0.<init>(r3)
            java.lang.String r1 = "Expected leading [0-9a-fA-F] character but was 0x"
            java.lang.String r0 = r1.concat(r0)
            r15.<init>(r0)
            throw r15
        L92:
            if (r9 != r10) goto L9e
            f61 r8 = r7.a()
            r15.p = r8
            defpackage.h61.a(r7)
            goto La0
        L9e:
            r7.b = r9
        La0:
            if (r6 != 0) goto La6
            f61 r7 = r15.p
            if (r7 != 0) goto Lc
        La6:
            long r2 = r15.q
            long r0 = (long) r1
            long r2 = r2 - r0
            r15.q = r2
            return r4
        Lad:
            java.io.EOFException r15 = new java.io.EOFException
            r15.<init>()
            throw r15
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bd.K0():long");
    }

    public final void L(ca1 ca1Var) {
        ca1Var.getClass();
        while (ca1Var.s0(8192L, this) != -1) {
        }
    }

    @Override // defpackage.nd
    public final InputStream L0() {
        return new ad(this, 0);
    }

    @Override // defpackage.nd
    public final String N() {
        return C(Long.MAX_VALUE);
    }

    public final void O(int i) {
        f61 A = A(1);
        byte[] bArr = A.a;
        int i2 = A.c;
        A.c = i2 + 1;
        bArr[i2] = (byte) i;
        this.q++;
    }

    @Override // defpackage.p91
    public final void P(long j, bd bdVar) {
        f61 b;
        bdVar.getClass();
        if (bdVar == this) {
            t0.k("source == this");
            return;
        }
        vs.C(bdVar.q, 0L, j);
        while (j > 0) {
            f61 f61Var = bdVar.p;
            f61Var.getClass();
            int i = f61Var.c;
            f61 f61Var2 = bdVar.p;
            f61Var2.getClass();
            long j2 = i - f61Var2.b;
            int i2 = 0;
            if (j < j2) {
                f61 f61Var3 = this.p;
                f61 f61Var4 = f61Var3 != null ? f61Var3.g : null;
                if (f61Var4 != null && f61Var4.e) {
                    if ((f61Var4.c + j) - (f61Var4.d ? 0 : f61Var4.b) <= 8192) {
                        f61 f61Var5 = bdVar.p;
                        f61Var5.getClass();
                        f61Var5.d(f61Var4, (int) j);
                        bdVar.q -= j;
                        this.q += j;
                        return;
                    }
                }
                f61 f61Var6 = bdVar.p;
                f61Var6.getClass();
                int i3 = (int) j;
                if (i3 <= 0 || i3 > f61Var6.c - f61Var6.b) {
                    t0.k("byteCount out of range");
                    return;
                }
                if (i3 >= 1024) {
                    b = f61Var6.c();
                } else {
                    b = h61.b();
                    byte[] bArr = f61Var6.a;
                    byte[] bArr2 = b.a;
                    int i4 = f61Var6.b;
                    na.d0(bArr, 0, bArr2, i4, i4 + i3);
                }
                b.c = b.b + i3;
                f61Var6.b += i3;
                f61 f61Var7 = f61Var6.g;
                f61Var7.getClass();
                f61Var7.b(b);
                bdVar.p = b;
            }
            f61 f61Var8 = bdVar.p;
            f61Var8.getClass();
            long j3 = f61Var8.c - f61Var8.b;
            bdVar.p = f61Var8.a();
            f61 f61Var9 = this.p;
            if (f61Var9 == null) {
                this.p = f61Var8;
                f61Var8.g = f61Var8;
                f61Var8.f = f61Var8;
            } else {
                f61 f61Var10 = f61Var9.g;
                f61Var10.getClass();
                f61Var10.b(f61Var8);
                f61 f61Var11 = f61Var8.g;
                if (f61Var11 == f61Var8) {
                    t0.o("cannot compact");
                    return;
                }
                f61Var11.getClass();
                if (f61Var11.e) {
                    int i5 = f61Var8.c - f61Var8.b;
                    f61 f61Var12 = f61Var8.g;
                    f61Var12.getClass();
                    int i6 = 8192 - f61Var12.c;
                    f61 f61Var13 = f61Var8.g;
                    f61Var13.getClass();
                    if (!f61Var13.d) {
                        f61 f61Var14 = f61Var8.g;
                        f61Var14.getClass();
                        i2 = f61Var14.b;
                    }
                    if (i5 <= i6 + i2) {
                        f61 f61Var15 = f61Var8.g;
                        f61Var15.getClass();
                        f61Var8.d(f61Var15, i5);
                        f61Var8.a();
                        h61.a(f61Var8);
                    }
                }
            }
            bdVar.q -= j3;
            this.q += j3;
            j -= j3;
        }
    }

    public final void T(long j) {
        if (j == 0) {
            O(48);
            return;
        }
        long j2 = (j >>> 1) | j;
        long j3 = j2 | (j2 >>> 2);
        long j4 = j3 | (j3 >>> 4);
        long j5 = j4 | (j4 >>> 8);
        long j6 = j5 | (j5 >>> 16);
        long j7 = j6 | (j6 >>> 32);
        long j8 = j7 - ((j7 >>> 1) & 6148914691236517205L);
        long j9 = ((j8 >>> 2) & 3689348814741910323L) + (j8 & 3689348814741910323L);
        long j10 = ((j9 >>> 4) + j9) & 1085102592571150095L;
        long j11 = j10 + (j10 >>> 8);
        long j12 = j11 + (j11 >>> 16);
        int i = (int) ((((j12 & 63) + ((j12 >>> 32) & 63)) + 3) / 4);
        f61 A = A(i);
        byte[] bArr = A.a;
        int i2 = A.c;
        for (int i3 = (i2 + i) - 1; i3 >= i2; i3--) {
            bArr[i3] = b.a[(int) (15 & j)];
            j >>>= 4;
        }
        A.c += i;
        this.q += i;
    }

    @Override // defpackage.nd
    public final void V(long j) {
        if (this.q < j) {
            throw new EOFException();
        }
    }

    public final void Y(int i) {
        f61 A = A(4);
        byte[] bArr = A.a;
        int i2 = A.c;
        bArr[i2] = (byte) ((i >>> 24) & Function.USE_VARARGS);
        bArr[i2 + 1] = (byte) ((i >>> 16) & Function.USE_VARARGS);
        bArr[i2 + 2] = (byte) ((i >>> 8) & Function.USE_VARARGS);
        bArr[i2 + 3] = (byte) (i & Function.USE_VARARGS);
        A.c = i2 + 4;
        this.q += 4;
    }

    @Override // defpackage.nd
    public final xd Z(long j) {
        if (j < 0 || j > 2147483647L) {
            t0.g(j, "byteCount: ");
            return null;
        }
        if (this.q < j) {
            throw new EOFException();
        }
        if (j < 4096) {
            return new xd(p(j));
        }
        xd y = y((int) j);
        skip(j);
        return y;
    }

    public final void b0(int i) {
        f61 A = A(2);
        byte[] bArr = A.a;
        int i2 = A.c;
        bArr[i2] = (byte) ((i >>> 8) & Function.USE_VARARGS);
        bArr[i2 + 1] = (byte) (i & Function.USE_VARARGS);
        A.c = i2 + 2;
        this.q += 2;
    }

    public final void c0(String str) {
        str.getClass();
        f0(str, 0, str.length());
    }

    public final Object clone() {
        bd bdVar = new bd();
        if (this.q == 0) {
            return bdVar;
        }
        f61 f61Var = this.p;
        f61Var.getClass();
        f61 c = f61Var.c();
        bdVar.p = c;
        c.g = c;
        c.f = c;
        for (f61 f61Var2 = f61Var.f; f61Var2 != f61Var; f61Var2 = f61Var2.f) {
            f61 f61Var3 = c.g;
            f61Var3.getClass();
            f61Var2.getClass();
            f61Var3.b(f61Var2.c());
        }
        bdVar.q = this.q;
        return bdVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bd)) {
            return false;
        }
        long j = this.q;
        bd bdVar = (bd) obj;
        if (j != bdVar.q) {
            return false;
        }
        if (j == 0) {
            return true;
        }
        f61 f61Var = this.p;
        f61Var.getClass();
        f61 f61Var2 = bdVar.p;
        f61Var2.getClass();
        int i = f61Var.b;
        int i2 = f61Var2.b;
        long j2 = 0;
        while (j2 < this.q) {
            long min = Math.min(f61Var.c - i, f61Var2.c - i2);
            long j3 = 0;
            while (j3 < min) {
                int i3 = i + 1;
                int i4 = i2 + 1;
                if (f61Var.a[i] != f61Var2.a[i2]) {
                    return false;
                }
                j3++;
                i = i3;
                i2 = i4;
            }
            if (i == f61Var.c) {
                f61Var = f61Var.f;
                f61Var.getClass();
                i = f61Var.b;
            }
            if (i2 == f61Var2.c) {
                f61Var2 = f61Var2.f;
                f61Var2.getClass();
                i2 = f61Var2.b;
            }
            j2 += min;
        }
        return true;
    }

    public final void f0(String str, int i, int i2) {
        char charAt;
        str.getClass();
        if (i < 0) {
            t0.h(ev.m(i, "beginIndex < 0: "));
            return;
        }
        if (i2 < i) {
            t0.h(fo.j("endIndex < beginIndex: ", i2, i, " < "));
            return;
        }
        if (i2 > str.length()) {
            StringBuilder t = fo.t(i2, "endIndex > string.length: ", " > ");
            t.append(str.length());
            throw new IllegalArgumentException(t.toString().toString());
        }
        while (i < i2) {
            char charAt2 = str.charAt(i);
            if (charAt2 < 128) {
                f61 A = A(1);
                byte[] bArr = A.a;
                int i3 = A.c - i;
                int min = Math.min(i2, 8192 - i3);
                int i4 = i + 1;
                bArr[i + i3] = (byte) charAt2;
                while (true) {
                    i = i4;
                    if (i >= min || (charAt = str.charAt(i)) >= 128) {
                        break;
                    }
                    i4 = i + 1;
                    bArr[i + i3] = (byte) charAt;
                }
                int i5 = A.c;
                int i6 = (i3 + i) - i5;
                A.c = i5 + i6;
                this.q += i6;
            } else {
                if (charAt2 < 2048) {
                    f61 A2 = A(2);
                    byte[] bArr2 = A2.a;
                    int i7 = A2.c;
                    bArr2[i7] = (byte) ((charAt2 >> 6) | 192);
                    bArr2[i7 + 1] = (byte) ((charAt2 & '?') | 128);
                    A2.c = i7 + 2;
                    this.q += 2;
                } else if (charAt2 < 55296 || charAt2 > 57343) {
                    f61 A3 = A(3);
                    byte[] bArr3 = A3.a;
                    int i8 = A3.c;
                    bArr3[i8] = (byte) ((charAt2 >> '\f') | 224);
                    bArr3[i8 + 1] = (byte) ((63 & (charAt2 >> 6)) | 128);
                    bArr3[i8 + 2] = (byte) ((charAt2 & '?') | 128);
                    A3.c = i8 + 3;
                    this.q += 3;
                } else {
                    int i9 = i + 1;
                    char charAt3 = i9 < i2 ? str.charAt(i9) : (char) 0;
                    if (charAt2 > 56319 || 56320 > charAt3 || charAt3 >= 57344) {
                        O(63);
                        i = i9;
                    } else {
                        int i10 = (((charAt2 & 1023) << 10) | (charAt3 & 1023)) + 65536;
                        f61 A4 = A(4);
                        byte[] bArr4 = A4.a;
                        int i11 = A4.c;
                        bArr4[i11] = (byte) ((i10 >> 18) | 240);
                        bArr4[i11 + 1] = (byte) (((i10 >> 12) & 63) | 128);
                        bArr4[i11 + 2] = (byte) (((i10 >> 6) & 63) | 128);
                        bArr4[i11 + 3] = (byte) ((i10 & 63) | 128);
                        A4.c = i11 + 4;
                        this.q += 4;
                        i += 2;
                    }
                }
                i++;
            }
        }
    }

    public final void g0(int i) {
        String str;
        if (i < 128) {
            O(i);
            return;
        }
        if (i < 2048) {
            f61 A = A(2);
            byte[] bArr = A.a;
            int i2 = A.c;
            bArr[i2] = (byte) ((i >> 6) | 192);
            bArr[i2 + 1] = (byte) ((i & 63) | 128);
            A.c = i2 + 2;
            this.q += 2;
            return;
        }
        if (55296 <= i && i < 57344) {
            O(63);
            return;
        }
        if (i < 65536) {
            f61 A2 = A(3);
            byte[] bArr2 = A2.a;
            int i3 = A2.c;
            bArr2[i3] = (byte) ((i >> 12) | 224);
            bArr2[i3 + 1] = (byte) (((i >> 6) & 63) | 128);
            bArr2[i3 + 2] = (byte) ((i & 63) | 128);
            A2.c = i3 + 3;
            this.q += 3;
            return;
        }
        if (i <= 1114111) {
            f61 A3 = A(4);
            byte[] bArr3 = A3.a;
            int i4 = A3.c;
            bArr3[i4] = (byte) ((i >> 18) | 240);
            bArr3[i4 + 1] = (byte) (((i >> 12) & 63) | 128);
            bArr3[i4 + 2] = (byte) (((i >> 6) & 63) | 128);
            bArr3[i4 + 3] = (byte) ((i & 63) | 128);
            A3.c = i4 + 4;
            this.q += 4;
            return;
        }
        StringBuilder sb = new StringBuilder("Unexpected code point: 0x");
        if (i != 0) {
            char[] cArr = sc.a;
            int i5 = 0;
            char[] cArr2 = {cArr[(i >> 28) & 15], cArr[(i >> 24) & 15], cArr[(i >> 20) & 15], cArr[(i >> 16) & 15], cArr[(i >> 12) & 15], cArr[(i >> 8) & 15], cArr[(i >> 4) & 15], cArr[i & 15]};
            while (i5 < 8 && cArr2[i5] == '0') {
                i5++;
            }
            us1.k(i5, 8, 8);
            str = new String(cArr2, i5, 8 - i5);
        } else {
            str = "0";
        }
        sb.append(str);
        throw new IllegalArgumentException(sb.toString());
    }

    @Override // defpackage.nd
    public final byte[] h0() {
        return p(this.q);
    }

    public final int hashCode() {
        f61 f61Var = this.p;
        if (f61Var == null) {
            return 0;
        }
        int i = 1;
        do {
            int i2 = f61Var.c;
            for (int i3 = f61Var.b; i3 < i2; i3++) {
                i = (i * 31) + f61Var.a[i3];
            }
            f61Var = f61Var.f;
            f61Var.getClass();
        } while (f61Var != this.p);
        return i;
    }

    public final void i(bd bdVar, long j, long j2) {
        bdVar.getClass();
        long j3 = j;
        vs.C(this.q, j3, j2);
        if (j2 == 0) {
            return;
        }
        bdVar.q += j2;
        f61 f61Var = this.p;
        while (true) {
            f61Var.getClass();
            long j4 = f61Var.c - f61Var.b;
            if (j3 < j4) {
                break;
            }
            j3 -= j4;
            f61Var = f61Var.f;
        }
        long j5 = j2;
        while (j5 > 0) {
            f61Var.getClass();
            f61 c = f61Var.c();
            int i = c.b + ((int) j3);
            c.b = i;
            c.c = Math.min(i + ((int) j5), c.c);
            f61 f61Var2 = bdVar.p;
            if (f61Var2 == null) {
                c.g = c;
                c.f = c;
                bdVar.p = c;
            } else {
                f61 f61Var3 = f61Var2.g;
                f61Var3.getClass();
                f61Var3.b(c);
            }
            j5 -= c.c - c.b;
            f61Var = f61Var.f;
            j3 = 0;
        }
    }

    @Override // java.nio.channels.Channel
    public final boolean isOpen() {
        return true;
    }

    public final boolean j() {
        return this.q == 0;
    }

    public final byte k(long j) {
        vs.C(this.q, j, 1L);
        f61 f61Var = this.p;
        f61Var.getClass();
        long j2 = this.q;
        if (j2 - j < j) {
            while (j2 > j) {
                f61Var = f61Var.g;
                f61Var.getClass();
                j2 -= f61Var.c - f61Var.b;
            }
            return f61Var.a[(int) ((f61Var.b + j) - j2)];
        }
        long j3 = 0;
        while (true) {
            int i = f61Var.c;
            int i2 = f61Var.b;
            long j4 = (i - i2) + j3;
            if (j4 > j) {
                return f61Var.a[(int) ((i2 + j) - j3)];
            }
            f61Var = f61Var.f;
            f61Var.getClass();
            j3 = j4;
        }
    }

    public final long m(long j, long j2, byte b) {
        f61 f61Var;
        long j3 = 0;
        if (0 > j || j > j2) {
            StringBuilder sb = new StringBuilder("size=");
            sb.append(this.q);
            tg1.w(sb, " fromIndex=", j, " toIndex=");
            sb.append(j2);
            throw new IllegalArgumentException(sb.toString().toString());
        }
        long j4 = this.q;
        if (j2 > j4) {
            j2 = j4;
        }
        if (j == j2 || (f61Var = this.p) == null) {
            return -1L;
        }
        if (j4 - j < j) {
            while (j4 > j) {
                f61Var = f61Var.g;
                f61Var.getClass();
                j4 -= f61Var.c - f61Var.b;
            }
            while (j4 < j2) {
                byte[] bArr = f61Var.a;
                int min = (int) Math.min(f61Var.c, (f61Var.b + j2) - j4);
                for (int i = (int) ((f61Var.b + j) - j4); i < min; i++) {
                    if (bArr[i] == b) {
                        return (i - f61Var.b) + j4;
                    }
                }
                j4 += f61Var.c - f61Var.b;
                f61Var = f61Var.f;
                f61Var.getClass();
                j = j4;
            }
            return -1L;
        }
        while (true) {
            long j5 = (f61Var.c - f61Var.b) + j3;
            if (j5 > j) {
                break;
            }
            f61Var = f61Var.f;
            f61Var.getClass();
            j3 = j5;
        }
        while (j3 < j2) {
            byte[] bArr2 = f61Var.a;
            int min2 = (int) Math.min(f61Var.c, (f61Var.b + j2) - j3);
            for (int i2 = (int) ((f61Var.b + j) - j3); i2 < min2; i2++) {
                if (bArr2[i2] == b) {
                    return (i2 - f61Var.b) + j3;
                }
            }
            j3 += f61Var.c - f61Var.b;
            f61Var = f61Var.f;
            f61Var.getClass();
            j = j3;
        }
        return -1L;
    }

    @Override // defpackage.md
    public final /* bridge */ /* synthetic */ md m0(int i, byte[] bArr) {
        G(i, bArr);
        return this;
    }

    @Override // defpackage.ca1, defpackage.p91
    public final sf1 o() {
        return sf1.d;
    }

    public final byte[] p(long j) {
        if (j < 0 || j > 2147483647L) {
            t0.g(j, "byteCount: ");
            return null;
        }
        if (this.q < j) {
            throw new EOFException();
        }
        int i = (int) j;
        byte[] bArr = new byte[i];
        int i2 = 0;
        while (i2 < i) {
            int read = read(bArr, i2, i - i2);
            if (read == -1) {
                throw new EOFException();
            }
            i2 += read;
        }
        return bArr;
    }

    public final int read(byte[] bArr, int i, int i2) {
        vs.C(bArr.length, i, i2);
        f61 f61Var = this.p;
        if (f61Var == null) {
            return -1;
        }
        int min = Math.min(i2, f61Var.c - f61Var.b);
        byte[] bArr2 = f61Var.a;
        int i3 = f61Var.b;
        na.d0(bArr2, i, bArr, i3, i3 + min);
        int i4 = f61Var.b + min;
        f61Var.b = i4;
        this.q -= min;
        if (i4 == f61Var.c) {
            this.p = f61Var.a();
            h61.a(f61Var);
        }
        return min;
    }

    @Override // defpackage.nd
    public final byte readByte() {
        if (this.q == 0) {
            throw new EOFException();
        }
        f61 f61Var = this.p;
        f61Var.getClass();
        int i = f61Var.b;
        int i2 = f61Var.c;
        int i3 = i + 1;
        byte b = f61Var.a[i];
        this.q--;
        if (i3 != i2) {
            f61Var.b = i3;
            return b;
        }
        this.p = f61Var.a();
        h61.a(f61Var);
        return b;
    }

    @Override // defpackage.nd
    public final int readInt() {
        if (this.q < 4) {
            throw new EOFException();
        }
        f61 f61Var = this.p;
        f61Var.getClass();
        int i = f61Var.b;
        int i2 = f61Var.c;
        if (i2 - i < 4) {
            return (readByte() & 255) | ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8);
        }
        byte[] bArr = f61Var.a;
        int i3 = i + 3;
        int i4 = ((bArr[i + 1] & 255) << 16) | ((bArr[i] & 255) << 24) | ((bArr[i + 2] & 255) << 8);
        int i5 = i + 4;
        int i6 = (bArr[i3] & 255) | i4;
        this.q -= 4;
        if (i5 != i2) {
            f61Var.b = i5;
            return i6;
        }
        this.p = f61Var.a();
        h61.a(f61Var);
        return i6;
    }

    @Override // defpackage.nd
    public final short readShort() {
        if (this.q < 2) {
            throw new EOFException();
        }
        f61 f61Var = this.p;
        f61Var.getClass();
        int i = f61Var.b;
        int i2 = f61Var.c;
        if (i2 - i < 2) {
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = f61Var.a;
        int i3 = i + 1;
        int i4 = (bArr[i] & 255) << 8;
        int i5 = i + 2;
        int i6 = (bArr[i3] & 255) | i4;
        this.q -= 2;
        if (i5 == i2) {
            this.p = f61Var.a();
            h61.a(f61Var);
        } else {
            f61Var.b = i5;
        }
        return (short) i6;
    }

    @Override // defpackage.ca1
    public final long s0(long j, bd bdVar) {
        bdVar.getClass();
        if (j < 0) {
            t0.g(j, "byteCount < 0: ");
            return 0L;
        }
        long j2 = this.q;
        if (j2 == 0) {
            return -1L;
        }
        if (j > j2) {
            j = j2;
        }
        bdVar.P(j, this);
        return j;
    }

    @Override // defpackage.nd
    public final void skip(long j) {
        while (j > 0) {
            f61 f61Var = this.p;
            if (f61Var == null) {
                throw new EOFException();
            }
            int min = (int) Math.min(j, f61Var.c - f61Var.b);
            long j2 = min;
            this.q -= j2;
            j -= j2;
            int i = f61Var.b + min;
            f61Var.b = i;
            if (i == f61Var.c) {
                this.p = f61Var.a();
                h61.a(f61Var);
            }
        }
    }

    public final String toString() {
        long j = this.q;
        if (j <= 2147483647L) {
            return y((int) j).toString();
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + this.q).toString());
    }

    @Override // defpackage.md
    public final /* bridge */ /* synthetic */ md u0(long j) {
        T(j);
        return this;
    }

    public final String w(long j, Charset charset) {
        charset.getClass();
        if (j < 0 || j > 2147483647L) {
            t0.g(j, "byteCount: ");
            return null;
        }
        if (this.q < j) {
            throw new EOFException();
        }
        if (j == 0) {
            return "";
        }
        f61 f61Var = this.p;
        f61Var.getClass();
        int i = f61Var.b;
        if (i + j > f61Var.c) {
            return new String(p(j), charset);
        }
        int i2 = (int) j;
        String str = new String(f61Var.a, i, i2, charset);
        int i3 = f61Var.b + i2;
        f61Var.b = i3;
        this.q -= j;
        if (i3 == f61Var.c) {
            this.p = f61Var.a();
            h61.a(f61Var);
        }
        return str;
    }

    @Override // java.nio.channels.WritableByteChannel
    public final int write(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        int remaining = byteBuffer.remaining();
        int i = remaining;
        while (i > 0) {
            f61 A = A(1);
            int min = Math.min(i, 8192 - A.c);
            byteBuffer.get(A.a, A.c, min);
            i -= min;
            A.c += min;
        }
        this.q += remaining;
        return remaining;
    }

    @Override // defpackage.md
    public final /* bridge */ /* synthetic */ md writeByte(int i) {
        O(i);
        return this;
    }

    @Override // defpackage.md
    public final /* bridge */ /* synthetic */ md writeInt(int i) {
        Y(i);
        return this;
    }

    @Override // defpackage.md
    public final /* bridge */ /* synthetic */ md writeShort(int i) {
        b0(i);
        return this;
    }

    public final xd y(int i) {
        if (i == 0) {
            return xd.s;
        }
        vs.C(this.q, 0L, i);
        f61 f61Var = this.p;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            f61Var.getClass();
            int i5 = f61Var.c;
            int i6 = f61Var.b;
            if (i5 == i6) {
                t0.n("s.limit == s.pos");
                return null;
            }
            i3 += i5 - i6;
            i4++;
            f61Var = f61Var.f;
        }
        byte[][] bArr = new byte[i4][];
        int[] iArr = new int[i4 * 2];
        f61 f61Var2 = this.p;
        int i7 = 0;
        while (i2 < i) {
            f61Var2.getClass();
            bArr[i7] = f61Var2.a;
            i2 += f61Var2.c - f61Var2.b;
            iArr[i7] = Math.min(i2, i);
            iArr[i7 + i4] = f61Var2.b;
            f61Var2.d = true;
            i7++;
            f61Var2 = f61Var2.f;
        }
        return new i61(bArr, iArr);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable, java.nio.channels.Channel, defpackage.p91
    public final void close() {
    }

    @Override // defpackage.md, defpackage.p91, java.io.Flushable
    public final void flush() {
    }

    @Override // defpackage.md
    public final md write(byte[] bArr) {
        G(bArr.length, bArr);
        return this;
    }

    @Override // java.nio.channels.ReadableByteChannel
    public final int read(ByteBuffer byteBuffer) {
        byteBuffer.getClass();
        f61 f61Var = this.p;
        if (f61Var == null) {
            return -1;
        }
        int min = Math.min(byteBuffer.remaining(), f61Var.c - f61Var.b);
        byteBuffer.put(f61Var.a, f61Var.b, min);
        int i = f61Var.b + min;
        f61Var.b = i;
        this.q -= min;
        if (i == f61Var.c) {
            this.p = f61Var.a();
            h61.a(f61Var);
        }
        return min;
    }
}
