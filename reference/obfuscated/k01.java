package defpackage;

import com.google.protobuf.DescriptorProtos;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.net.ConnectException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class k01 extends bc0 {
    public final d41 b;
    public Socket c;
    public Socket d;
    public cb0 e;
    public cz0 f;
    public jc0 g;
    public d01 h;
    public c01 i;
    public boolean j;
    public boolean k;
    public int l;
    public int m;
    public int n;
    public int o;
    public final ArrayList p;
    public long q;

    public k01(ux uxVar, d41 d41Var) {
        uxVar.getClass();
        d41Var.getClass();
        this.b = d41Var;
        this.o = 1;
        this.p = new ArrayList();
        this.q = Long.MAX_VALUE;
    }

    public static void d(zt0 zt0Var, d41 d41Var, IOException iOException) {
        d41Var.getClass();
        iOException.getClass();
        if (d41Var.b.type() != Proxy.Type.DIRECT) {
            g4 g4Var = d41Var.a;
            g4Var.g.connectFailed(g4Var.h.g(), d41Var.b.address(), iOException);
        }
        u70 u70Var = zt0Var.O;
        synchronized (u70Var) {
            ((LinkedHashSet) u70Var.q).add(d41Var);
        }
    }

    @Override // defpackage.bc0
    public final synchronized void a(jc0 jc0Var, g81 g81Var) {
        g81Var.getClass();
        this.o = (g81Var.a & 16) != 0 ? g81Var.b[4] : DescriptorProtos.Edition.EDITION_MAX_VALUE;
    }

    @Override // defpackage.bc0
    public final void b(qc0 qc0Var) {
        qc0Var.c(8, null);
    }

    public final void c(int i, int i2, int i3, boolean z, ce ceVar) {
        d41 d41Var;
        if (this.f != null) {
            t0.o("already connected");
            return;
        }
        List list = this.b.a.j;
        pl plVar = new pl(list);
        g4 g4Var = this.b.a;
        if (g4Var.c == null) {
            if (!list.contains(ol.f)) {
                throw new e41(new UnknownServiceException("CLEARTEXT communication not enabled for client"));
            }
            String str = this.b.a.h.d;
            mw0 mw0Var = mw0.a;
            if (!mw0.a.h(str)) {
                throw new e41(new UnknownServiceException(ev.p("CLEARTEXT communication to ", str, " not permitted by network security policy")));
            }
        } else if (g4Var.i.contains(cz0.H2_PRIOR_KNOWLEDGE)) {
            throw new e41(new UnknownServiceException("H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"));
        }
        e41 e41Var = null;
        do {
            try {
                d41 d41Var2 = this.b;
                if (d41Var2.a.c != null && d41Var2.b.type() == Proxy.Type.HTTP) {
                    f(i, i2, i3, ceVar);
                    if (this.c == null) {
                        d41Var = this.b;
                        if (d41Var.a.c == null && d41Var.b.type() == Proxy.Type.HTTP && this.c == null) {
                            throw new e41(new ProtocolException("Too many tunnel connections attempted: 21"));
                        }
                        this.q = System.nanoTime();
                        return;
                    }
                } else {
                    e(i, i2, ceVar);
                }
                g(plVar, ceVar);
                this.b.c.getClass();
                d41Var = this.b;
                if (d41Var.a.c == null) {
                }
                this.q = System.nanoTime();
                return;
            } catch (IOException e) {
                Socket socket = this.d;
                if (socket != null) {
                    cl1.e(socket);
                }
                Socket socket2 = this.c;
                if (socket2 != null) {
                    cl1.e(socket2);
                }
                this.d = null;
                this.c = null;
                this.h = null;
                this.i = null;
                this.e = null;
                this.f = null;
                this.g = null;
                this.o = 1;
                this.b.c.getClass();
                if (e41Var == null) {
                    e41Var = new e41(e);
                } else {
                    sc.e(e41Var.p, e);
                    e41Var.q = e;
                }
                if (!z) {
                    throw e41Var;
                }
                plVar.d = true;
                if (!plVar.c) {
                    throw e41Var;
                }
                if (e instanceof ProtocolException) {
                    throw e41Var;
                }
                if (e instanceof InterruptedIOException) {
                    throw e41Var;
                }
                if ((e instanceof SSLHandshakeException) && (e.getCause() instanceof CertificateException)) {
                    throw e41Var;
                }
                if (e instanceof SSLPeerUnverifiedException) {
                    throw e41Var;
                }
            }
        } while (e instanceof SSLException);
        throw e41Var;
    }

    public final void e(int i, int i2, ce ceVar) {
        Socket createSocket;
        d41 d41Var = this.b;
        Proxy proxy = d41Var.b;
        g4 g4Var = d41Var.a;
        Proxy.Type type = proxy.type();
        int i3 = type == null ? -1 : i01.a[type.ordinal()];
        int i4 = 1;
        if (i3 == 1 || i3 == 2) {
            createSocket = g4Var.b.createSocket();
            createSocket.getClass();
        } else {
            createSocket = new Socket(proxy);
        }
        this.c = createSocket;
        this.b.c.getClass();
        createSocket.setSoTimeout(i2);
        try {
            mw0 mw0Var = mw0.a;
            mw0.a.e(createSocket, this.b.c, i);
            try {
                Logger logger = au0.a;
                x91 x91Var = new x91(createSocket);
                InputStream inputStream = createSocket.getInputStream();
                inputStream.getClass();
                int i5 = 0;
                this.h = new d01(new sa(i5, x91Var, new sa(i4, inputStream, x91Var)));
                x91 x91Var2 = new x91(createSocket);
                OutputStream outputStream = createSocket.getOutputStream();
                outputStream.getClass();
                this.i = new c01(new ra(i5, x91Var2, new ra(i4, outputStream, x91Var2)));
            } catch (NullPointerException e) {
                if (ef0.J(e.getMessage(), "throw with null exception")) {
                    throw new IOException(e);
                }
            }
        } catch (ConnectException e2) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.b.c);
            connectException.initCause(e2);
            throw connectException;
        }
    }

    public final void f(int i, int i2, int i3, ce ceVar) {
        p21 p21Var = new p21();
        d41 d41Var = this.b;
        tc0 tc0Var = d41Var.a.h;
        tc0Var.getClass();
        p21Var.b = tc0Var;
        p21Var.d("CONNECT", null);
        g4 g4Var = d41Var.a;
        p21Var.c("Host", cl1.u(g4Var.h, true));
        p21Var.c("Proxy-Connection", "Keep-Alive");
        p21Var.c("User-Agent", "okhttp/4.12.0");
        q21 a = p21Var.a();
        ArrayList arrayList = new ArrayList(20);
        kr1.i("Proxy-Authenticate");
        kr1.l("OkHttp-Preemptive", "Proxy-Authenticate");
        int i4 = 0;
        while (i4 < arrayList.size()) {
            if ("Proxy-Authenticate".equalsIgnoreCase((String) arrayList.get(i4))) {
                arrayList.remove(i4);
                arrayList.remove(i4);
                i4 -= 2;
            }
            i4 += 2;
        }
        arrayList.add("Proxy-Authenticate");
        arrayList.add(nb1.R0("OkHttp-Preemptive").toString());
        g4Var.f.getClass();
        tc0 tc0Var2 = a.a;
        e(i, i2, ceVar);
        String str = "CONNECT " + cl1.u(tc0Var2, true) + " HTTP/1.1";
        d01 d01Var = this.h;
        d01Var.getClass();
        c01 c01Var = this.i;
        c01Var.getClass();
        yb0 yb0Var = new yb0(null, this, d01Var, c01Var);
        d01Var.p.o().g(i2);
        c01Var.p.o().g(i3);
        yb0Var.j(a.c, str);
        yb0Var.a();
        f31 f = yb0Var.f(false);
        f.getClass();
        f.a = a;
        g31 a2 = f.a();
        int i5 = a2.s;
        long j = cl1.j(a2);
        if (j != -1) {
            vb0 i6 = yb0Var.i(j);
            cl1.s(i6, DescriptorProtos.Edition.EDITION_MAX_VALUE);
            i6.close();
        }
        if (i5 == 200) {
            if (d01Var.q.j() && c01Var.q.j()) {
                return;
            }
            b20.l("TLS tunnel buffered too many bytes!");
            return;
        }
        if (i5 != 407) {
            b20.l(ev.m(i5, "Unexpected response code for CONNECT: "));
        } else {
            g4Var.f.getClass();
            b20.l("Failed to authenticate with proxy");
        }
    }

    public final void g(pl plVar, ce ceVar) {
        int i;
        SSLSocket sSLSocket;
        cz0 cz0Var = cz0.HTTP_1_1;
        g4 g4Var = this.b.a;
        SSLSocketFactory sSLSocketFactory = g4Var.c;
        if (sSLSocketFactory == null) {
            List list = g4Var.i;
            cz0 cz0Var2 = cz0.H2_PRIOR_KNOWLEDGE;
            boolean contains = list.contains(cz0Var2);
            Socket socket = this.c;
            if (!contains) {
                this.d = socket;
                this.f = cz0Var;
                return;
            } else {
                this.d = socket;
                this.f = cz0Var2;
                l();
                return;
            }
        }
        SSLSocket sSLSocket2 = null;
        String str = null;
        try {
            sSLSocketFactory.getClass();
            Socket socket2 = this.c;
            tc0 tc0Var = g4Var.h;
            i = 1;
            Socket createSocket = sSLSocketFactory.createSocket(socket2, tc0Var.d, tc0Var.e, true);
            createSocket.getClass();
            sSLSocket = (SSLSocket) createSocket;
        } catch (Throwable th) {
            th = th;
        }
        try {
            ol a = plVar.a(sSLSocket);
            if (a.b) {
                mw0 mw0Var = mw0.a;
                mw0.a.d(sSLSocket, g4Var.h.d, g4Var.i);
            }
            sSLSocket.startHandshake();
            SSLSession session = sSLSocket.getSession();
            session.getClass();
            cb0 A = oi1.A(session);
            HostnameVerifier hostnameVerifier = g4Var.d;
            hostnameVerifier.getClass();
            boolean verify = hostnameVerifier.verify(g4Var.h.d, session);
            int i2 = 0;
            if (!verify) {
                List a2 = A.a();
                if (a2.isEmpty()) {
                    throw new SSLPeerUnverifiedException("Hostname " + g4Var.h.d + " not verified (no certificates)");
                }
                Object obj = a2.get(0);
                obj.getClass();
                X509Certificate x509Certificate = (X509Certificate) obj;
                StringBuilder sb = new StringBuilder("\n              |Hostname ");
                sb.append(g4Var.h.d);
                sb.append(" not verified:\n              |    certificate: ");
                dg dgVar = dg.c;
                sb.append(xc.P(x509Certificate));
                sb.append("\n              |    DN: ");
                sb.append(x509Certificate.getSubjectDN().getName());
                sb.append("\n              |    subjectAltNames: ");
                sb.append(fj.T0(xt0.a(x509Certificate, 7), xt0.a(x509Certificate, 2)));
                sb.append("\n              ");
                throw new SSLPeerUnverifiedException(ob1.f0(sb.toString()));
            }
            dg dgVar2 = g4Var.e;
            dgVar2.getClass();
            this.e = new cb0(A.a, A.b, A.c, new j01(dgVar2, A, g4Var));
            g4Var.h.d.getClass();
            Iterator it = dgVar2.a.iterator();
            if (it.hasNext()) {
                it.next().getClass();
                throw new ClassCastException();
            }
            if (a.b) {
                mw0 mw0Var2 = mw0.a;
                str = mw0.a.f(sSLSocket);
            }
            this.d = sSLSocket;
            Logger logger = au0.a;
            x91 x91Var = new x91(sSLSocket);
            InputStream inputStream = sSLSocket.getInputStream();
            inputStream.getClass();
            this.h = new d01(new sa(i2, x91Var, new sa(i, inputStream, x91Var)));
            x91 x91Var2 = new x91(sSLSocket);
            OutputStream outputStream = sSLSocket.getOutputStream();
            outputStream.getClass();
            this.i = new c01(new ra(i2, x91Var2, new ra(i, outputStream, x91Var2)));
            if (str != null) {
                cz0Var = qd.o(str);
            }
            this.f = cz0Var;
            mw0 mw0Var3 = mw0.a;
            mw0.a.a(sSLSocket);
            if (this.f == cz0.HTTP_2) {
                l();
            }
        } catch (Throwable th2) {
            th = th2;
            sSLSocket2 = sSLSocket;
            if (sSLSocket2 != null) {
                mw0 mw0Var4 = mw0.a;
                mw0.a.a(sSLSocket2);
            }
            if (sSLSocket2 != null) {
                cl1.e(sSLSocket2);
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a9, code lost:
    
        if (defpackage.xt0.c(r5, (java.security.cert.X509Certificate) r10) != false) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean h(defpackage.g4 r9, java.util.List r10) {
        /*
            r8 = this;
            tc0 r0 = r9.h
            byte[] r1 = defpackage.cl1.a
            java.util.ArrayList r1 = r8.p
            int r1 = r1.size()
            int r2 = r8.o
            r3 = 0
            if (r1 >= r2) goto Lda
            boolean r1 = r8.j
            if (r1 == 0) goto L15
            goto Lda
        L15:
            d41 r1 = r8.b
            g4 r2 = r1.a
            g4 r4 = r1.a
            boolean r2 = r2.a(r9)
            if (r2 != 0) goto L23
            goto Lda
        L23:
            java.lang.String r2 = r0.d
            java.lang.String r5 = r0.d
            tc0 r6 = r4.h
            java.lang.String r6 = r6.d
            boolean r2 = defpackage.ef0.J(r2, r6)
            if (r2 == 0) goto L33
            goto Lcb
        L33:
            jc0 r2 = r8.g
            if (r2 != 0) goto L39
            goto Lda
        L39:
            if (r10 == 0) goto Lda
            boolean r2 = r10.isEmpty()
            if (r2 == 0) goto L43
            goto Lda
        L43:
            java.util.Iterator r10 = r10.iterator()
        L47:
            boolean r2 = r10.hasNext()
            if (r2 == 0) goto Lda
            java.lang.Object r2 = r10.next()
            d41 r2 = (defpackage.d41) r2
            java.net.Proxy r6 = r2.b
            java.net.Proxy$Type r6 = r6.type()
            java.net.Proxy$Type r7 = java.net.Proxy.Type.DIRECT
            if (r6 != r7) goto L47
            java.net.Proxy r6 = r1.b
            java.net.Proxy$Type r6 = r6.type()
            if (r6 != r7) goto L47
            java.net.InetSocketAddress r6 = r1.c
            java.net.InetSocketAddress r2 = r2.c
            boolean r2 = defpackage.ef0.J(r6, r2)
            if (r2 == 0) goto L47
            javax.net.ssl.HostnameVerifier r10 = r9.d
            xt0 r1 = defpackage.xt0.a
            if (r10 == r1) goto L76
            goto Lda
        L76:
            byte[] r10 = defpackage.cl1.a
            tc0 r10 = r4.h
            int r0 = r0.e
            int r1 = r10.e
            if (r0 == r1) goto L81
            goto Lda
        L81:
            java.lang.String r10 = r10.d
            boolean r10 = defpackage.ef0.J(r5, r10)
            if (r10 == 0) goto L8a
            goto Lab
        L8a:
            boolean r10 = r8.k
            if (r10 != 0) goto Lda
            cb0 r10 = r8.e
            if (r10 == 0) goto Lda
            java.util.List r10 = r10.a()
            boolean r0 = r10.isEmpty()
            if (r0 != 0) goto Lda
            java.lang.Object r10 = r10.get(r3)
            r10.getClass()
            java.security.cert.X509Certificate r10 = (java.security.cert.X509Certificate) r10
            boolean r10 = defpackage.xt0.c(r5, r10)
            if (r10 == 0) goto Lda
        Lab:
            dg r9 = r9.e     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lda
            r9.getClass()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lda
            cb0 r8 = r8.e     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lda
            r8.getClass()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lda
            java.util.List r8 = r8.a()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lda
            r5.getClass()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lda
            r8.getClass()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lda
            java.util.Set r8 = r9.a     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lda
            java.util.Iterator r8 = r8.iterator()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lda
            boolean r9 = r8.hasNext()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lda
            if (r9 != 0) goto Lcd
        Lcb:
            r8 = 1
            return r8
        Lcd:
            java.lang.Object r8 = r8.next()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lda
            r8.getClass()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lda
            java.lang.ClassCastException r8 = new java.lang.ClassCastException     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lda
            r8.<init>()     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lda
            throw r8     // Catch: javax.net.ssl.SSLPeerUnverifiedException -> Lda
        Lda:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.k01.h(g4, java.util.List):boolean");
    }

    public final boolean i(boolean z) {
        long j;
        byte[] bArr = cl1.a;
        long nanoTime = System.nanoTime();
        Socket socket = this.c;
        socket.getClass();
        Socket socket2 = this.d;
        socket2.getClass();
        this.h.getClass();
        if (socket.isClosed() || socket2.isClosed() || socket2.isInputShutdown() || socket2.isOutputShutdown()) {
            return false;
        }
        jc0 jc0Var = this.g;
        if (jc0Var != null) {
            synchronized (jc0Var) {
                if (jc0Var.u) {
                    return false;
                }
                if (jc0Var.C < jc0Var.B) {
                    if (nanoTime >= jc0Var.D) {
                        return false;
                    }
                }
                return true;
            }
        }
        synchronized (this) {
            j = nanoTime - this.q;
        }
        if (j < 10000000000L || !z) {
            return true;
        }
        try {
            int soTimeout = socket2.getSoTimeout();
            try {
                socket2.setSoTimeout(1);
                return !r4.g();
            } finally {
                socket2.setSoTimeout(soTimeout);
            }
        } catch (SocketTimeoutException unused) {
            return true;
        } catch (IOException unused2) {
            return false;
        }
    }

    public final xz j(zt0 zt0Var, l01 l01Var) {
        int i = l01Var.g;
        Socket socket = this.d;
        socket.getClass();
        d01 d01Var = this.h;
        d01Var.getClass();
        c01 c01Var = this.i;
        c01Var.getClass();
        jc0 jc0Var = this.g;
        if (jc0Var != null) {
            return new kc0(zt0Var, this, l01Var, jc0Var);
        }
        socket.setSoTimeout(i);
        d01Var.p.o().g(i);
        c01Var.p.o().g(l01Var.h);
        return new yb0(zt0Var, this, d01Var, c01Var);
    }

    public final synchronized void k() {
        this.j = true;
    }

    public final void l() {
        Socket socket = this.d;
        socket.getClass();
        d01 d01Var = this.h;
        d01Var.getClass();
        c01 c01Var = this.i;
        c01Var.getClass();
        socket.setSoTimeout(0);
        ke1 ke1Var = ke1.h;
        ke1Var.getClass();
        d8 d8Var = new d8();
        d8Var.a = ke1Var;
        d8Var.f = bc0.a;
        String str = this.b.a.h.d;
        str.getClass();
        d8Var.b = socket;
        d8Var.c = cl1.f + ' ' + str;
        d8Var.d = d01Var;
        d8Var.e = c01Var;
        d8Var.f = this;
        jc0 jc0Var = new jc0(d8Var);
        this.g = jc0Var;
        g81 g81Var = jc0.O;
        this.o = (g81Var.a & 16) != 0 ? g81Var.b[4] : DescriptorProtos.Edition.EDITION_MAX_VALUE;
        rc0 rc0Var = jc0Var.L;
        synchronized (rc0Var) {
            try {
                if (rc0Var.s) {
                    throw new IOException("closed");
                }
                Logger logger = rc0.u;
                if (logger.isLoggable(Level.FINE)) {
                    logger.fine(cl1.h(">> CONNECTION " + zb0.a.g(), new Object[0]));
                }
                rc0Var.p.I(zb0.a);
                rc0Var.p.flush();
            } finally {
            }
        }
        rc0 rc0Var2 = jc0Var.L;
        g81 g81Var2 = jc0Var.E;
        synchronized (rc0Var2) {
            try {
                g81Var2.getClass();
                if (rc0Var2.s) {
                    throw new IOException("closed");
                }
                rc0Var2.j(0, Integer.bitCount(g81Var2.a) * 6, 4, 0);
                int i = 0;
                while (i < 10) {
                    boolean z = true;
                    if (((1 << i) & g81Var2.a) == 0) {
                        z = false;
                    }
                    if (z) {
                        rc0Var2.p.writeShort(i != 4 ? i != 7 ? i : 4 : 3);
                        rc0Var2.p.writeInt(g81Var2.b[i]);
                    }
                    i++;
                }
                rc0Var2.p.flush();
            } finally {
            }
        }
        if (jc0Var.E.a() != 65535) {
            jc0Var.L.w(0, r9 - 65535);
        }
        ke1Var.e().c(new hc0(jc0Var.r, 2, jc0Var.M), 0L);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Connection{");
        d41 d41Var = this.b;
        sb.append(d41Var.a.h.d);
        sb.append(':');
        sb.append(d41Var.a.h.e);
        sb.append(", proxy=");
        sb.append(d41Var.b);
        sb.append(" hostAddress=");
        sb.append(d41Var.c);
        sb.append(" cipherSuite=");
        cb0 cb0Var = this.e;
        sb.append(cb0Var != null ? cb0Var.b : "none");
        sb.append(" protocol=");
        sb.append(this.f);
        sb.append('}');
        return sb.toString();
    }
}
