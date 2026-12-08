package defpackage;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.SocketAddress;
import java.net.URI;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ot0 extends ProxySelector {
    public static final ot0 a = new ot0();

    @Override // java.net.ProxySelector
    public final List select(URI uri) {
        if (uri != null) {
            return xc.I(Proxy.NO_PROXY);
        }
        t0.k("uri must not be null");
        return null;
    }

    @Override // java.net.ProxySelector
    public final void connectFailed(URI uri, SocketAddress socketAddress, IOException iOException) {
    }
}
