package defpackage;

import android.net.http.X509TrustManagerExtensions;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class r5 extends mw0 {
    public static final boolean d;
    public final ArrayList c;

    static {
        d = po.l() && Build.VERSION.SDK_INT >= 29;
    }

    public r5() {
        int i = 0;
        ArrayList h0 = na.h0(new w91[]{(!po.l() || Build.VERSION.SDK_INT < 29) ? null : new s5(), new mu(g6.f), new mu(ul.a), new mu(vc.a)});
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
    public final boolean h(String str) {
        str.getClass();
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }
}
