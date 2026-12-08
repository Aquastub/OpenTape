package defpackage;

import android.util.Log;
import com.google.android.ump.ConsentForm;
import com.google.android.ump.FormError;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m4 implements ConsentForm.OnConsentFormDismissedListener {
    @Override // com.google.android.ump.ConsentForm.OnConsentFormDismissedListener
    public final void a(FormError formError) {
        if (formError != null) {
            Log.w("AdsManager", "Privacy options form: " + formError.a);
        }
    }
}
