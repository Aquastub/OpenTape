package defpackage;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import javax.net.ssl.SSLSocket;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class g6 implements w91 {
    public static final wa f = new wa(18);
    public final Class a;
    public final Method b;
    public final Method c;
    public final Method d;
    public final Method e;

    public g6(Class cls) {
        this.a = cls;
        Method declaredMethod = cls.getDeclaredMethod("setUseSessionTickets", Boolean.TYPE);
        declaredMethod.getClass();
        this.b = declaredMethod;
        this.c = cls.getMethod("setHostname", String.class);
        this.d = cls.getMethod("getAlpnSelectedProtocol", null);
        this.e = cls.getMethod("setAlpnProtocols", byte[].class);
    }

    @Override // defpackage.w91
    public final boolean a(SSLSocket sSLSocket) {
        return this.a.isInstance(sSLSocket);
    }

    @Override // defpackage.w91
    public final String b(SSLSocket sSLSocket) {
        if (this.a.isInstance(sSLSocket)) {
            try {
                byte[] bArr = (byte[]) this.d.invoke(sSLSocket, null);
                if (bArr != null) {
                    return new String(bArr, gh.a);
                }
            } catch (IllegalAccessException e) {
                t0.n(e);
                return null;
            } catch (InvocationTargetException e2) {
                Throwable cause = e2.getCause();
                if (!(cause instanceof NullPointerException) || !ef0.J(((NullPointerException) cause).getMessage(), "ssl == null")) {
                    t0.n(e2);
                    return null;
                }
            }
        }
        return null;
    }

    @Override // defpackage.w91
    public final void c(SSLSocket sSLSocket, String str, List list) {
        list.getClass();
        if (this.a.isInstance(sSLSocket)) {
            try {
                this.b.invoke(sSLSocket, Boolean.TRUE);
                if (str != null) {
                    this.c.invoke(sSLSocket, str);
                }
                Method method = this.e;
                mw0 mw0Var = mw0.a;
                method.invoke(sSLSocket, po.i(list));
            } catch (IllegalAccessException e) {
                t0.n(e);
            } catch (InvocationTargetException e2) {
                t0.n(e2);
            }
        }
    }

    @Override // defpackage.w91
    public final boolean isSupported() {
        boolean z = f6.e;
        return f6.e;
    }
}
