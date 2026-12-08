package defpackage;

import android.webkit.WebView;
import com.superwall.sdk.models.paywall.PaywallWebviewUrl;
import com.superwall.sdk.paywall.view.webview.SWWebView;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j41 implements o80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ SWWebView q;

    public /* synthetic */ j41(SWWebView sWWebView, int i) {
        this.p = i;
        this.q = sWWebView;
    }

    @Override // defpackage.o80
    public final Object invoke(Object obj) {
        ak1 onPageStartedPreloadHook$lambda$6;
        ak1 loadPaywallWithFallbackUrl$lambda$9;
        int i = this.p;
        SWWebView sWWebView = this.q;
        switch (i) {
            case 0:
                onPageStartedPreloadHook$lambda$6 = SWWebView.onPageStartedPreloadHook$lambda$6(sWWebView, (WebView) obj);
                return onPageStartedPreloadHook$lambda$6;
            default:
                loadPaywallWithFallbackUrl$lambda$9 = SWWebView.loadPaywallWithFallbackUrl$lambda$9(sWWebView, (PaywallWebviewUrl) obj);
                return loadPaywallWithFallbackUrl$lambda$9;
        }
    }
}
