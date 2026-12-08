package defpackage;

import com.unity3d.ads.IUnityAdsTokenListener;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ck1 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ IUnityAdsTokenListener q;

    public /* synthetic */ ck1(IUnityAdsTokenListener iUnityAdsTokenListener, int i) {
        this.p = i;
        this.q = iUnityAdsTokenListener;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        IUnityAdsTokenListener iUnityAdsTokenListener = this.q;
        switch (i) {
            case 0:
                iUnityAdsTokenListener.onUnityAdsTokenReady(null);
                break;
            default:
                iUnityAdsTokenListener.onUnityAdsTokenReady(null);
                break;
        }
    }
}
