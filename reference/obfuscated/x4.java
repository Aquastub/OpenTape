package defpackage;

import android.util.Log;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.FullScreenContentCallback;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class x4 extends FullScreenContentCallback {
    public final String a;

    public x4(String str) {
        this.a = str;
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void a() {
        z4.l = false;
        d(true);
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void b(AdError adError) {
        z4.l = false;
        Log.w("AdsManager", this.a + " show failed: " + adError.b);
        d(false);
    }

    @Override // com.google.android.gms.ads.FullScreenContentCallback
    public final void c() {
        z4.l = true;
        e();
    }

    public abstract void d(boolean z);

    public void e() {
    }
}
