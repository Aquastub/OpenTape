package defpackage;

import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class b2 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ ActionBarOverlayLayout q;

    public /* synthetic */ b2(ActionBarOverlayLayout actionBarOverlayLayout, int i) {
        this.p = i;
        this.q = actionBarOverlayLayout;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        ActionBarOverlayLayout actionBarOverlayLayout = this.q;
        switch (i) {
            case 0:
                actionBarOverlayLayout.a();
                actionBarOverlayLayout.O = actionBarOverlayLayout.s.animate().translationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setListener(actionBarOverlayLayout.P);
                break;
            default:
                actionBarOverlayLayout.a();
                actionBarOverlayLayout.O = actionBarOverlayLayout.s.animate().translationY(-actionBarOverlayLayout.s.getHeight()).setListener(actionBarOverlayLayout.P);
                break;
        }
    }
}
