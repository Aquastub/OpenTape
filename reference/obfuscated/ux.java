package defpackage;

import java.io.Serializable;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ux {
    public static final long[] e = new long[0];
    public long a;
    public final Object b;
    public final Object c;
    public final Serializable d;

    /* JADX WARN: Type inference failed for: r3v0, types: [java.io.Serializable, long[]] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.Serializable, long[]] */
    public ux(a71 a71Var, fh0 fh0Var) {
        a71Var.getClass();
        this.b = a71Var;
        this.c = fh0Var;
        int d = a71Var.d();
        if (d <= 64) {
            this.a = d != 64 ? (-1) << d : 0L;
            this.d = e;
            return;
        }
        this.a = 0L;
        int i = (d - 1) >>> 6;
        var r3 = new long[i];
        if ((d & 63) != 0) {
            r3[i - 1] = (-1) << d;
        }
        this.d = r3;
    }

    public boolean a(g4 g4Var, h01 h01Var, ArrayList arrayList, boolean z) {
        Iterator it = ((ConcurrentLinkedQueue) this.d).iterator();
        while (true) {
            if (!it.hasNext()) {
                return false;
            }
            k01 k01Var = (k01) it.next();
            k01Var.getClass();
            synchronized (k01Var) {
                if (z) {
                    try {
                        if (!(k01Var.g != null)) {
                            continue;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (k01Var.h(g4Var, arrayList)) {
                    h01Var.b(k01Var);
                    return true;
                }
            }
        }
    }

    public int b(k01 k01Var, long j) {
        byte[] bArr = cl1.a;
        ArrayList arrayList = k01Var.p;
        int i = 0;
        while (i < arrayList.size()) {
            Reference reference = (Reference) arrayList.get(i);
            if (reference.get() != null) {
                i++;
            } else {
                String str = "A connection to " + k01Var.b.a.h + " was leaked. Did you forget to close a response body?";
                mw0 mw0Var = mw0.a;
                mw0.a.j(((f01) reference).a, str);
                arrayList.remove(i);
                k01Var.j = true;
                if (arrayList.isEmpty()) {
                    k01Var.q = j - this.a;
                    return 0;
                }
            }
        }
        return arrayList.size();
    }

    public ux(ke1 ke1Var) {
        ke1Var.getClass();
        TimeUnit.MINUTES.getClass();
        this.a = 300000000000L;
        this.b = ke1Var.e();
        this.c = new hc0(this, fo.s(new StringBuilder(), cl1.f, " ConnectionPool"));
        this.d = new ConcurrentLinkedQueue();
    }
}
