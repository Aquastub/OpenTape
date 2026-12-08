package defpackage;

import android.os.Bundle;
import com.android.billingclient.api.BillingProgramReportingDetails;
import com.android.billingclient.api.BillingProgramReportingDetailsListener;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.q;
import com.android.billingclient.api.r;
import com.android.billingclient.api.zzdc;
import com.google.android.gms.internal.play_billing.zzab;
import com.google.android.gms.internal.play_billing.zzc;
import com.google.android.gms.internal.play_billing.zzdx;
import com.google.android.gms.internal.play_billing.zzjs;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class op extends zzab {
    public final BillingProgramReportingDetailsListener p;
    public final int q;
    public final int r;
    public final ExecutorService s;
    public final bu1 t;

    public op(BillingProgramReportingDetailsListener billingProgramReportingDetailsListener, int i, fr1 fr1Var, int i2, ExecutorService executorService) {
        billingProgramReportingDetailsListener.getClass();
        this.p = billingProgramReportingDetailsListener;
        this.q = i;
        this.t = fr1Var;
        this.r = i2;
        this.s = executorService;
    }

    @Override // com.google.android.gms.internal.play_billing.zzac
    public final void L4(Bundle bundle) {
        BillingProgramReportingDetailsListener billingProgramReportingDetailsListener = this.p;
        int i = this.r;
        bu1 bu1Var = this.t;
        if (bundle == null) {
            BillingResult billingResult = q.h;
            fu1.O(zzjs.NULL_BUNDLE_FROM_DELEGATE_TO_BACKEND_SERVICE_CALL, billingResult, bu1Var, 35, i);
            billingProgramReportingDetailsListener.onCreateBillingProgramReportingDetailsResponse(billingResult, null);
            return;
        }
        BillingResult a = r.a(bundle, "CreateBillingProgramReportingDetailsDelegateToBackendCallback", 35, bu1Var, i);
        if (billingProgramReportingDetailsListener == null) {
            fu1.O(zzjs.NULL_LISTENER_IN_DELEGATE_TO_BACKEND_CALLBACK, a, bu1Var, 35, i);
            return;
        }
        if (a.getResponseCode() != 0) {
            billingProgramReportingDetailsListener.onCreateBillingProgramReportingDetailsResponse(a, null);
            return;
        }
        try {
            byte[] byteArray = bundle.getByteArray("RESPONSE_DATA");
            if (byteArray == null) {
                throw new Exception("Response data is null");
            }
            billingProgramReportingDetailsListener.onCreateBillingProgramReportingDetailsResponse(a, new BillingProgramReportingDetails(zzdx.r(byteArray).s().s(), this.q));
        } catch (Exception e) {
            zzc.j("CreateBillingProgramReportingDetailsDelegateToBackendCallback", "Got a JSON exception trying to decode billing program reporting details.");
            BillingResult billingResult2 = q.h;
            fu1.P(zzjs.ERROR_DECODING_DELEGATE_TO_BACKEND_RESPONSE_DATA, billingResult2, this.t, 35, this.r, zzdc.zza(e));
            billingProgramReportingDetailsListener.onCreateBillingProgramReportingDetailsResponse(billingResult2, null);
        }
    }
}
