package defpackage;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import com.superwall.sdk.paywall.view.webview.SWWebView;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class m41 implements s80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ SWWebView q;

    public /* synthetic */ m41(SWWebView sWWebView, int i) {
        this.p = i;
        this.q = sWWebView;
    }

    @Override // defpackage.s80
    public final Object invoke(Object obj, Object obj2) {
        ak1 loadPaywallWithFallbackUrl$lambda$11;
        ak1 loadUrl$lambda$12;
        int i = this.p;
        SWWebView sWWebView = this.q;
        WebView webView = (WebView) obj;
        RenderProcessGoneDetail renderProcessGoneDetail = (RenderProcessGoneDetail) obj2;
        switch (i) {
            case 0:
                loadPaywallWithFallbackUrl$lambda$11 = SWWebView.loadPaywallWithFallbackUrl$lambda$11(sWWebView, webView, renderProcessGoneDetail);
                return loadPaywallWithFallbackUrl$lambda$11;
            default:
                loadUrl$lambda$12 = SWWebView.loadUrl$lambda$12(sWWebView, webView, renderProcessGoneDetail);
                return loadUrl$lambda$12;
        }
    }
}
