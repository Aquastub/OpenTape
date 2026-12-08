package defpackage;

import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.services.ads.UnityAdsImplementation;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b61 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ IUnityAdsInitializationListener q;

    public /* synthetic */ b61(IUnityAdsInitializationListener iUnityAdsInitializationListener, int i) {
        this.p = i;
        this.q = iUnityAdsInitializationListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        IUnityAdsInitializationListener iUnityAdsInitializationListener = this.q;
        switch (i) {
            case 0:
                iUnityAdsInitializationListener.onInitializationComplete();
                break;
            default:
                UnityAdsImplementation.lambda$initialize$0(iUnityAdsInitializationListener);
                break;
        }
    }
}
