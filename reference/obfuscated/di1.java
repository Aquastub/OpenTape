package defpackage;

import android.view.View;
import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.ads.IUnityAdsLoadListener;
import com.unity3d.services.ads.UnityAdsImplementation;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class di1 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ di1(int i, Object obj, Object obj2) {
        this.p = i;
        this.q = obj;
        this.r = obj2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.p) {
            case 0:
                ii1 ii1Var = (ii1) this.q;
                View view = (View) this.r;
                if (!ii1Var.O) {
                    view.setAlpha(1.0f);
                    view.setScaleX(1.0f);
                    view.setScaleY(1.0f);
                    break;
                } else {
                    view.animate().alpha(1.0f).scaleX(1.0f).scaleY(1.0f).setDuration(180L).start();
                    break;
                }
            case 1:
                UnityAdsImplementation.lambda$load$1((IUnityAdsLoadListener) this.q, (String) this.r);
                break;
            case 2:
                zq1 zq1Var = (zq1) this.q;
                f81 f81Var = (f81) this.r;
                if (!(zq1Var.p.p instanceof n)) {
                    f81Var.j(zq1Var.s.getForegroundInfoAsync());
                    break;
                } else {
                    f81Var.cancel(true);
                    break;
                }
            default:
                es1 es1Var = (es1) this.q;
                ListenableFuture listenableFuture = (ListenableFuture) this.r;
                if (es1Var.F.p instanceof n) {
                    listenableFuture.cancel(true);
                    break;
                }
                break;
        }
    }
}
