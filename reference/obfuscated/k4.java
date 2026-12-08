package defpackage;

import android.app.Activity;
import android.util.Log;
import com.google.android.gms.internal.consent_sdk.zzj;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.FormError;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k4 implements ConsentForm.OnConsentFormDismissedListener {
    public final /* synthetic */ zzj a;
    public final /* synthetic */ Activity b;
    public final /* synthetic */ p4 c;

    public /* synthetic */ k4(zzj zzjVar, Activity activity, p4 p4Var) {
        this.a = zzjVar;
        this.b = activity;
        this.c = p4Var;
    }

    @Override // com.google.android.ump.ConsentForm.OnConsentFormDismissedListener
    public final void a(FormError formError) {
        if (formError != null) {
            Log.w("AdsManager", "Consent form: " + formError.a);
        }
        if (this.a.a()) {
            z4.d(this.b);
        }
        this.c.run();
    }
}
