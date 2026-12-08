package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.ref.Reference;
import java.net.Socket;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class h01 implements ce {
    public boolean A;
    public volatile boolean B;
    public volatile wz C;
    public volatile k01 D;
    public final zt0 p;
    public final q21 q;
    public final ux r;
    public final g01 s;
    public final AtomicBoolean t;
    public Object u;
    public yz v;
    public k01 w;
    public wz x;
    public boolean y;
    public boolean z;

    public h01(zt0 zt0Var, q21 q21Var) {
        this.p = zt0Var;
        this.q = q21Var;
        this.r = (ux) zt0Var.q.q;
        zt0Var.t.getClass();
        g01 g01Var = new g01(this);
        g01Var.g(0L);
        this.s = g01Var;
        this.t = new AtomicBoolean();
        this.A = true;
    }

    public static final String a(h01 h01Var) {
        dz dzVar;
        StringBuilder sb = new StringBuilder();
        fo.x(sb, h01Var.B ? "canceled " : "", "call", " to ");
        tc0 tc0Var = h01Var.q.a;
        tc0Var.getClass();
        try {
            dzVar = new dz(1);
            dzVar.c(tc0Var, "/...");
        } catch (IllegalArgumentException unused) {
            dzVar = null;
        }
        dzVar.getClass();
        dzVar.c = po.h(0, 0, 251, "", " \"':;<=>@[]^`{}|/\\?#");
        dzVar.d = po.h(0, 0, 251, "", " \"':;<=>@[]^`{}|/\\?#");
        sb.append(dzVar.a().h);
        return sb.toString();
    }

    public final void b(k01 k01Var) {
        byte[] bArr = cl1.a;
        if (this.w != null) {
            t0.o("Check failed.");
        } else {
            this.w = k01Var;
            k01Var.p.add(new f01(this, this.u));
        }
    }

    public final IOException c(IOException iOException) {
        IOException interruptedIOException;
        Socket k;
        byte[] bArr = cl1.a;
        k01 k01Var = this.w;
        if (k01Var != null) {
            synchronized (k01Var) {
                k = k();
            }
            if (this.w == null) {
                if (k != null) {
                    cl1.e(k);
                }
            } else if (k != null) {
                t0.o("Check failed.");
                return null;
            }
        }
        if (this.s.i()) {
            interruptedIOException = new InterruptedIOException("timeout");
            if (iOException != null) {
                interruptedIOException.initCause(iOException);
            }
        } else {
            interruptedIOException = iOException;
        }
        if (iOException != null) {
            interruptedIOException.getClass();
        }
        return interruptedIOException;
    }

    public final Object clone() {
        return new h01(this.p, this.q);
    }

    public final void d() {
        Socket socket;
        if (this.B) {
            return;
        }
        this.B = true;
        wz wzVar = this.C;
        if (wzVar != null) {
            ((xz) wzVar.d).cancel();
        }
        k01 k01Var = this.D;
        if (k01Var == null || (socket = k01Var.c) == null) {
            return;
        }
        cl1.e(socket);
    }

    public final g31 e() {
        if (!this.t.compareAndSet(false, true)) {
            t0.o("Already Executed");
            return null;
        }
        this.s.h();
        mw0 mw0Var = mw0.a;
        this.u = mw0.a.g();
        try {
            y4 y4Var = this.p.p;
            synchronized (y4Var) {
                ((ArrayDeque) y4Var.s).add(this);
            }
            return h();
        } finally {
            y4 y4Var2 = this.p.p;
            y4Var2.getClass();
            y4Var2.m((ArrayDeque) y4Var2.s, this);
        }
    }

    public final void f(boolean z) {
        wz wzVar;
        synchronized (this) {
            if (!this.A) {
                throw new IllegalStateException("released");
            }
        }
        if (z && (wzVar = this.C) != null) {
            ((xz) wzVar.d).cancel();
            ((h01) wzVar.b).i(wzVar, true, true, null);
        }
        this.x = null;
    }

    public final g31 h() {
        ArrayList arrayList = new ArrayList();
        lj.y0(this.p.r, arrayList);
        arrayList.add(new yc(this.p));
        arrayList.add(new yc(this.p.y));
        arrayList.add(new ae(0));
        arrayList.add(ae.b);
        lj.y0(this.p.s, arrayList);
        arrayList.add(new ae(2));
        q21 q21Var = this.q;
        zt0 zt0Var = this.p;
        try {
            try {
                g31 b = new l01(this, arrayList, 0, null, q21Var, zt0Var.K, zt0Var.L, zt0Var.M).b(q21Var);
                if (this.B) {
                    cl1.d(b);
                    throw new IOException("Canceled");
                }
                j(null);
                return b;
            } catch (IOException e) {
                IOException j = j(e);
                j.getClass();
                throw j;
            }
        } catch (Throwable th) {
            if (0 == 0) {
                j(null);
            }
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020 A[Catch: all -> 0x0016, TryCatch #1 {all -> 0x0016, blocks: (B:48:0x0011, B:10:0x0020, B:12:0x0024, B:13:0x0026, B:15:0x002a, B:19:0x0033, B:21:0x0037, B:7:0x001a), top: B:47:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0024 A[Catch: all -> 0x0016, TryCatch #1 {all -> 0x0016, blocks: (B:48:0x0011, B:10:0x0020, B:12:0x0024, B:13:0x0026, B:15:0x002a, B:19:0x0033, B:21:0x0037, B:7:0x001a), top: B:47:0x0011 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.io.IOException i(defpackage.wz r3, boolean r4, boolean r5, java.io.IOException r6) {
        /*
            r2 = this;
            r3.getClass()
            wz r0 = r2.C
            boolean r3 = r3.equals(r0)
            if (r3 != 0) goto Lc
            goto L5e
        Lc:
            monitor-enter(r2)
            r3 = 1
            r0 = 0
            if (r4 == 0) goto L18
            boolean r1 = r2.y     // Catch: java.lang.Throwable -> L16
            if (r1 != 0) goto L1e
            goto L18
        L16:
            r3 = move-exception
            goto L3f
        L18:
            if (r5 == 0) goto L41
            boolean r1 = r2.z     // Catch: java.lang.Throwable -> L16
            if (r1 == 0) goto L41
        L1e:
            if (r4 == 0) goto L22
            r2.y = r0     // Catch: java.lang.Throwable -> L16
        L22:
            if (r5 == 0) goto L26
            r2.z = r0     // Catch: java.lang.Throwable -> L16
        L26:
            boolean r4 = r2.y     // Catch: java.lang.Throwable -> L16
            if (r4 != 0) goto L30
            boolean r5 = r2.z     // Catch: java.lang.Throwable -> L16
            if (r5 != 0) goto L30
            r5 = r3
            goto L31
        L30:
            r5 = r0
        L31:
            if (r4 != 0) goto L3c
            boolean r4 = r2.z     // Catch: java.lang.Throwable -> L16
            if (r4 != 0) goto L3c
            boolean r4 = r2.A     // Catch: java.lang.Throwable -> L16
            if (r4 != 0) goto L3c
            r0 = r3
        L3c:
            r4 = r0
            r0 = r5
            goto L42
        L3f:
            monitor-exit(r2)
            throw r3
        L41:
            r4 = r0
        L42:
            monitor-exit(r2)
            if (r0 == 0) goto L57
            r5 = 0
            r2.C = r5
            k01 r5 = r2.w
            if (r5 == 0) goto L57
            monitor-enter(r5)
            int r0 = r5.m     // Catch: java.lang.Throwable -> L54
            int r0 = r0 + r3
            r5.m = r0     // Catch: java.lang.Throwable -> L54
            monitor-exit(r5)
            goto L57
        L54:
            r2 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L54
            throw r2
        L57:
            if (r4 == 0) goto L5e
            java.io.IOException r2 = r2.c(r6)
            return r2
        L5e:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.h01.i(wz, boolean, boolean, java.io.IOException):java.io.IOException");
    }

    public final IOException j(IOException iOException) {
        boolean z;
        synchronized (this) {
            z = false;
            if (this.A) {
                this.A = false;
                if (!this.y) {
                    if (!this.z) {
                        z = true;
                    }
                }
            }
        }
        return z ? c(iOException) : iOException;
    }

    public final Socket k() {
        k01 k01Var = this.w;
        k01Var.getClass();
        byte[] bArr = cl1.a;
        ArrayList arrayList = k01Var.p;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                i = -1;
                break;
            }
            Object obj = arrayList.get(i2);
            i2++;
            if (ef0.J(((Reference) obj).get(), this)) {
                break;
            }
            i++;
        }
        if (i == -1) {
            t0.o("Check failed.");
            return null;
        }
        arrayList.remove(i);
        this.w = null;
        if (!arrayList.isEmpty()) {
            return null;
        }
        k01Var.q = System.nanoTime();
        ux uxVar = this.r;
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) uxVar.d;
        je1 je1Var = (je1) uxVar.b;
        byte[] bArr2 = cl1.a;
        if (!k01Var.j) {
            je1Var.c((hc0) uxVar.c, 0L);
            return null;
        }
        k01Var.j = true;
        concurrentLinkedQueue.remove(k01Var);
        if (concurrentLinkedQueue.isEmpty()) {
            je1Var.a();
        }
        Socket socket = k01Var.d;
        socket.getClass();
        return socket;
    }
}
