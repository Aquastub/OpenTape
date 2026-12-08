package defpackage;

import com.google.firebase.perf.network.InstrumentOkHttpEnqueueCallback;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class e01 implements Runnable {
    public final InstrumentOkHttpEnqueueCallback p;
    public volatile AtomicInteger q = new AtomicInteger(0);
    public final /* synthetic */ h01 r;

    public e01(h01 h01Var, InstrumentOkHttpEnqueueCallback instrumentOkHttpEnqueueCallback) {
        this.r = h01Var;
        this.p = instrumentOkHttpEnqueueCallback;
    }

    @Override // java.lang.Runnable
    public final void run() {
        dz dzVar;
        zt0 zt0Var;
        tc0 tc0Var = this.r.q.a;
        tc0Var.getClass();
        boolean z = true;
        try {
            dzVar = new dz(1);
            dzVar.c(tc0Var, "/...");
        } catch (IllegalArgumentException unused) {
            dzVar = null;
        }
        dzVar.getClass();
        dzVar.c = po.h(0, 0, 251, "", " \"':;<=>@[]^`{}|/\\?#");
        dzVar.d = po.h(0, 0, 251, "", " \"':;<=>@[]^`{}|/\\?#");
        String concat = "OkHttp ".concat(dzVar.a().h);
        h01 h01Var = this.r;
        Thread currentThread = Thread.currentThread();
        String name = currentThread.getName();
        currentThread.setName(concat);
        try {
            try {
                h01Var.s.h();
                try {
                } catch (IOException e) {
                    e = e;
                    z = false;
                } catch (Throwable th) {
                    th = th;
                    z = false;
                }
                try {
                    this.p.onResponse(h01Var, h01Var.h());
                    zt0Var = h01Var.p;
                } catch (IOException e2) {
                    e = e2;
                    if (z) {
                        mw0 mw0Var = mw0.a;
                        mw0 mw0Var2 = mw0.a;
                        String concat2 = "Callback failure for ".concat(h01.a(h01Var));
                        mw0Var2.getClass();
                        mw0.i(4, concat2, e);
                    } else {
                        this.p.onFailure(h01Var, e);
                    }
                    zt0Var = h01Var.p;
                    zt0Var.p.n(this);
                } catch (Throwable th2) {
                    th = th2;
                    h01Var.d();
                    if (!z) {
                        IOException iOException = new IOException("canceled due to " + th);
                        sc.e(iOException, th);
                        this.p.onFailure(h01Var, iOException);
                    }
                    throw th;
                }
                zt0Var.p.n(this);
            } catch (Throwable th3) {
                h01Var.p.p.n(this);
                throw th3;
            }
        } finally {
            currentThread.setName(name);
        }
    }
}
