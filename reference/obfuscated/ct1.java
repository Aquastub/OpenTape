package defpackage;

import android.os.Handler;
import android.text.TextUtils;
import android.webkit.WebView;
import com.unity3d.ads.core.domain.WebViewScreenCapture;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class ct1 extends a4 {
    public WebView f;
    public Long g;
    public final Map h;

    public ct1(String str, Map map) {
        super(str);
        this.g = null;
        this.h = map;
    }

    @Override // defpackage.a4
    public final void a(zs1 zs1Var, y3 y3Var) {
        JSONObject jSONObject = new JSONObject();
        Map unmodifiableMap = Collections.unmodifiableMap(y3Var.d);
        Iterator it = unmodifiableMap.keySet().iterator();
        if (!it.hasNext()) {
            b(zs1Var, y3Var, jSONObject);
        } else {
            unmodifiableMap.get((String) it.next()).getClass();
            te0.y();
        }
    }

    @Override // defpackage.a4
    public final void d() {
        super.d();
        new Handler().postDelayed(new ab(this), Math.max(4000 - (this.g == null ? 4000L : (System.nanoTime() - this.g.longValue()) / 1000000), WebViewScreenCapture.CACHE_TTL_MS));
        this.f = null;
    }

    @Override // defpackage.a4
    public final void f() {
        WebView webView = new WebView(nt1.b.a);
        this.f = webView;
        webView.getSettings().setJavaScriptEnabled(true);
        this.f.getSettings().setAllowContentAccess(false);
        this.f.getSettings().setAllowFileAccess(false);
        this.f.setWebViewClient(new at1(this));
        this.b = new ys1(this.f);
        WebView webView2 = this.f;
        if (webView2 != null && !TextUtils.isEmpty(null)) {
            try {
                webView2.evaluateJavascript(null, null);
            } catch (IllegalStateException unused) {
                webView2.loadUrl("javascript: null");
            }
        }
        Map map = this.h;
        Iterator it = map.keySet().iterator();
        if (!it.hasNext()) {
            this.g = Long.valueOf(System.nanoTime());
        } else {
            map.get((String) it.next()).getClass();
            te0.y();
        }
    }
}
