package defpackage;

import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jv0 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ FrameLayout q;

    public /* synthetic */ jv0(FrameLayout frameLayout, int i) {
        this.p = i;
        this.q = frameLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        FrameLayout frameLayout = this.q;
        switch (i) {
            case 0:
                ViewGroup viewGroup = (ViewGroup) frameLayout.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(frameLayout);
                    break;
                }
                break;
            case 1:
                frameLayout.animate().alpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setDuration(200L).withEndAction(new jv0(frameLayout, 2));
                break;
            default:
                ViewGroup viewGroup2 = (ViewGroup) frameLayout.getParent();
                if (viewGroup2 != null) {
                    viewGroup2.removeView(frameLayout);
                    break;
                }
                break;
        }
    }
}
