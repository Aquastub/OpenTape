package defpackage;

import com.android.billingclient.api.BillingConfig;
import com.android.billingclient.api.BillingConfigResponseListener;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.PurchasesResponseListener;
import com.superwall.sdk.billing.GoogleBillingWrapper;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ja0 implements BillingConfigResponseListener, PurchasesResponseListener {
    public final /* synthetic */ wj p;

    public /* synthetic */ ja0(wj wjVar) {
        this.p = wjVar;
    }

    @Override // com.android.billingclient.api.BillingConfigResponseListener
    public void onBillingConfigResponse(BillingResult billingResult, BillingConfig billingConfig) {
        GoogleBillingWrapper.getStorefrontCountryCode$lambda$23$lambda$22$lambda$21(this.p, billingResult, billingConfig);
    }

    @Override // com.android.billingclient.api.PurchasesResponseListener
    public void onQueryPurchasesResponse(BillingResult billingResult, List list) {
        GoogleBillingWrapper.queryType_gIAlu_s$lambda$34$lambda$33(this.p, billingResult, list);
    }
}
