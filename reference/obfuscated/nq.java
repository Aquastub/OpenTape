package defpackage;

import android.content.Context;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.PurchasesUpdatedListener;
import com.superwall.sdk.billing.GoogleBillingWrapper;
import com.superwall.sdk.customercenter.CustomerCenterStrings;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nq implements o80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ Context q;

    public /* synthetic */ nq(Context context, int i) {
        this.p = i;
        this.q = context;
    }

    @Override // defpackage.o80
    public final Object invoke(Object obj) {
        String bundled$lambda$2;
        BillingClient _init_$lambda$0;
        int i = this.p;
        Context context = this.q;
        switch (i) {
            case 0:
                bundled$lambda$2 = CustomerCenterStrings.Companion.bundled$lambda$2(context, (String) obj);
                return bundled$lambda$2;
            default:
                _init_$lambda$0 = GoogleBillingWrapper._init_$lambda$0(context, (PurchasesUpdatedListener) obj);
                return _init_$lambda$0;
        }
    }
}
