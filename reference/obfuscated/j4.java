package defpackage;

import android.app.Activity;
import android.graphics.Bitmap;
import android.util.Log;
import com.google.android.gms.internal.consent_sdk.zzj;
import com.google.android.ump.ConsentInformation;
import com.google.android.ump.FormError;
import com.owner.tapee.MainActivity;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j4 implements ConsentInformation.OnConsentInfoUpdateFailureListener {
    public final /* synthetic */ Object p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ j4(Object obj, Object obj2, Object obj3, Object obj4) {
        this.p = obj;
        this.q = obj2;
        this.r = obj3;
        this.s = obj4;
    }

    public void a(Bitmap bitmap) {
        h21 h21Var = (h21) this.p;
        zm0 zm0Var = (zm0) this.q;
        t00 t00Var = (t00) this.r;
        lc lcVar = (lc) this.s;
        MainActivity mainActivity = zm0Var.p;
        byte[] bArr = MainActivity.U1;
        if (!mainActivity.f0(new gl(4, mainActivity, mainActivity.m1, bitmap))) {
            Log.w("Photo", "Executor chiuso, scatto scartato");
        }
        synchronized (h21Var) {
            synchronized (h21Var.j) {
                if (t00Var != null) {
                    try {
                        if (h21Var.j.contains(lcVar) && h21Var.g != null) {
                            h21Var.j.remove(lcVar);
                            t00Var.B(lcVar);
                            h21Var.d(lcVar);
                        }
                    } finally {
                    }
                }
            }
        }
    }

    @Override // com.google.android.ump.ConsentInformation.OnConsentInfoUpdateFailureListener
    public void e(FormError formError) {
        o4 o4Var = (o4) this.p;
        zzj zzjVar = (zzj) this.q;
        Activity activity = (Activity) this.r;
        p4 p4Var = (p4) this.s;
        z4.h.removeCallbacks(o4Var);
        Log.w("AdsManager", "Consent update failed: " + formError.a);
        if (zzjVar.a()) {
            z4.d(activity);
        }
        p4Var.run();
    }
}
