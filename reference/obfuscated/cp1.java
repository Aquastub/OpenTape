package defpackage;

import android.view.View;
import androidx.appcompat.widget.ActionBarOverlayLayout;
import com.unity3d.services.UnityAdsConstants;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class cp1 extends vs {
    public final /* synthetic */ int w;
    public final /* synthetic */ fp1 x;

    public /* synthetic */ cp1(fp1 fp1Var, int i) {
        this.w = i;
        this.x = fp1Var;
    }

    @Override // defpackage.hn1
    public final void r() {
        View view;
        int i = this.w;
        fp1 fp1Var = this.x;
        switch (i) {
            case 0:
                if (fp1Var.o && (view = fp1Var.g) != null) {
                    view.setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    fp1Var.d.setTranslationY(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                }
                fp1Var.d.setVisibility(8);
                fp1Var.d.setTransitioning(false);
                fp1Var.t = null;
                n8 n8Var = fp1Var.k;
                if (n8Var != null) {
                    n8Var.b(fp1Var.j);
                    fp1Var.j = null;
                    fp1Var.k = null;
                }
                ActionBarOverlayLayout actionBarOverlayLayout = fp1Var.c;
                if (actionBarOverlayLayout != null) {
                    WeakHashMap weakHashMap = pm1.a;
                    actionBarOverlayLayout.requestApplyInsets();
                    break;
                }
                break;
            default:
                fp1Var.t = null;
                fp1Var.d.requestLayout();
                break;
        }
    }
}
