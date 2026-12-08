package defpackage;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.superwall.sdk.billing.GoogleBillingWrapperKt;
import com.unity3d.ads.core.domain.WebViewScreenCapture;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class v4 extends RewardedAdLoadCallback {
    public final /* synthetic */ Context a;

    public v4(Context context) {
        this.a = context;
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void a(LoadAdError loadAdError) {
        z4.k = false;
        z4.b = null;
        Log.w("AdsManager", "Rewarded load failed: " + loadAdError.b);
        z4.r = Math.min(GoogleBillingWrapperKt.RECONNECT_TIMER_MAX_TIME_MILLISECONDS, WebViewScreenCapture.CACHE_TTL_MS << Math.min(z4.q, 3)) + SystemClock.elapsedRealtime();
        z4.q = z4.q + 1;
        y4 y4Var = z4.i;
        if (y4Var != null) {
            z4.i = null;
            z4.h.removeCallbacks((o4) y4Var.s);
            ((t2) y4Var.r).run();
        }
        int i = z4.g + 1;
        z4.g = i;
        z4.a("Rewarded", loadAdError, i, new u4(this.a, 0));
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void b(Object obj) {
        z4.k = false;
        z4.b = (RewardedAd) obj;
        z4.g = 0;
        z4.q = 0;
        z4.r = 0L;
        y4 y4Var = z4.i;
        if (y4Var == null) {
            return;
        }
        Activity activity = (Activity) y4Var.p;
        z4.i = null;
        z4.h.removeCallbacks((o4) y4Var.s);
        RewardedAd rewardedAd = z4.b;
        if (rewardedAd == null || z4.l || activity == null || activity.isFinishing() || activity.isDestroyed() || !iy0.x.u.i.d(mj0.s)) {
            ((t2) y4Var.r).run();
        } else {
            z4.k(activity, rewardedAd, (fy0) y4Var.q);
        }
    }
}
