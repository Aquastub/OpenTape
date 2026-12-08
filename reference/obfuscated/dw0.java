package defpackage;

import com.superwall.sdk.config.options.PaywallOptions;
import com.superwall.sdk.paywall.view.PaywallView;
import com.superwall.sdk.paywall.view.SuperwallPaywallActivity$setupActivityWithView$1;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dw0 implements d80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ PaywallView q;

    public /* synthetic */ dw0(PaywallView paywallView, int i) {
        this.p = i;
        this.q = paywallView;
    }

    @Override // defpackage.d80
    public final Object invoke() {
        PaywallOptions recreateWebview$lambda$16;
        boolean handleOnBackPressed$lambda$1;
        int i = this.p;
        PaywallView paywallView = this.q;
        switch (i) {
            case 0:
                recreateWebview$lambda$16 = PaywallView.recreateWebview$lambda$16(paywallView);
                return recreateWebview$lambda$16;
            default:
                handleOnBackPressed$lambda$1 = SuperwallPaywallActivity$setupActivityWithView$1.handleOnBackPressed$lambda$1(paywallView);
                return Boolean.valueOf(handleOnBackPressed$lambda$1);
        }
    }
}
