package defpackage;

import com.facebook.ads.AudienceNetworkAds;
import com.facebook.ads.internal.dynamicloading.DynamicLoaderFactory;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ix implements Runnable {
    public final /* synthetic */ AudienceNetworkAds.InitListener p;
    public final /* synthetic */ Throwable q;

    public ix(AudienceNetworkAds.InitListener initListener, Throwable th) {
        this.p = initListener;
        this.q = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        AudienceNetworkAds.InitResult createErrorInitResult;
        createErrorInitResult = DynamicLoaderFactory.createErrorInitResult(this.q);
        this.p.onInitialized(createErrorInitResult);
    }
}
