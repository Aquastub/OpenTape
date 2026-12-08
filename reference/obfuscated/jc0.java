package defpackage;

import java.io.Closeable;
import java.io.IOException;
import java.net.Socket;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class jc0 implements Closeable {
    public static final g81 O;
    public long A;
    public long B;
    public long C;
    public long D;
    public final g81 E;
    public g81 F;
    public long G;
    public long H;
    public long I;
    public long J;
    public final Socket K;
    public final rc0 L;
    public final ec0 M;
    public final LinkedHashSet N;
    public final bc0 p;
    public final LinkedHashMap q = new LinkedHashMap();
    public final String r;
    public int s;
    public int t;
    public boolean u;
    public final ke1 v;
    public final je1 w;
    public final je1 x;
    public final je1 y;
    public final wa z;

    static {
        g81 g81Var = new g81();
        g81Var.b(7, 65535);
        g81Var.b(5, 16384);
        O = g81Var;
    }

    public jc0(d8 d8Var) {
        this.p = (bc0) d8Var.f;
        String str = (String) d8Var.c;
        if (str == null) {
            ef0.J0("connectionName");
            throw null;
        }
        this.r = str;
        this.t = 3;
        ke1 ke1Var = (ke1) d8Var.a;
        this.v = ke1Var;
        this.w = ke1Var.e();
        this.x = ke1Var.e();
        this.y = ke1Var.e();
        this.z = wa.A;
        g81 g81Var = new g81();
        g81Var.b(7, 16777216);
        this.E = g81Var;
        this.F = O;
        this.J = r0.a();
        Socket socket = (Socket) d8Var.b;
        if (socket == null) {
            ef0.J0("socket");
            throw null;
        }
        this.K = socket;
        c01 c01Var = (c01) d8Var.e;
        if (c01Var == null) {
            ef0.J0("sink");
            throw null;
        }
        this.L = new rc0(c01Var);
        d01 d01Var = (d01) d8Var.d;
        if (d01Var == null) {
            ef0.J0("source");
            throw null;
        }
        this.M = new ec0(this, new mc0(d01Var));
        this.N = new LinkedHashSet();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        g(1, 9, null);
    }

    public final void flush() {
        this.L.flush();
    }

    public final void g(int i, int i2, IOException iOException) {
        int i3;
        Object[] objArr = null;
        if (i == 0) {
            throw null;
        }
        if (i2 == 0) {
            throw null;
        }
        byte[] bArr = cl1.a;
        try {
            k(i);
        } catch (IOException unused) {
        }
        synchronized (this) {
            if (!this.q.isEmpty()) {
                objArr = this.q.values().toArray(new qc0[0]);
                this.q.clear();
            }
        }
        qc0[] qc0VarArr = (qc0[]) objArr;
        if (qc0VarArr != null) {
            for (qc0 qc0Var : qc0VarArr) {
                try {
                    qc0Var.c(i2, iOException);
                } catch (IOException unused2) {
                }
            }
        }
        try {
            this.L.close();
        } catch (IOException unused3) {
        }
        try {
            this.K.close();
        } catch (IOException unused4) {
        }
        this.w.e();
        this.x.e();
        this.y.e();
    }

    public final synchronized qc0 i(int i) {
        return (qc0) this.q.get(Integer.valueOf(i));
    }

    public final synchronized qc0 j(int i) {
        qc0 qc0Var;
        qc0Var = (qc0) this.q.remove(Integer.valueOf(i));
        notifyAll();
        return qc0Var;
    }

    public final void k(int i) {
        if (i == 0) {
            throw null;
        }
        synchronized (this.L) {
            synchronized (this) {
                if (this.u) {
                    return;
                }
                this.u = true;
                this.L.k(cl1.a, this.s, i);
            }
        }
    }

    public final synchronized void m(long j) {
        long j2 = this.G + j;
        this.G = j2;
        long j3 = j2 - this.H;
        if (j3 >= this.E.a() / 2) {
            w(0, j3);
            this.H += j3;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0035, code lost:
    
        r2 = java.lang.Math.min((int) java.lang.Math.min(r12, r6 - r4), r8.L.r);
        r6 = r2;
        r8.I += r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p(int r9, boolean r10, defpackage.bd r11, long r12) {
        /*
            r8 = this;
            r0 = 0
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            r3 = 0
            if (r2 != 0) goto Ld
            rc0 r8 = r8.L
            r8.i(r10, r9, r11, r3)
            return
        Ld:
            int r2 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r2 <= 0) goto L68
            monitor-enter(r8)
        L12:
            long r4 = r8.I     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            long r6 = r8.J     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            int r2 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r2 < 0) goto L34
            java.util.LinkedHashMap r2 = r8.q     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            java.lang.Integer r4 = java.lang.Integer.valueOf(r9)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            boolean r2 = r2.containsKey(r4)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            if (r2 == 0) goto L2c
            r8.wait()     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            goto L12
        L2a:
            r9 = move-exception
            goto L66
        L2c:
            java.io.IOException r9 = new java.io.IOException     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            java.lang.String r10 = "stream closed"
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
            throw r9     // Catch: java.lang.Throwable -> L2a java.lang.InterruptedException -> L59
        L34:
            long r6 = r6 - r4
            long r4 = java.lang.Math.min(r12, r6)     // Catch: java.lang.Throwable -> L2a
            int r2 = (int) r4     // Catch: java.lang.Throwable -> L2a
            rc0 r4 = r8.L     // Catch: java.lang.Throwable -> L2a
            int r4 = r4.r     // Catch: java.lang.Throwable -> L2a
            int r2 = java.lang.Math.min(r2, r4)     // Catch: java.lang.Throwable -> L2a
            long r4 = r8.I     // Catch: java.lang.Throwable -> L2a
            long r6 = (long) r2     // Catch: java.lang.Throwable -> L2a
            long r4 = r4 + r6
            r8.I = r4     // Catch: java.lang.Throwable -> L2a
            monitor-exit(r8)
            long r12 = r12 - r6
            rc0 r4 = r8.L
            if (r10 == 0) goto L54
            int r5 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r5 != 0) goto L54
            r5 = 1
            goto L55
        L54:
            r5 = r3
        L55:
            r4.i(r5, r9, r11, r2)
            goto Ld
        L59:
            java.lang.Thread r9 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L2a
            r9.interrupt()     // Catch: java.lang.Throwable -> L2a
            java.io.InterruptedIOException r9 = new java.io.InterruptedIOException     // Catch: java.lang.Throwable -> L2a
            r9.<init>()     // Catch: java.lang.Throwable -> L2a
            throw r9     // Catch: java.lang.Throwable -> L2a
        L66:
            monitor-exit(r8)
            throw r9
        L68:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jc0.p(int, boolean, bd, long):void");
    }

    public final void q(int i, int i2) {
        if (i2 == 0) {
            throw null;
        }
        this.w.c(new dc0(this.r + '[' + i + "] writeSynReset", this, i, i2, 2), 0L);
    }

    public final void w(int i, long j) {
        this.w.c(new ic0(this.r + '[' + i + "] windowUpdate", this, i, j), 0L);
    }
}
