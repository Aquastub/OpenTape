package defpackage;

import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkInitializer;
import com.google.android.material.textfield.TextInputLayout;
import com.unity3d.ads.core.domain.InternalLoadListener;
import com.unity3d.services.ads.UnityAdsImplementation;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class df1 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;

    public /* synthetic */ df1(Object obj, int i) {
        this.p = i;
        this.q = obj;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        Object obj = this.q;
        switch (i) {
            case 0:
                ((TextInputLayout) obj).s.requestLayout();
                break;
            case 1:
                ((j5) obj).dismiss();
                break;
            case 2:
                ((bi1) obj).e(0);
                break;
            case 3:
                UnityAdsImplementation.lambda$load$2((InternalLoadListener) obj);
                break;
            case 4:
                try {
                    ((am1) obj).W.prepareAsync();
                    break;
                } catch (Exception e) {
                    e.printStackTrace();
                    return;
                }
            default:
                WorkInitializer workInitializer = (WorkInitializer) obj;
                workInitializer.d.i(new n4(workInitializer, 26));
                break;
        }
    }
}
