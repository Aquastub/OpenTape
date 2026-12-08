package defpackage;

import android.util.Log;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;

/* loaded from: classes2.dex */
public final class at1 extends WebViewClient {
    public final /* synthetic */ ct1 a;

    public at1(ct1 ct1Var) {
        this.a = ct1Var;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        Log.w("NativeBridge", "WebView renderer gone: " + renderProcessGoneDetail.toString() + "for WebView: " + webView);
        ct1 ct1Var = this.a;
        if (ct1Var.e() == webView) {
            Log.w("NativeBridge", "Deallocating the Native bridge as it is unusable. No further events will be generated for this session.");
            ct1Var.b = new ys1(null);
        }
        webView.destroy();
        return true;
    }
}
