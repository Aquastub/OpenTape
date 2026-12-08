package defpackage;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ub0 extends sb0 {
    public final tc0 s;
    public long t;
    public boolean u;
    public final /* synthetic */ yb0 v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ub0(yb0 yb0Var, tc0 tc0Var) {
        super(yb0Var);
        tc0Var.getClass();
        this.v = yb0Var;
        this.s = tc0Var;
        this.t = -1L;
        this.u = true;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        boolean z;
        if (this.q) {
            return;
        }
        if (this.u) {
            byte[] bArr = cl1.a;
            TimeUnit.MILLISECONDS.getClass();
            try {
                z = cl1.s(this, 100);
            } catch (IOException unused) {
                z = false;
            }
            if (!z) {
                this.v.b.k();
                g();
            }
        }
        this.q = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x0074, code lost:
    
        if (r9.u == false) goto L25;
     */
    @Override // defpackage.sb0, defpackage.ca1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long s0(long r10, defpackage.bd r12) {
        /*
            r9 = this;
            yb0 r10 = r9.v
            nd r11 = r10.c
            r12.getClass()
            boolean r0 = r9.q
            r1 = 0
            if (r0 != 0) goto Lc4
            boolean r0 = r9.u
            r3 = -1
            if (r0 != 0) goto L14
            goto L76
        L14:
            long r5 = r9.t
            int r0 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r0 == 0) goto L1e
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 != 0) goto L77
        L1e:
            java.lang.String r0 = "expected chunk size and optional extensions but was \""
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 == 0) goto L27
            r11.N()
        L27:
            long r5 = r11.K0()     // Catch: java.lang.NumberFormatException -> Lb9
            r9.t = r5     // Catch: java.lang.NumberFormatException -> Lb9
            java.lang.String r11 = r11.N()     // Catch: java.lang.NumberFormatException -> Lb9
            java.lang.CharSequence r11 = defpackage.nb1.R0(r11)     // Catch: java.lang.NumberFormatException -> Lb9
            java.lang.String r11 = r11.toString()     // Catch: java.lang.NumberFormatException -> Lb9
            long r5 = r9.t     // Catch: java.lang.NumberFormatException -> Lb9
            int r5 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r5 < 0) goto L9d
            int r5 = r11.length()     // Catch: java.lang.NumberFormatException -> Lb9
            r6 = 0
            if (r5 <= 0) goto L4e
            java.lang.String r5 = ";"
            boolean r5 = defpackage.vb1.r0(r11, r5, r6)     // Catch: java.lang.NumberFormatException -> Lb9
            if (r5 == 0) goto L9d
        L4e:
            long r7 = r9.t
            int r11 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r11 != 0) goto L72
            r9.u = r6
            lh r11 = r10.f
            hb0 r11 = r11.f()
            r10.g = r11
            zt0 r11 = r10.a
            r11.getClass()
            wa r11 = r11.y
            hb0 r0 = r10.g
            r0.getClass()
            tc0 r1 = r9.s
            defpackage.sc0.b(r11, r1, r0)
            r9.g()
        L72:
            boolean r11 = r9.u
            if (r11 != 0) goto L77
        L76:
            return r3
        L77:
            long r0 = r9.t
            r5 = 8192(0x2000, double:4.0474E-320)
            long r0 = java.lang.Math.min(r5, r0)
            long r11 = super.s0(r0, r12)
            int r0 = (r11 > r3 ? 1 : (r11 == r3 ? 0 : -1))
            if (r0 == 0) goto L8d
            long r0 = r9.t
            long r0 = r0 - r11
            r9.t = r0
            return r11
        L8d:
            k01 r10 = r10.b
            r10.k()
            java.net.ProtocolException r10 = new java.net.ProtocolException
            java.lang.String r11 = "unexpected end of stream"
            r10.<init>(r11)
            r9.g()
            throw r10
        L9d:
            java.net.ProtocolException r10 = new java.net.ProtocolException     // Catch: java.lang.NumberFormatException -> Lb9
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.NumberFormatException -> Lb9
            r12.<init>(r0)     // Catch: java.lang.NumberFormatException -> Lb9
            long r0 = r9.t     // Catch: java.lang.NumberFormatException -> Lb9
            r12.append(r0)     // Catch: java.lang.NumberFormatException -> Lb9
            r12.append(r11)     // Catch: java.lang.NumberFormatException -> Lb9
            r9 = 34
            r12.append(r9)     // Catch: java.lang.NumberFormatException -> Lb9
            java.lang.String r9 = r12.toString()     // Catch: java.lang.NumberFormatException -> Lb9
            r10.<init>(r9)     // Catch: java.lang.NumberFormatException -> Lb9
            throw r10     // Catch: java.lang.NumberFormatException -> Lb9
        Lb9:
            r9 = move-exception
            java.net.ProtocolException r10 = new java.net.ProtocolException
            java.lang.String r9 = r9.getMessage()
            r10.<init>(r9)
            throw r10
        Lc4:
            java.lang.String r9 = "closed"
            defpackage.t0.o(r9)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ub0.s0(long, bd):long");
    }
}
