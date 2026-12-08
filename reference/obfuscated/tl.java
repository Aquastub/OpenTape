package defpackage;

import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class tl implements lu {
    @Override // defpackage.lu
    public final boolean a(SSLSocket sSLSocket) {
        return sl.d && Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // defpackage.lu
    public final w91 c(SSLSocket sSLSocket) {
        return new ul();
    }
}
