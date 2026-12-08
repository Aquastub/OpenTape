package defpackage;

import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class g4 {
    public final wa a;
    public final SocketFactory b;
    public final SSLSocketFactory c;
    public final HostnameVerifier d;
    public final dg e;
    public final wa f;
    public final ProxySelector g;
    public final tc0 h;
    public final List i;
    public final List j;

    public g4(String str, int i, wa waVar, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, dg dgVar, wa waVar2, List list, List list2, ProxySelector proxySelector) {
        str.getClass();
        waVar.getClass();
        socketFactory.getClass();
        waVar2.getClass();
        list.getClass();
        list2.getClass();
        proxySelector.getClass();
        this.a = waVar;
        this.b = socketFactory;
        this.c = sSLSocketFactory;
        this.d = hostnameVerifier;
        this.e = dgVar;
        this.f = waVar2;
        this.g = proxySelector;
        dz dzVar = new dz(1);
        String str2 = sSLSocketFactory != null ? "https" : "http";
        if (str2.equalsIgnoreCase("http")) {
            dzVar.b = "http";
        } else {
            if (!str2.equalsIgnoreCase("https")) {
                t0.k("unexpected scheme: ".concat(str2));
                throw null;
            }
            dzVar.b = "https";
        }
        String N = fu1.N(po.p(0, 0, 7, str));
        if (N == null) {
            t0.k("unexpected host: ".concat(str));
            throw null;
        }
        dzVar.e = N;
        if (1 > i || i >= 65536) {
            t0.h(ev.m(i, "unexpected port: "));
            throw null;
        }
        dzVar.f = i;
        this.h = dzVar.a();
        this.i = cl1.v(list);
        this.j = cl1.v(list2);
    }

    public final boolean a(g4 g4Var) {
        g4Var.getClass();
        return ef0.J(this.a, g4Var.a) && ef0.J(this.f, g4Var.f) && ef0.J(this.i, g4Var.i) && ef0.J(this.j, g4Var.j) && ef0.J(this.g, g4Var.g) && ef0.J(this.c, g4Var.c) && ef0.J(this.d, g4Var.d) && ef0.J(this.e, g4Var.e) && this.h.e == g4Var.h.e;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof g4)) {
            return false;
        }
        g4 g4Var = (g4) obj;
        return ef0.J(this.h, g4Var.h) && a(g4Var);
    }

    public final int hashCode() {
        return Objects.hashCode(this.e) + ((Objects.hashCode(this.d) + ((Objects.hashCode(this.c) + ((this.g.hashCode() + ev.k(this.j, ev.k(this.i, (this.f.hashCode() + ((this.a.hashCode() + ev.j(this.h.h, 527, 31)) * 31)) * 31, 31), 31)) * 961)) * 31)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        tc0 tc0Var = this.h;
        sb.append(tc0Var.d);
        sb.append(':');
        sb.append(tc0Var.e);
        sb.append(", ");
        sb.append("proxySelector=" + this.g);
        sb.append('}');
        return sb.toString();
    }
}
