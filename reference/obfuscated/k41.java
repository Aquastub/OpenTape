package defpackage;

import android.app.Activity;
import com.superwall.sdk.paywall.view.webview.SWWebView;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k41 implements d80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ SWWebView q;

    public /* synthetic */ k41(SWWebView sWWebView, int i) {
        this.p = i;
        this.q = sWWebView;
    }

    @Override // defpackage.d80
    public final Object invoke() {
        Activity activity;
        ak1 loadPaywallWithFallbackUrl$lambda$10;
        int i = this.p;
        SWWebView sWWebView = this.q;
        switch (i) {
            case 0:
                activity = sWWebView.getActivity();
                return activity;
            default:
                loadPaywallWithFallbackUrl$lambda$10 = SWWebView.loadPaywallWithFallbackUrl$lambda$10(sWWebView);
                return loadPaywallWithFallbackUrl$lambda$10;
        }
    }
}
