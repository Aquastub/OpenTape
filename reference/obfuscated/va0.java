package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class va0 implements ca1 {
    public byte p;
    public final d01 q;
    public final Inflater r;
    public final wd0 s;
    public final CRC32 t;

    public va0(ca1 ca1Var) {
        ca1Var.getClass();
        d01 d01Var = new d01(ca1Var);
        this.q = d01Var;
        Inflater inflater = new Inflater(true);
        this.r = inflater;
        this.s = new wd0(d01Var, inflater);
        this.t = new CRC32();
    }

    public static void g(String str, int i, int i2) {
        if (i2 != i) {
            throw new IOException(String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i2), Integer.valueOf(i)}, 3)));
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.s.close();
    }

    public final void i(bd bdVar, long j, long j2) {
        f61 f61Var = bdVar.p;
        f61Var.getClass();
        while (true) {
            int i = f61Var.c;
            int i2 = f61Var.b;
            if (j < i - i2) {
                break;
            }
            j -= i - i2;
            f61Var = f61Var.f;
            f61Var.getClass();
        }
        while (j2 > 0) {
            int min = (int) Math.min(f61Var.c - r6, j2);
            this.t.update(f61Var.a, (int) (f61Var.b + j), min);
            j2 -= min;
            f61Var = f61Var.f;
            f61Var.getClass();
            j = 0;
        }
    }

    @Override // defpackage.ca1, defpackage.p91
    public final sf1 o() {
        return this.q.p.o();
    }

    @Override // defpackage.ca1
    public final long s0(long j, bd bdVar) {
        long j2;
        va0 va0Var = this;
        bdVar.getClass();
        byte b = va0Var.p;
        CRC32 crc32 = va0Var.t;
        d01 d01Var = va0Var.q;
        if (b == 0) {
            d01Var.V(10L);
            bd bdVar2 = d01Var.q;
            byte k = bdVar2.k(3L);
            boolean z = ((k >> 1) & 1) == 1;
            if (z) {
                va0Var.i(bdVar2, 0L, 10L);
            }
            g("ID1ID2", 8075, d01Var.readShort());
            d01Var.skip(8L);
            if (((k >> 2) & 1) == 1) {
                d01Var.V(2L);
                if (z) {
                    i(bdVar2, 0L, 2L);
                }
                short readShort = bdVar2.readShort();
                long j3 = ((short) (((readShort & 255) << 8) | ((readShort & 65280) >>> 8))) & 65535;
                d01Var.V(j3);
                if (z) {
                    i(bdVar2, 0L, j3);
                }
                d01Var.skip(j3);
            }
            if (((k >> 3) & 1) == 1) {
                long i = d01Var.i(0L, Long.MAX_VALUE, (byte) 0);
                if (i == -1) {
                    throw new EOFException();
                }
                if (z) {
                    j2 = 2;
                    i(bdVar2, 0L, i + 1);
                } else {
                    j2 = 2;
                }
                d01Var.skip(i + 1);
            } else {
                j2 = 2;
            }
            if (((k >> 4) & 1) == 1) {
                long j4 = j2;
                long i2 = d01Var.i(0L, Long.MAX_VALUE, (byte) 0);
                if (i2 == -1) {
                    throw new EOFException();
                }
                if (z) {
                    j2 = j4;
                    va0Var = this;
                    va0Var.i(bdVar2, 0L, i2 + 1);
                } else {
                    va0Var = this;
                    j2 = j4;
                }
                d01Var.skip(i2 + 1);
            } else {
                va0Var = this;
            }
            if (z) {
                d01Var.V(j2);
                short readShort2 = bdVar2.readShort();
                g("FHCRC", (short) (((readShort2 & 255) << 8) | ((readShort2 & 65280) >>> 8)), (short) crc32.getValue());
                crc32.reset();
            }
            va0Var.p = (byte) 1;
        }
        if (va0Var.p == 1) {
            long j5 = bdVar.q;
            long s0 = va0Var.s.s0(8192L, bdVar);
            if (s0 != -1) {
                va0Var.i(bdVar, j5, s0);
                return s0;
            }
            va0Var.p = (byte) 2;
        }
        if (va0Var.p == 2) {
            g("CRC", d01Var.j(), (int) crc32.getValue());
            g("ISIZE", d01Var.j(), (int) va0Var.r.getBytesWritten());
            va0Var.p = (byte) 3;
            if (!d01Var.g()) {
                b20.l("gzip finished without exhausting source");
                return 0L;
            }
        }
        return -1L;
    }
}
