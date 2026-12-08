package defpackage;

import android.os.Bundle;
import com.android.billingclient.api.BillingChoiceInfo;
import com.android.billingclient.api.BillingChoiceInfoResponseListener;
import com.android.billingclient.api.BillingConfig;
import com.android.billingclient.api.BillingConfigResponseListener;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.q;
import com.android.billingclient.api.r;
import com.android.billingclient.api.zzdc;
import com.google.android.gms.internal.play_billing.zzab;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzea;
import com.google.android.gms.internal.play_billing.zzed;
import com.google.android.gms.internal.play_billing.zzjs;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class cu1 extends zzab {
    public final /* synthetic */ int p = 0;
    public final bu1 q;
    public final int r;
    public final Object s;

    public cu1(BillingConfigResponseListener billingConfigResponseListener, fr1 fr1Var, int i) {
        billingConfigResponseListener.getClass();
        this.s = billingConfigResponseListener;
        this.q = fr1Var;
        this.r = i;
    }

    @Override // com.google.android.gms.internal.play_billing.zzac
    public final void L4(Bundle bundle) {
        int i = this.p;
        Object obj = this.s;
        zzjs zzjsVar = zzjs.NULL_BUNDLE_FROM_DELEGATE_TO_BACKEND_SERVICE_CALL;
        bu1 bu1Var = this.q;
        int i2 = this.r;
        switch (i) {
            case 0:
                BillingChoiceInfoResponseListener billingChoiceInfoResponseListener = (BillingChoiceInfoResponseListener) obj;
                if (bundle == null) {
                    BillingResult billingResult = q.h;
                    fu1.O(zzjsVar, billingResult, bu1Var, 40, i2);
                    billingChoiceInfoResponseListener.onBillingChoiceInfoResponse(billingResult, null);
                    return;
                }
                BillingResult a = r.a(bundle, "GetBillingChoiceInfoDelegateToBackendCallback", 40, bu1Var, i2);
                if (a.getResponseCode() != 0) {
                    billingChoiceInfoResponseListener.onBillingChoiceInfoResponse(a, null);
                    return;
                }
                try {
                    byte[] byteArray = bundle.getByteArray("RESPONSE_DATA");
                    if (byteArray == null) {
                        throw new IllegalArgumentException("Response data is null");
                    }
                    zzea r = zzea.r(byteArray);
                    billingChoiceInfoResponseListener.onBillingChoiceInfoResponse(a, new BillingChoiceInfo(r.s(), r.t()));
                    return;
                } catch (Exception e) {
                    zzc.k("GetBillingChoiceInfoDelegateToBackendCallback", "Got an exception trying to decode BillingChoiceInfo. \n Exception: ", e);
                    BillingResult billingResult2 = q.h;
                    fu1.P(zzjs.ERROR_DECODING_DELEGATE_TO_BACKEND_RESPONSE_DATA, billingResult2, this.q, 40, this.r, zzdc.zza(e));
                    billingChoiceInfoResponseListener.onBillingChoiceInfoResponse(billingResult2, null);
                    return;
                }
            default:
                if (bundle == null) {
                    BillingResult billingResult3 = q.h;
                    fu1.O(zzjsVar, billingResult3, bu1Var, 29, i2);
                    z0(billingResult3);
                    return;
                }
                BillingResult a2 = r.a(bundle, "GetBillingConfigDelegateToBackendCallback", 29, bu1Var, i2);
                if (a2.getResponseCode() != 0) {
                    z0(a2);
                    return;
                }
                try {
                    byte[] byteArray2 = bundle.getByteArray("RESPONSE_DATA");
                    if (byteArray2 == null) {
                        throw new IllegalArgumentException("Response data is null");
                    }
                    ((BillingConfigResponseListener) obj).onBillingConfigResponse(a2, new BillingConfig(zzed.r(byteArray2).s(), 0));
                    return;
                } catch (Exception e2) {
                    zzc.k("GetBillingConfigDelegateToBackendCallback", "Got a JSON exception trying to decode BillingConfig. \n Exception: ", e2);
                    BillingResult billingResult4 = q.h;
                    fu1.P(zzjs.ERROR_DECODING_DELEGATE_TO_BACKEND_RESPONSE_DATA, billingResult4, this.q, 29, this.r, zzdc.zza(e2));
                    z0(billingResult4);
                    return;
                }
        }
    }

    public void z0(BillingResult billingResult) {
        BillingConfigResponseListener billingConfigResponseListener = (BillingConfigResponseListener) this.s;
        if (billingConfigResponseListener != null) {
            billingConfigResponseListener.onBillingConfigResponse(billingResult, null);
        } else {
            fu1.O(zzjs.NULL_LISTENER_IN_DELEGATE_TO_BACKEND_CALLBACK, billingResult, this.q, 29, this.r);
        }
    }

    public cu1(BillingChoiceInfoResponseListener billingChoiceInfoResponseListener, fr1 fr1Var, int i) {
        this.s = billingChoiceInfoResponseListener;
        this.q = fr1Var;
        this.r = i;
    }
}
