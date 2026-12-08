package defpackage;

import android.animation.Animator;
import android.widget.FrameLayout;
import com.superwall.sdk.billing.BillingError;
import com.superwall.sdk.billing.GetStoreProductsCallback;
import com.superwall.sdk.billing.GoogleBillingWrapper;
import com.superwall.sdk.paywall.presentation.PaywallCloseReason;
import com.superwall.sdk.paywall.presentation.internal.state.PaywallResult;
import com.superwall.sdk.paywall.view.InWindowPaywallHost;
import com.superwall.sdk.paywall.view.PaywallViewState;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ma0 implements o80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;

    public /* synthetic */ ma0(int i, Object obj, Object obj2, Object obj3) {
        this.p = i;
        this.q = obj;
        this.r = obj2;
        this.s = obj3;
    }

    @Override // defpackage.o80
    public final Object invoke(Object obj) {
        ak1 productsOfTypes$lambda$18$lambda$17;
        ak1 requestNotificationPermission$lambda$35$lambda$34;
        ak1 attachPopup$lambda$22;
        PaywallViewState _init_$lambda$0;
        int i = this.p;
        Object obj2 = this.s;
        Object obj3 = this.r;
        Object obj4 = this.q;
        switch (i) {
            case 0:
                productsOfTypes$lambda$18$lambda$17 = GoogleBillingWrapper.getProductsOfTypes$lambda$18$lambda$17((GoogleBillingWrapper) obj4, (AtomicBoolean) obj3, (GetStoreProductsCallback) obj2, (BillingError) obj);
                return productsOfTypes$lambda$18$lambda$17;
            case 1:
                requestNotificationPermission$lambda$35$lambda$34 = InWindowPaywallHost.requestNotificationPermission$lambda$35$lambda$34((w11) obj4, (o80) obj3, (InWindowPaywallHost) obj2, ((Boolean) obj).booleanValue());
                return requestNotificationPermission$lambda$35$lambda$34;
            case 2:
                attachPopup$lambda$22 = InWindowPaywallHost.attachPopup$lambda$22((Animator) obj4, (InWindowPaywallHost) obj3, (FrameLayout) obj2, (d80) obj);
                return attachPopup$lambda$22;
            default:
                _init_$lambda$0 = PaywallViewState.Updates.InitiateDismiss._init_$lambda$0((PaywallCloseReason) obj4, (PaywallResult) obj3, (d80) obj2, (PaywallViewState) obj);
                return _init_$lambda$0;
        }
    }
}
