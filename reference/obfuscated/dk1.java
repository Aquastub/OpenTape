package defpackage;

import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.UnityAds;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dk1 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ IUnityAdsInitializationListener q;
    public final /* synthetic */ Throwable r;

    public /* synthetic */ dk1(IUnityAdsInitializationListener iUnityAdsInitializationListener, Throwable th, int i) {
        this.p = i;
        this.q = iUnityAdsInitializationListener;
        this.r = th;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        Throwable th = this.r;
        IUnityAdsInitializationListener iUnityAdsInitializationListener = this.q;
        switch (i) {
            case 0:
                UnityAds.initialize$lambda$9$lambda$8$lambda$7(iUnityAdsInitializationListener, th);
                break;
            default:
                UnityAds.initialize$lambda$4$lambda$3$lambda$2(iUnityAdsInitializationListener, th);
                break;
        }
    }
}
