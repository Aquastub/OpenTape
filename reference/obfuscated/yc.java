package defpackage;

import com.google.protobuf.DescriptorProtos;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import java.io.IOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class yc implements bf0 {
    public final /* synthetic */ int a = 0;
    public final Object b;

    public yc(wa waVar) {
        waVar.getClass();
        this.b = waVar;
    }

    public static int d(g31 g31Var, int i) {
        String g = g31.g(g31Var, CommonGatewayClient.HEADER_RETRY_AFTER);
        if (g == null) {
            return i;
        }
        Pattern compile = Pattern.compile("\\d+");
        compile.getClass();
        if (!compile.matcher(g).matches()) {
            return DescriptorProtos.Edition.EDITION_MAX_VALUE;
        }
        Integer valueOf = Integer.valueOf(g);
        valueOf.getClass();
        return valueOf.intValue();
    }

    @Override // defpackage.bf0
    public final g31 a(l01 l01Var) {
        long j;
        i31 i31Var;
        SSLSocketFactory sSLSocketFactory;
        xt0 xt0Var;
        dg dgVar;
        switch (this.a) {
            case 0:
                wa waVar = (wa) this.b;
                q21 q21Var = l01Var.e;
                p21 a = q21Var.a();
                tc0 tc0Var = q21Var.a;
                hb0 hb0Var = q21Var.c;
                s21 s21Var = q21Var.d;
                if (s21Var != null) {
                    r21 r21Var = (r21) s21Var;
                    j = -1;
                    dp0 dp0Var = r21Var.a;
                    if (dp0Var != null) {
                        a.c("Content-Type", dp0Var.a);
                    }
                    long j2 = r21Var.b;
                    if (j2 != -1) {
                        a.c("Content-Length", String.valueOf(j2));
                        ((u70) a.d).m("Transfer-Encoding");
                    } else {
                        a.c("Transfer-Encoding", "chunked");
                        ((u70) a.d).m("Content-Length");
                    }
                } else {
                    j = -1;
                }
                boolean z = false;
                if (hb0Var.b("Host") == null) {
                    a.c("Host", cl1.u(tc0Var, false));
                }
                if (hb0Var.b("Connection") == null) {
                    a.c("Connection", "Keep-Alive");
                }
                if (hb0Var.b("Accept-Encoding") == null && hb0Var.b("Range") == null) {
                    a.c("Accept-Encoding", "gzip");
                    z = true;
                }
                waVar.getClass();
                tc0Var.getClass();
                if (hb0Var.b("User-Agent") == null) {
                    a.c("User-Agent", "okhttp/4.12.0");
                }
                g31 b = l01Var.b(a.a());
                hb0 hb0Var2 = b.u;
                sc0.b(waVar, tc0Var, hb0Var2);
                f31 i = b.i();
                i.a = q21Var;
                if (z && "gzip".equalsIgnoreCase(g31.g(b, "Content-Encoding")) && sc0.a(b) && (i31Var = b.v) != null) {
                    va0 va0Var = new va0(i31Var.k());
                    u70 e = hb0Var2.e();
                    e.m("Content-Encoding");
                    e.m("Content-Length");
                    i.f = e.i().e();
                    i.g = new m01(g31.g(b, "Content-Type"), j, new d01(va0Var));
                }
                return i.a();
            default:
                q21 q21Var2 = l01Var.e;
                h01 h01Var = l01Var.a;
                List list = xy.p;
                g31 g31Var = null;
                int i2 = 0;
                q21 q21Var3 = q21Var2;
                while (true) {
                    boolean z2 = true;
                    while (h01Var.x == null) {
                        synchronized (h01Var) {
                            try {
                                if (h01Var.z) {
                                    throw new IllegalStateException("cannot make a new request because the previous response is still open: please call response.close()");
                                }
                                if (h01Var.y) {
                                    throw new IllegalStateException("Check failed.");
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (z2) {
                            ux uxVar = h01Var.r;
                            tc0 tc0Var2 = q21Var3.a;
                            zt0 zt0Var = h01Var.p;
                            if (tc0Var2.i) {
                                SSLSocketFactory sSLSocketFactory2 = zt0Var.D;
                                if (sSLSocketFactory2 == null) {
                                    t0.o("CLEARTEXT-only client");
                                    return null;
                                }
                                xt0 xt0Var2 = zt0Var.H;
                                dgVar = zt0Var.I;
                                sSLSocketFactory = sSLSocketFactory2;
                                xt0Var = xt0Var2;
                            } else {
                                sSLSocketFactory = null;
                                xt0Var = null;
                                dgVar = null;
                            }
                            h01Var.v = new yz(uxVar, new g4(tc0Var2.d, tc0Var2.e, zt0Var.z, zt0Var.C, sSLSocketFactory, xt0Var, dgVar, zt0Var.B, zt0Var.G, zt0Var.F, zt0Var.A), h01Var);
                        }
                        try {
                            if (h01Var.B) {
                                throw new IOException("Canceled");
                            }
                            try {
                                g31 b2 = l01Var.b(q21Var3);
                                if (g31Var != null) {
                                    f31 i3 = b2.i();
                                    f31 i4 = g31Var.i();
                                    i4.g = null;
                                    g31 a2 = i4.a();
                                    if (a2.v != null) {
                                        throw new IllegalArgumentException("priorResponse.body != null");
                                    }
                                    i3.j = a2;
                                    b2 = i3.a();
                                }
                                g31Var = b2;
                                q21Var3 = b(g31Var, h01Var.x);
                                if (q21Var3 == null) {
                                    h01Var.f(false);
                                    return g31Var;
                                }
                                i31 i31Var2 = g31Var.v;
                                if (i31Var2 != null) {
                                    cl1.d(i31Var2);
                                }
                                i2++;
                                if (i2 > 20) {
                                    throw new ProtocolException("Too many follow-up requests: " + i2);
                                }
                                h01Var.f(true);
                            } catch (e41 e2) {
                                boolean c = c(e2.q, h01Var, q21Var3, false);
                                IOException iOException = e2.p;
                                if (!c) {
                                    iOException.getClass();
                                    Iterator it = list.iterator();
                                    while (it.hasNext()) {
                                        sc.e(iOException, (Exception) it.next());
                                    }
                                    throw iOException;
                                }
                                list = fj.S0(iOException, list);
                                h01Var.f(true);
                                z2 = false;
                            } catch (IOException e3) {
                                if (!c(e3, h01Var, q21Var3, !(e3 instanceof ml))) {
                                    Iterator it2 = list.iterator();
                                    while (it2.hasNext()) {
                                        sc.e(e3, (Exception) it2.next());
                                    }
                                    throw e3;
                                }
                                list = fj.S0(e3, list);
                                h01Var.f(true);
                                z2 = false;
                            }
                        } catch (Throwable th2) {
                            h01Var.f(true);
                            throw th2;
                        }
                    }
                    t0.o("Check failed.");
                    return null;
                }
        }
    }

    public q21 b(g31 g31Var, wz wzVar) {
        dz dzVar;
        g31 g31Var2;
        k01 k01Var;
        d41 d41Var = (wzVar == null || (k01Var = (k01) wzVar.e) == null) ? null : k01Var.b;
        int i = g31Var.s;
        String str = g31Var.p.b;
        if (i != 307 && i != 308) {
            if (i == 401) {
                ((zt0) this.b).v.getClass();
                return null;
            }
            if (i != 421) {
                if (i == 503) {
                    g31 g31Var3 = g31Var.y;
                    if ((g31Var3 == null || g31Var3.s != 503) && d(g31Var, DescriptorProtos.Edition.EDITION_MAX_VALUE) == 0) {
                        return g31Var.p;
                    }
                } else {
                    if (i == 407) {
                        d41Var.getClass();
                        if (d41Var.b.type() != Proxy.Type.HTTP) {
                            throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                        }
                        ((zt0) this.b).B.getClass();
                        return null;
                    }
                    if (i != 408) {
                        switch (i) {
                        }
                    } else if (((zt0) this.b).u && (((g31Var2 = g31Var.y) == null || g31Var2.s != 408) && d(g31Var, 0) <= 0)) {
                        return g31Var.p;
                    }
                }
            } else if (wzVar != null && !ef0.J(((yz) wzVar.c).b.h.d, ((k01) wzVar.e).b.a.h.d)) {
                k01 k01Var2 = (k01) wzVar.e;
                synchronized (k01Var2) {
                    k01Var2.k = true;
                }
                return g31Var.p;
            }
            return null;
        }
        zt0 zt0Var = (zt0) this.b;
        if (zt0Var.w) {
            String g = g31.g(g31Var, "Location");
            q21 q21Var = g31Var.p;
            if (g != null) {
                tc0 tc0Var = q21Var.a;
                tc0Var.getClass();
                try {
                    dzVar = new dz(1);
                    dzVar.c(tc0Var, g);
                } catch (IllegalArgumentException unused) {
                    dzVar = null;
                }
                tc0 a = dzVar != null ? dzVar.a() : null;
                if (a != null && (ef0.J(a.a, q21Var.a.a) || zt0Var.x)) {
                    p21 a2 = q21Var.a();
                    if (xc.O(str)) {
                        int i2 = g31Var.s;
                        boolean z = str.equals("PROPFIND") || i2 == 308 || i2 == 307;
                        if (str.equals("PROPFIND") || i2 == 308 || i2 == 307) {
                            a2.d(str, z ? q21Var.d : null);
                        } else {
                            a2.d("GET", null);
                        }
                        if (!z) {
                            ((u70) a2.d).m("Transfer-Encoding");
                            ((u70) a2.d).m("Content-Length");
                            ((u70) a2.d).m("Content-Type");
                        }
                    }
                    if (!cl1.a(q21Var.a, a)) {
                        ((u70) a2.d).m("Authorization");
                    }
                    a2.b = a;
                    return a2.a();
                }
            }
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x001f, code lost:
    
        if (r6 == false) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean c(java.io.IOException r3, defpackage.h01 r4, defpackage.q21 r5, boolean r6) {
        /*
            r2 = this;
            java.lang.Object r2 = r2.b
            zt0 r2 = (defpackage.zt0) r2
            boolean r2 = r2.u
            r5 = 0
            if (r2 != 0) goto Lb
            goto L9d
        Lb:
            if (r6 == 0) goto L12
            boolean r2 = r3 instanceof java.io.FileNotFoundException
            if (r2 == 0) goto L12
            return r5
        L12:
            boolean r2 = r3 instanceof java.net.ProtocolException
            if (r2 == 0) goto L17
            return r5
        L17:
            boolean r2 = r3 instanceof java.io.InterruptedIOException
            if (r2 == 0) goto L22
            boolean r2 = r3 instanceof java.net.SocketTimeoutException
            if (r2 == 0) goto L9d
            if (r6 != 0) goto L9d
            goto L35
        L22:
            boolean r2 = r3 instanceof javax.net.ssl.SSLHandshakeException
            if (r2 == 0) goto L30
            java.lang.Throwable r2 = r3.getCause()
            boolean r2 = r2 instanceof java.security.cert.CertificateException
            if (r2 == 0) goto L30
            goto L9d
        L30:
            boolean r2 = r3 instanceof javax.net.ssl.SSLPeerUnverifiedException
            if (r2 == 0) goto L35
            return r5
        L35:
            yz r2 = r4.v
            r2.getClass()
            int r3 = r2.f
            r4 = 1
            if (r3 != 0) goto L49
            int r6 = r2.g
            if (r6 != 0) goto L49
            int r6 = r2.h
            if (r6 != 0) goto L49
            r2 = r5
            goto L9b
        L49:
            d41 r6 = r2.i
            if (r6 == 0) goto L4e
            goto L96
        L4e:
            r6 = 0
            if (r3 > r4) goto L81
            int r3 = r2.g
            if (r3 > r4) goto L81
            int r3 = r2.h
            if (r3 <= 0) goto L5a
            goto L81
        L5a:
            h01 r3 = r2.c
            k01 r3 = r3.w
            if (r3 != 0) goto L61
            goto L81
        L61:
            monitor-enter(r3)
            int r0 = r3.l     // Catch: java.lang.Throwable -> L7e
            if (r0 == 0) goto L68
            monitor-exit(r3)
            goto L81
        L68:
            d41 r0 = r3.b     // Catch: java.lang.Throwable -> L7e
            g4 r0 = r0.a     // Catch: java.lang.Throwable -> L7e
            tc0 r0 = r0.h     // Catch: java.lang.Throwable -> L7e
            g4 r1 = r2.b     // Catch: java.lang.Throwable -> L7e
            tc0 r1 = r1.h     // Catch: java.lang.Throwable -> L7e
            boolean r0 = defpackage.cl1.a(r0, r1)     // Catch: java.lang.Throwable -> L7e
            if (r0 != 0) goto L7a
            monitor-exit(r3)
            goto L81
        L7a:
            d41 r6 = r3.b     // Catch: java.lang.Throwable -> L7e
            monitor-exit(r3)
            goto L81
        L7e:
            r2 = move-exception
            monitor-exit(r3)
            throw r2
        L81:
            if (r6 == 0) goto L87
            r2.i = r6
        L85:
            r2 = r4
            goto L9b
        L87:
            lw0 r3 = r2.d
            if (r3 == 0) goto L92
            boolean r3 = r3.e()
            if (r3 != r4) goto L92
            goto L96
        L92:
            f4 r2 = r2.e
            if (r2 != 0) goto L97
        L96:
            goto L85
        L97:
            boolean r2 = r2.j()
        L9b:
            if (r2 != 0) goto L9e
        L9d:
            return r5
        L9e:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.yc.c(java.io.IOException, h01, q21, boolean):boolean");
    }

    public yc(zt0 zt0Var) {
        this.b = zt0Var;
    }
}
