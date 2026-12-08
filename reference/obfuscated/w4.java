package defpackage;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.interstitial.InterstitialAdLoadCallback;
import com.google.android.gms.internal.ads.zzbtp;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class w4 extends InterstitialAdLoadCallback {
    public final /* synthetic */ Context a;

    public w4(Context context) {
        this.a = context;
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void a(LoadAdError loadAdError) {
        z4.j = false;
        z4.a = null;
        Log.w("AdsManager", "Interstitial load failed: " + loadAdError.b);
        int i = z4.f + 1;
        z4.f = i;
        z4.a("Interstitial", loadAdError, i, new u4(this.a, 1));
    }

    @Override // com.google.android.gms.ads.AdLoadCallback
    public final void b(Object obj) {
        z4.j = false;
        z4.a = (zzbtp) ((InterstitialAd) obj);
        z4.f = 0;
    }
}
