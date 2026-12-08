package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class kc0 implements xz {
    public static final List g = cl1.k("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade", ":method", ":path", ":scheme", ":authority");
    public static final List h = cl1.k("connection", "host", "keep-alive", "proxy-connection", "te", "transfer-encoding", "encoding", "upgrade");
    public final k01 a;
    public final l01 b;
    public final jc0 c;
    public volatile qc0 d;
    public final cz0 e;
    public volatile boolean f;

    public kc0(zt0 zt0Var, k01 k01Var, l01 l01Var, jc0 jc0Var) {
        jc0Var.getClass();
        this.a = k01Var;
        this.b = l01Var;
        this.c = jc0Var;
        List list = zt0Var.G;
        cz0 cz0Var = cz0.H2_PRIOR_KNOWLEDGE;
        this.e = list.contains(cz0Var) ? cz0Var : cz0.HTTP_2;
    }

    @Override // defpackage.xz
    public final void a() {
        qc0 qc0Var = this.d;
        qc0Var.getClass();
        qc0Var.f().close();
    }

    @Override // defpackage.xz
    public final k01 b() {
        return this.a;
    }

    @Override // defpackage.xz
    public final ca1 c(g31 g31Var) {
        qc0 qc0Var = this.d;
        qc0Var.getClass();
        return qc0Var.i;
    }

    @Override // defpackage.xz
    public final void cancel() {
        this.f = true;
        qc0 qc0Var = this.d;
        if (qc0Var != null) {
            qc0Var.e(9);
        }
    }

    @Override // defpackage.xz
    public final p91 d(q21 q21Var, long j) {
        qc0 qc0Var = this.d;
        qc0Var.getClass();
        return qc0Var.f();
    }

    @Override // defpackage.xz
    public final long e(g31 g31Var) {
        if (sc0.a(g31Var)) {
            return cl1.j(g31Var);
        }
        return 0L;
    }

    @Override // defpackage.xz
    public final f31 f(boolean z) {
        hb0 hb0Var;
        qc0 qc0Var = this.d;
        if (qc0Var == null) {
            b20.l("stream wasn't created");
            return null;
        }
        synchronized (qc0Var) {
            qc0Var.k.h();
            while (qc0Var.g.isEmpty() && qc0Var.m == 0) {
                try {
                    try {
                        qc0Var.wait();
                    } catch (InterruptedException unused) {
                        Thread.currentThread().interrupt();
                        throw new InterruptedIOException();
                    }
                } catch (Throwable th) {
                    qc0Var.k.k();
                    throw th;
                }
            }
            qc0Var.k.k();
            if (qc0Var.g.isEmpty()) {
                IOException iOException = qc0Var.n;
                if (iOException != null) {
                    throw iOException;
                }
                int i = qc0Var.m;
                if (i != 0) {
                    throw new hb1(i);
                }
                throw null;
            }
            Object removeFirst = qc0Var.g.removeFirst();
            removeFirst.getClass();
            hb0Var = (hb0) removeFirst;
        }
        cz0 cz0Var = this.e;
        cz0Var.getClass();
        ArrayList arrayList = new ArrayList(20);
        int size = hb0Var.size();
        j8 j8Var = null;
        for (int i2 = 0; i2 < size; i2++) {
            String d = hb0Var.d(i2);
            String g2 = hb0Var.g(i2);
            if (ef0.J(d, ":status")) {
                j8Var = fu1.z("HTTP/1.1 " + g2);
            } else if (!h.contains(d)) {
                d.getClass();
                g2.getClass();
                arrayList.add(d);
                arrayList.add(nb1.R0(g2).toString());
            }
        }
        if (j8Var == null) {
            throw new ProtocolException("Expected ':status' header not present");
        }
        f31 f31Var = new f31();
        f31Var.b = cz0Var;
        f31Var.c = j8Var.b;
        f31Var.d = (String) j8Var.d;
        String[] strArr = (String[]) arrayList.toArray(new String[0]);
        u70 u70Var = new u70(1);
        lj.z0((ArrayList) u70Var.q, strArr);
        f31Var.f = u70Var;
        if (z && f31Var.c == 100) {
            return null;
        }
        return f31Var;
    }

    @Override // defpackage.xz
    public final void g(q21 q21Var) {
        int i;
        qc0 qc0Var;
        boolean z;
        if (this.d != null) {
            return;
        }
        boolean z2 = q21Var.d != null;
        hb0 hb0Var = q21Var.c;
        ArrayList arrayList = new ArrayList(hb0Var.size() + 4);
        arrayList.add(new eb0(eb0.f, q21Var.b));
        xd xdVar = eb0.g;
        tc0 tc0Var = q21Var.a;
        tc0Var.getClass();
        String b = tc0Var.b();
        String d = tc0Var.d();
        if (d != null) {
            b = b + '?' + d;
        }
        arrayList.add(new eb0(xdVar, b));
        String b2 = hb0Var.b("Host");
        if (b2 != null) {
            arrayList.add(new eb0(eb0.i, b2));
        }
        arrayList.add(new eb0(eb0.h, tc0Var.a));
        int size = hb0Var.size();
        for (int i2 = 0; i2 < size; i2++) {
            String d2 = hb0Var.d(i2);
            Locale locale = Locale.US;
            locale.getClass();
            String lowerCase = d2.toLowerCase(locale);
            lowerCase.getClass();
            if (!g.contains(lowerCase) || (lowerCase.equals("te") && ef0.J(hb0Var.g(i2), "trailers"))) {
                arrayList.add(new eb0(lowerCase, hb0Var.g(i2)));
            }
        }
        jc0 jc0Var = this.c;
        jc0Var.getClass();
        boolean z3 = !z2;
        synchronized (jc0Var.L) {
            synchronized (jc0Var) {
                try {
                    if (jc0Var.t > 1073741823) {
                        jc0Var.k(8);
                    }
                    if (jc0Var.u) {
                        throw new ml();
                    }
                    i = jc0Var.t;
                    jc0Var.t = i + 2;
                    qc0Var = new qc0(i, jc0Var, z3, false, null);
                    z = !z2 || jc0Var.I >= jc0Var.J || qc0Var.e >= qc0Var.f;
                    if (qc0Var.h()) {
                        jc0Var.q.put(Integer.valueOf(i), qc0Var);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            jc0Var.L.m(z3, i, arrayList);
        }
        if (z) {
            jc0Var.L.flush();
        }
        this.d = qc0Var;
        boolean z4 = this.f;
        qc0 qc0Var2 = this.d;
        if (z4) {
            qc0Var2.getClass();
            qc0Var2.e(9);
            b20.l("Canceled");
        } else {
            qc0Var2.getClass();
            qc0Var2.k.g(this.b.g);
            qc0 qc0Var3 = this.d;
            qc0Var3.getClass();
            qc0Var3.l.g(this.b.h);
        }
    }

    @Override // defpackage.xz
    public final void h() {
        this.c.flush();
    }
}
