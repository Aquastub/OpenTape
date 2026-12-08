package defpackage;

import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.webkit.WebView;
import java.io.FileInputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.logging.Logger;
import javax.net.ssl.SSLSocket;
import org.chromium.support_lib_boundary.ProfileStoreBoundaryInterface;
import org.chromium.support_lib_boundary.StaticsBoundaryInterface;
import org.chromium.support_lib_boundary.WebViewProviderBoundaryInterface;
import org.chromium.support_lib_boundary.WebkitToCompatConverterBoundaryInterface;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class wa implements io, yo1, i71, pf1, cq0, lu, z1 {
    public final /* synthetic */ int p;
    public static final wa q = new wa(0);
    public static final /* synthetic */ wa r = new wa(1);
    public static final wa s = new wa(2);
    public static final wa t = new wa(4);
    public static final String[] u = new String[0];
    public static final /* synthetic */ wa v = new wa(6);
    public static final wa w = new wa(7);
    public static final wa x = new wa(8);
    public static final wa y = new wa(9);
    public static final wa z = new wa(10);
    public static final wa A = new wa(11);
    public static final wa B = new wa(12);
    public static final wa C = new wa(13);
    public static final wa D = new wa(14);
    public static final wa E = new wa(15);
    public static final wa F = new wa(16);

    public wa(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.p = 28;
    }

    public static final ci g(wa waVar, String str) {
        ci ciVar = new ci(str);
        ci.d.put(str, ciVar);
        return ciVar;
    }

    public static final g31 h(g31 g31Var) {
        if ((g31Var != null ? g31Var.v : null) == null) {
            return g31Var;
        }
        f31 i = g31Var.i();
        i.g = null;
        return i.a();
    }

    public static void i(WebView webView, String str) {
        if (webView == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            webView.evaluateJavascript(str, null);
        } catch (IllegalStateException unused) {
            webView.loadUrl("javascript: " + str);
        }
    }

    public static rr j(i71 i71Var, u70 u70Var, List list, uo uoVar, d80 d80Var, int i) {
        rn rnVar = null;
        dp dpVar = u70Var;
        if ((i & 2) != 0) {
            dpVar = null;
        }
        int i2 = 4;
        if ((i & 4) != 0) {
            list = xy.p;
        }
        uoVar.getClass();
        j10 j10Var = new j10(i71Var, h10.q, d80Var);
        dp dpVar2 = dpVar;
        if (dpVar == null) {
            dpVar2 = new po(22);
        }
        return new rr(j10Var, xc.I(new og(list, rnVar, i2)), dpVar2, uoVar);
    }

    public static xd l(String str) {
        str.getClass();
        if (str.length() % 2 != 0) {
            t0.h("Unexpected hex string: ".concat(str));
            return null;
        }
        int length = str.length() / 2;
        byte[] bArr = new byte[length];
        for (int i = 0; i < length; i++) {
            int i2 = i * 2;
            bArr[i] = (byte) (sc.a(str.charAt(i2 + 1)) + (sc.a(str.charAt(i2)) << 4));
        }
        return new xd(bArr);
    }

    public static xd m(String str) {
        str.getClass();
        byte[] bytes = str.getBytes(gh.a);
        bytes.getClass();
        xd xdVar = new xd(bytes);
        xdVar.r = str;
        return xdVar;
    }

    public static boolean o(String str) {
        return ("Connection".equalsIgnoreCase(str) || "Keep-Alive".equalsIgnoreCase(str) || "Proxy-Authenticate".equalsIgnoreCase(str) || "Proxy-Authorization".equalsIgnoreCase(str) || "TE".equalsIgnoreCase(str) || "Trailers".equalsIgnoreCase(str) || "Transfer-Encoding".equalsIgnoreCase(str) || "Upgrade".equalsIgnoreCase(str)) ? false : true;
    }

    @Override // defpackage.lu
    public boolean a(SSLSocket sSLSocket) {
        return vb1.r0(sSLSocket.getClass().getName(), "com.google.android.gms.org.conscrypt.", false);
    }

    @Override // defpackage.lu
    public w91 c(SSLSocket sSLSocket) {
        Class<?> cls = sSLSocket.getClass();
        Class<?> cls2 = cls;
        while (!cls2.getSimpleName().equals("OpenSSLSocketImpl")) {
            cls2 = cls2.getSuperclass();
            if (cls2 == null) {
                throw new AssertionError("No OpenSSLSocketImpl superclass of socket of type " + cls);
            }
        }
        return new g6(cls2);
    }

    @Override // defpackage.yo1
    public WebViewProviderBoundaryInterface createWebView(WebView webView) {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // defpackage.pf1
    public of1 d() {
        return new of1(xq0.a());
    }

    @Override // defpackage.yo1
    public String[] e() {
        return u;
    }

    public void f(WebView webView, String str, Object... objArr) {
        String obj;
        if (webView != null) {
            StringBuilder sb = new StringBuilder(128);
            sb.append("if(window.omidBridge!==undefined){omidBridge.");
            sb.append(str);
            sb.append("(");
            if (objArr.length > 0) {
                for (Object obj2 : objArr) {
                    if (obj2 == null) {
                        obj = "null";
                    } else {
                        if (obj2 instanceof String) {
                            obj = obj2.toString();
                            if (!obj.startsWith("{")) {
                                sb.append('\"');
                                sb.append(obj);
                                sb.append('\"');
                            }
                        } else {
                            sb.append(obj2);
                        }
                        sb.append(",");
                    }
                    sb.append(obj);
                    sb.append(",");
                }
                sb.setLength(sb.length() - 1);
            }
            sb.append(")}");
            String sb2 = sb.toString();
            Handler handler = webView.getHandler();
            if (handler == null || Looper.myLooper() == handler.getLooper()) {
                i(webView, sb2);
            } else {
                handler.post(new k2(18, this, webView, sb2));
            }
        }
    }

    @Override // defpackage.i71
    public Object getDefaultValue() {
        return new qr0(true);
    }

    @Override // defpackage.yo1
    public ProfileStoreBoundaryInterface getProfileStore() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // defpackage.yo1
    public StaticsBoundaryInterface getStatics() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // defpackage.yo1
    public WebkitToCompatConverterBoundaryInterface getWebkitToCompatConverter() {
        throw new UnsupportedOperationException("This should never happen, if this method was called it means we're trying to reach into WebView APK code on an incompatible device. This most likely means the current method is being called too early, or is being called on start-up rather than lazily");
    }

    @Override // defpackage.cq0
    public boolean k(mp0 mp0Var) {
        return false;
    }

    public synchronized ci n(String str) {
        ci ciVar;
        try {
            str.getClass();
            LinkedHashMap linkedHashMap = ci.d;
            ciVar = (ci) linkedHashMap.get(str);
            if (ciVar == null) {
                ciVar = (ci) linkedHashMap.get(vb1.r0(str, "TLS_", false) ? "SSL_".concat(str.substring(4)) : vb1.r0(str, "SSL_", false) ? "TLS_".concat(str.substring(4)) : str);
                if (ciVar == null) {
                    ciVar = new ci(str);
                }
                linkedHashMap.put(str, ciVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return ciVar;
    }

    @Override // defpackage.i71
    public Object readFrom(InputStream inputStream, rn rnVar) {
        byte[] bArr;
        try {
            kx0 o = kx0.o((FileInputStream) inputStream);
            qr0 qr0Var = new qr0(false);
            gx0[] gx0VarArr = (gx0[]) Arrays.copyOf(new gx0[0], 0);
            qr0Var.b();
            if (gx0VarArr.length > 0) {
                gx0 gx0Var = gx0VarArr[0];
                throw null;
            }
            Map m = o.m();
            m.getClass();
            for (Map.Entry entry : m.entrySet()) {
                String str = (String) entry.getKey();
                ox0 ox0Var = (ox0) entry.getValue();
                str.getClass();
                ox0Var.getClass();
                int C2 = ox0Var.C();
                switch (C2 == 0 ? -1 : hx0.a[fo.A(C2)]) {
                    case -1:
                        throw new cp("Value case is null.", null);
                    case 0:
                    default:
                        te0.b();
                        return null;
                    case 1:
                        qr0Var.d(new fx0(str), Boolean.valueOf(ox0Var.t()));
                        break;
                    case 2:
                        qr0Var.d(new fx0(str), Float.valueOf(ox0Var.x()));
                        break;
                    case 3:
                        qr0Var.d(new fx0(str), Double.valueOf(ox0Var.w()));
                        break;
                    case 4:
                        qr0Var.d(new fx0(str), Integer.valueOf(ox0Var.y()));
                        break;
                    case 5:
                        qr0Var.d(new fx0(str), Long.valueOf(ox0Var.z()));
                        break;
                    case 6:
                        fx0 fx0Var = new fx0(str);
                        String A2 = ox0Var.A();
                        A2.getClass();
                        qr0Var.d(fx0Var, A2);
                        break;
                    case 7:
                        fx0 fx0Var2 = new fx0(str);
                        cf0 n = ox0Var.B().n();
                        n.getClass();
                        qr0Var.d(fx0Var2, fj.c1(n));
                        break;
                    case 8:
                        fx0 fx0Var3 = new fx0(str);
                        wd u2 = ox0Var.u();
                        int size = u2.size();
                        if (size == 0) {
                            bArr = df0.b;
                        } else {
                            byte[] bArr2 = new byte[size];
                            u2.f(size, bArr2);
                            bArr = bArr2;
                        }
                        bArr.getClass();
                        qr0Var.d(fx0Var3, bArr);
                        break;
                    case 9:
                        throw new cp("Value not set.", null);
                }
            }
            return new qr0(new LinkedHashMap(qr0Var.a()), true);
        } catch (if0 e) {
            throw new cp("Unable to parse preferences proto.", e);
        }
    }

    public String toString() {
        switch (this.p) {
            case 13:
                int i = xq0.q;
                return "TimeSource(System.nanoTime())";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.i71
    public Object writeTo(Object obj, OutputStream outputStream, rn rnVar) {
        y90 a;
        Map a2 = ((qr0) obj).a();
        ix0 n = kx0.n();
        for (Map.Entry entry : a2.entrySet()) {
            fx0 fx0Var = (fx0) entry.getKey();
            Object value = entry.getValue();
            String str = fx0Var.a;
            if (value instanceof Boolean) {
                nx0 D2 = ox0.D();
                boolean booleanValue = ((Boolean) value).booleanValue();
                D2.c();
                ox0.q((ox0) D2.q, booleanValue);
                a = D2.a();
            } else if (value instanceof Float) {
                nx0 D3 = ox0.D();
                float floatValue = ((Number) value).floatValue();
                D3.c();
                ox0.r((ox0) D3.q, floatValue);
                a = D3.a();
            } else if (value instanceof Double) {
                nx0 D4 = ox0.D();
                double doubleValue = ((Number) value).doubleValue();
                D4.c();
                ox0.o((ox0) D4.q, doubleValue);
                a = D4.a();
            } else if (value instanceof Integer) {
                nx0 D5 = ox0.D();
                int intValue = ((Number) value).intValue();
                D5.c();
                ox0.s((ox0) D5.q, intValue);
                a = D5.a();
            } else if (value instanceof Long) {
                nx0 D6 = ox0.D();
                long longValue = ((Number) value).longValue();
                D6.c();
                ox0.l((ox0) D6.q, longValue);
                a = D6.a();
            } else if (value instanceof String) {
                nx0 D7 = ox0.D();
                D7.c();
                ox0.m((ox0) D7.q, (String) value);
                a = D7.a();
            } else if (value instanceof Set) {
                nx0 D8 = ox0.D();
                lx0 o = mx0.o();
                o.c();
                mx0.l((mx0) o.q, (Set) value);
                D8.c();
                ox0.n((ox0) D8.q, (mx0) o.a());
                a = D8.a();
            } else {
                if (!(value instanceof byte[])) {
                    t0.o("PreferencesSerializer does not support type: ".concat(value.getClass().getName()));
                    return null;
                }
                nx0 D9 = ox0.D();
                byte[] bArr = (byte[]) value;
                wd e = wd.e(bArr, 0, bArr.length);
                D9.c();
                ox0.p((ox0) D9.q, e);
                a = D9.a();
            }
            n.getClass();
            str.getClass();
            n.c();
            kx0.l((kx0) n.q).put(str, (ox0) a);
        }
        kx0 kx0Var = (kx0) n.a();
        int a3 = kx0Var.a(null);
        Logger logger = aj.f;
        if (a3 > 4096) {
            a3 = 4096;
        }
        aj ajVar = new aj((vj1) outputStream, a3);
        kx0Var.b(ajVar);
        if (ajVar.d > 0) {
            ajVar.k();
        }
        return ak1.a;
    }

    public /* synthetic */ wa(int i) {
        this.p = i;
    }

    @Override // defpackage.cq0
    public void b(mp0 mp0Var, boolean z2) {
    }
}
