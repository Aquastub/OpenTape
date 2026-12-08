package defpackage;

import android.view.ViewGroup;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import com.google.protobuf.CodedOutputStream;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class p7 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ z7 q;

    public /* synthetic */ p7(z7 z7Var, int i) {
        this.p = i;
        this.q = z7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewGroup viewGroup;
        int i = this.p;
        z7 z7Var = this.q;
        switch (i) {
            case 0:
                if ((z7Var.n0 & 1) != 0) {
                    z7Var.w(0);
                }
                if ((z7Var.n0 & CodedOutputStream.DEFAULT_BUFFER_SIZE) != 0) {
                    z7Var.w(FacebookMediationAdapter.ERROR_MAPPING_NATIVE_ASSETS);
                }
                z7Var.m0 = false;
                z7Var.n0 = 0;
                break;
            default:
                z7Var.L.showAtLocation(z7Var.K, 55, 0, 0);
                gn1 gn1Var = z7Var.N;
                if (gn1Var != null) {
                    gn1Var.b();
                }
                if (!z7Var.O || (viewGroup = z7Var.P) == null || !viewGroup.isLaidOut()) {
                    z7Var.K.setAlpha(1.0f);
                    z7Var.K.setVisibility(0);
                    break;
                } else {
                    z7Var.K.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                    gn1 a = pm1.a(z7Var.K);
                    a.a(1.0f);
                    z7Var.N = a;
                    a.d(new r7(this, 0));
                    break;
                }
        }
    }
}
