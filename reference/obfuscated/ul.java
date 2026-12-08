package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ul implements w91 {
    public static final tl a = new tl();

    @Override // defpackage.w91
    public final boolean a(SSLSocket sSLSocket) {
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // defpackage.w91
    public final String b(SSLSocket sSLSocket) {
        if (a(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.w91
    public final void c(SSLSocket sSLSocket, String str, List list) {
        list.getClass();
        if (a(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            mw0 mw0Var = mw0.a;
            Conscrypt.setApplicationProtocols(sSLSocket, (String[]) po.g(list).toArray(new String[0]));
        }
    }

    @Override // defpackage.w91
    public final boolean isSupported() {
        boolean z = sl.d;
        return sl.d;
    }
}
