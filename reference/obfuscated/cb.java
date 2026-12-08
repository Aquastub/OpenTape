package defpackage;

import com.android.billingclient.api.AcknowledgePurchaseResponseListener;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.PurchasesResponseListener;
import com.superwall.sdk.store.AutomaticPurchaseController;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class cb implements PurchasesResponseListener, AcknowledgePurchaseResponseListener {
    public final /* synthetic */ xj p;

    public /* synthetic */ cb(xj xjVar) {
        this.p = xjVar;
    }

    @Override // com.android.billingclient.api.AcknowledgePurchaseResponseListener
    public void onAcknowledgePurchaseResponse(BillingResult billingResult) {
        AutomaticPurchaseController.acknowledgePurchase_gIAlu_s$lambda$31(this.p, billingResult);
    }

    @Override // com.android.billingclient.api.PurchasesResponseListener
    public void onQueryPurchasesResponse(BillingResult billingResult, List list) {
        AutomaticPurchaseController.queryPurchasesOfType_gIAlu_s$lambda$26(this.p, billingResult, list);
    }
}
