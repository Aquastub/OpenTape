package defpackage;

import com.unity3d.services.UnityAdsConstants;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class yt0 {
    public y4 a = new y4(4);
    public io1 b = new io1(16);
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();
    public al1 e = new al1();
    public boolean f = true;
    public wa g;
    public boolean h;
    public boolean i;
    public wa j;
    public wa k;
    public ProxySelector l;
    public wa m;
    public SocketFactory n;
    public SSLSocketFactory o;
    public X509TrustManager p;
    public List q;
    public List r;
    public xt0 s;
    public dg t;
    public sc u;
    public int v;
    public int w;
    public int x;
    public long y;
    public u70 z;

    public yt0() {
        wa waVar = wa.q;
        this.g = waVar;
        this.h = true;
        this.i = true;
        this.j = wa.s;
        this.k = wa.t;
        this.m = waVar;
        SocketFactory socketFactory = SocketFactory.getDefault();
        socketFactory.getClass();
        this.n = socketFactory;
        this.q = zt0.Q;
        this.r = zt0.P;
        this.s = xt0.a;
        this.t = dg.c;
        this.v = UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS;
        this.w = UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS;
        this.x = UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS;
        this.y = 1024L;
    }
}
