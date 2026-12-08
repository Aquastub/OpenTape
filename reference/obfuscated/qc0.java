package defpackage;

import java.io.IOException;
import java.util.ArrayDeque;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class qc0 {
    public final int a;
    public final jc0 b;
    public long c;
    public long d;
    public long e;
    public long f;
    public final ArrayDeque g;
    public boolean h;
    public final oc0 i;
    public final nc0 j;
    public final pc0 k;
    public final pc0 l;
    public int m;
    public IOException n;

    public qc0(int i, jc0 jc0Var, boolean z, boolean z2, hb0 hb0Var) {
        jc0Var.getClass();
        this.a = i;
        this.b = jc0Var;
        this.f = jc0Var.F.a();
        ArrayDeque arrayDeque = new ArrayDeque();
        this.g = arrayDeque;
        this.i = new oc0(this, jc0Var.E.a(), z2);
        this.j = new nc0(this, z);
        this.k = new pc0(this);
        this.l = new pc0(this);
        if (hb0Var == null) {
            if (g()) {
                return;
            }
            t0.o("remotely-initiated streams should have headers");
            throw null;
        }
        if (g()) {
            t0.o("locally-initiated streams shouldn't have headers yet");
            throw null;
        }
        arrayDeque.add(hb0Var);
    }

    public final void a() {
        boolean z;
        boolean h;
        byte[] bArr = cl1.a;
        synchronized (this) {
            try {
                oc0 oc0Var = this.i;
                if (!oc0Var.q && oc0Var.t) {
                    nc0 nc0Var = this.j;
                    if (!nc0Var.p) {
                        if (nc0Var.r) {
                        }
                    }
                    z = true;
                    h = h();
                }
                z = false;
                h = h();
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z) {
            c(9, null);
        } else {
            if (h) {
                return;
            }
            this.b.j(this.a);
        }
    }

    public final void b() {
        nc0 nc0Var = this.j;
        if (nc0Var.r) {
            b20.l("stream closed");
            return;
        }
        if (nc0Var.p) {
            b20.l("stream finished");
            return;
        }
        int i = this.m;
        if (i != 0) {
            IOException iOException = this.n;
            if (iOException != null) {
                throw iOException;
            }
            if (i == 0) {
                throw null;
            }
            throw new hb1(i);
        }
    }

    public final void c(int i, IOException iOException) {
        if (i == 0) {
            throw null;
        }
        if (d(i, iOException)) {
            jc0 jc0Var = this.b;
            jc0Var.getClass();
            jc0Var.L.q(this.a, i);
        }
    }

    public final boolean d(int i, IOException iOException) {
        byte[] bArr = cl1.a;
        synchronized (this) {
            if (this.m != 0) {
                return false;
            }
            this.m = i;
            this.n = iOException;
            notifyAll();
            if (this.i.q) {
                if (this.j.p) {
                    return false;
                }
            }
            this.b.j(this.a);
            return true;
        }
    }

    public final void e(int i) {
        if (i == 0) {
            throw null;
        }
        if (d(i, null)) {
            this.b.q(this.a, i);
        }
    }

    public final nc0 f() {
        synchronized (this) {
            if (!this.h && !g()) {
                throw new IllegalStateException("reply before requesting the sink");
            }
        }
        return this.j;
    }

    public final boolean g() {
        boolean z = (this.a & 1) == 1;
        this.b.getClass();
        return true == z;
    }

    public final synchronized boolean h() {
        try {
            if (this.m != 0) {
                return false;
            }
            oc0 oc0Var = this.i;
            if (!oc0Var.q) {
                if (oc0Var.t) {
                }
                return true;
            }
            nc0 nc0Var = this.j;
            if (nc0Var.p || nc0Var.r) {
                if (this.h) {
                    return false;
                }
            }
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f A[Catch: all -> 0x0014, TryCatch #0 {all -> 0x0014, blocks: (B:4:0x0006, B:8:0x000e, B:10:0x001f, B:11:0x0023, B:19:0x0016), top: B:3:0x0006 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void i(defpackage.hb0 r3, boolean r4) {
        /*
            r2 = this;
            r3.getClass()
            byte[] r0 = defpackage.cl1.a
            monitor-enter(r2)
            boolean r0 = r2.h     // Catch: java.lang.Throwable -> L14
            r1 = 1
            if (r0 == 0) goto L16
            if (r4 != 0) goto Le
            goto L16
        Le:
            oc0 r3 = r2.i     // Catch: java.lang.Throwable -> L14
            r3.getClass()     // Catch: java.lang.Throwable -> L14
            goto L1d
        L14:
            r3 = move-exception
            goto L35
        L16:
            r2.h = r1     // Catch: java.lang.Throwable -> L14
            java.util.ArrayDeque r0 = r2.g     // Catch: java.lang.Throwable -> L14
            r0.add(r3)     // Catch: java.lang.Throwable -> L14
        L1d:
            if (r4 == 0) goto L23
            oc0 r3 = r2.i     // Catch: java.lang.Throwable -> L14
            r3.q = r1     // Catch: java.lang.Throwable -> L14
        L23:
            boolean r3 = r2.h()     // Catch: java.lang.Throwable -> L14
            r2.notifyAll()     // Catch: java.lang.Throwable -> L14
            monitor-exit(r2)
            if (r3 != 0) goto L34
            jc0 r3 = r2.b
            int r2 = r2.a
            r3.j(r2)
        L34:
            return
        L35:
            monitor-exit(r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.qc0.i(hb0, boolean):void");
    }
}
