package defpackage;

import java.io.EOFException;
import java.io.IOException;
import java.net.Proxy;
import java.net.Socket;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class yb0 implements xz {
    public final zt0 a;
    public final k01 b;
    public final nd c;
    public final md d;
    public int e;
    public final lh f;
    public hb0 g;

    public yb0(zt0 zt0Var, k01 k01Var, d01 d01Var, c01 c01Var) {
        d01Var.getClass();
        c01Var.getClass();
        this.a = zt0Var;
        this.b = k01Var;
        this.c = d01Var;
        this.d = c01Var;
        this.f = new lh(d01Var);
    }

    @Override // defpackage.xz
    public final void a() {
        this.d.flush();
    }

    @Override // defpackage.xz
    public final k01 b() {
        return this.b;
    }

    @Override // defpackage.xz
    public final ca1 c(g31 g31Var) {
        if (!sc0.a(g31Var)) {
            return i(0L);
        }
        if ("chunked".equalsIgnoreCase(g31.g(g31Var, "Transfer-Encoding"))) {
            tc0 tc0Var = g31Var.p.a;
            if (this.e == 4) {
                this.e = 5;
                return new ub0(this, tc0Var);
            }
            te0.q(this.e, "state: ");
            return null;
        }
        long j = cl1.j(g31Var);
        if (j != -1) {
            return i(j);
        }
        if (this.e != 4) {
            te0.q(this.e, "state: ");
            return null;
        }
        this.e = 5;
        this.b.k();
        return new xb0(this);
    }

    @Override // defpackage.xz
    public final void cancel() {
        Socket socket = this.b.c;
        if (socket != null) {
            cl1.e(socket);
        }
    }

    @Override // defpackage.xz
    public final p91 d(q21 q21Var, long j) {
        if ("chunked".equalsIgnoreCase(q21Var.c.b("Transfer-Encoding"))) {
            if (this.e == 1) {
                this.e = 2;
                return new tb0(this);
            }
            te0.q(this.e, "state: ");
            return null;
        }
        if (j == -1) {
            t0.o("Cannot stream a request body without chunked encoding or a known content length!");
            return null;
        }
        if (this.e == 1) {
            this.e = 2;
            return new wb0(this);
        }
        te0.q(this.e, "state: ");
        return null;
    }

    @Override // defpackage.xz
    public final long e(g31 g31Var) {
        if (!sc0.a(g31Var)) {
            return 0L;
        }
        if ("chunked".equalsIgnoreCase(g31.g(g31Var, "Transfer-Encoding"))) {
            return -1L;
        }
        return cl1.j(g31Var);
    }

    @Override // defpackage.xz
    public final f31 f(boolean z) {
        lh lhVar = this.f;
        int i = this.e;
        dz dzVar = null;
        if (i != 1 && i != 2 && i != 3) {
            te0.q(this.e, "state: ");
            return null;
        }
        try {
            String C = ((nd) lhVar.c).C(lhVar.b);
            lhVar.b -= C.length();
            j8 z2 = fu1.z(C);
            int i2 = z2.b;
            f31 f31Var = new f31();
            f31Var.b = (cz0) z2.c;
            f31Var.c = i2;
            f31Var.d = (String) z2.d;
            f31Var.f = lhVar.f().e();
            if (z && i2 == 100) {
                return null;
            }
            if (i2 == 100) {
                this.e = 3;
                return f31Var;
            }
            if (102 > i2 || i2 >= 200) {
                this.e = 4;
                return f31Var;
            }
            this.e = 3;
            return f31Var;
        } catch (EOFException e) {
            tc0 tc0Var = this.b.b.a.h;
            tc0Var.getClass();
            try {
                dz dzVar2 = new dz(1);
                dzVar2.c(tc0Var, "/...");
                dzVar = dzVar2;
            } catch (IllegalArgumentException unused) {
            }
            dzVar.getClass();
            dzVar.c = po.h(0, 0, 251, "", " \"':;<=>@[]^`{}|/\\?#");
            dzVar.d = po.h(0, 0, 251, "", " \"':;<=>@[]^`{}|/\\?#");
            throw new IOException("unexpected end of stream on ".concat(dzVar.a().h), e);
        }
    }

    @Override // defpackage.xz
    public final void g(q21 q21Var) {
        Proxy.Type type = this.b.b.b.type();
        type.getClass();
        StringBuilder sb = new StringBuilder();
        sb.append(q21Var.b);
        sb.append(' ');
        tc0 tc0Var = q21Var.a;
        if (tc0Var.i || type != Proxy.Type.HTTP) {
            String b = tc0Var.b();
            String d = tc0Var.d();
            if (d != null) {
                b = b + '?' + d;
            }
            sb.append(b);
        } else {
            sb.append(tc0Var);
        }
        sb.append(" HTTP/1.1");
        j(q21Var.c, sb.toString());
    }

    @Override // defpackage.xz
    public final void h() {
        this.d.flush();
    }

    public final vb0 i(long j) {
        if (this.e == 4) {
            this.e = 5;
            return new vb0(this, j);
        }
        te0.q(this.e, "state: ");
        return null;
    }

    public final void j(hb0 hb0Var, String str) {
        if (this.e != 0) {
            te0.q(this.e, "state: ");
            return;
        }
        md mdVar = this.d;
        mdVar.F(str).F("\r\n");
        int size = hb0Var.size();
        for (int i = 0; i < size; i++) {
            mdVar.F(hb0Var.d(i)).F(": ").F(hb0Var.g(i)).F("\r\n");
        }
        mdVar.F("\r\n");
        this.e = 1;
    }
}
