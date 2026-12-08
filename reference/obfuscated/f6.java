package defpackage;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.io.IOException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class f6 extends mw0 {
    public static final boolean e;
    public final ArrayList c;
    public final ri d;

    static {
        boolean z = false;
        if (po.l() && Build.VERSION.SDK_INT < 30) {
            z = true;
        }
        e = z;
    }

    public f6() {
        ua1 ua1Var;
        Method method;
        Method method2;
        Method method3 = null;
        try {
            Class<?> cls = Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketImpl"));
            Class.forName("com.android.org.conscrypt".concat(".OpenSSLSocketFactoryImpl"));
            Class.forName("com.android.org.conscrypt".concat(".SSLParametersImpl"));
            ua1Var = new ua1(cls);
        } catch (Exception e2) {
            mw0.a.getClass();
            mw0.i(5, "unable to load android socket classes", e2);
            ua1Var = null;
        }
        int i = 0;
        ArrayList h0 = na.h0(new w91[]{ua1Var, new mu(g6.f), new mu(ul.a), new mu(vc.a)});
        ArrayList arrayList = new ArrayList();
        int size = h0.size();
        while (i < size) {
            Object obj = h0.get(i);
            i++;
            if (((w91) obj).isSupported()) {
                arrayList.add(obj);
            }
        }
        this.c = arrayList;
        try {
            Class<?> cls2 = Class.forName("dalvik.system.CloseGuard");
            Method method4 = cls2.getMethod("get", null);
            method2 = cls2.getMethod("open", String.class);
            method = cls2.getMethod("warnIfOpen", null);
            method3 = method4;
        } catch (Exception unused) {
            method = null;
            method2 = null;
        }
        this.d = new ri(method3, method2, method);
    }

    @Override // defpackage.mw0
    public final sc b(X509TrustManager x509TrustManager) {
        X509TrustManagerExtensions x509TrustManagerExtensions;
        try {
            x509TrustManagerExtensions = new X509TrustManagerExtensions(x509TrustManager);
        } catch (IllegalArgumentException unused) {
            x509TrustManagerExtensions = null;
        }
        x5 x5Var = x509TrustManagerExtensions != null ? new x5(x509TrustManager, x509TrustManagerExtensions) : null;
        return x5Var != null ? x5Var : new pb(c(x509TrustManager));
    }

    @Override // defpackage.mw0
    public final xh1 c(X509TrustManager x509TrustManager) {
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new e6(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.c(x509TrustManager);
        }
    }

    @Override // defpackage.mw0
    public final void d(SSLSocket sSLSocket, String str, List list) {
        Object obj;
        list.getClass();
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
            if (((w91) obj).a(sSLSocket)) {
                break;
            }
        }
        w91 w91Var = (w91) obj;
        if (w91Var != null) {
            w91Var.c(sSLSocket, str, list);
        }
    }

    @Override // defpackage.mw0
    public final void e(Socket socket, InetSocketAddress inetSocketAddress, int i) {
        inetSocketAddress.getClass();
        try {
            socket.connect(inetSocketAddress, i);
        } catch (ClassCastException e2) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e2;
            }
            throw new IOException("Exception in connect", e2);
        }
    }

    @Override // defpackage.mw0
    public final String f(SSLSocket sSLSocket) {
        Object obj;
        ArrayList arrayList = this.c;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i);
            i++;
            if (((w91) obj).a(sSLSocket)) {
                break;
            }
        }
        w91 w91Var = (w91) obj;
        if (w91Var != null) {
            return w91Var.b(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.mw0
    public final Object g() {
        ri riVar = this.d;
        riVar.getClass();
        Method method = riVar.a;
        if (method != null) {
            try {
                Object invoke = method.invoke(null, null);
                Method method2 = riVar.b;
                method2.getClass();
                method2.invoke(invoke, "response.body().close()");
                return invoke;
            } catch (Exception unused) {
            }
        }
        return null;
    }

    @Override // defpackage.mw0
    public final boolean h(String str) {
        str.getClass();
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }

    @Override // defpackage.mw0
    public final void j(Object obj, String str) {
        ri riVar = this.d;
        riVar.getClass();
        if (obj != null) {
            try {
                Method method = riVar.c;
                method.getClass();
                method.invoke(obj, null);
                return;
            } catch (Exception unused) {
            }
        }
        mw0.i(5, str, null);
    }
}
