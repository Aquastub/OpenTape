package defpackage;

import android.app.ActivityManager;
import android.provider.Settings;
import android.view.View;
import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Date;
import java.util.UUID;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public final class zs1 extends w3 {
    public final y3 a;
    public final x3 b;
    public ys1 d;
    public a4 e;
    public final String h;
    public boolean i;
    public boolean j;
    public final ArrayList c = new ArrayList();
    public boolean f = false;
    public boolean g = false;

    static {
        Pattern.compile("^[a-zA-Z0-9 ]+$");
    }

    public zs1(x3 x3Var, y3 y3Var) {
        a4 ws1Var;
        this.b = x3Var;
        this.a = y3Var;
        String uuid = UUID.randomUUID().toString();
        this.h = uuid;
        this.d = new ys1(null);
        z3 z3Var = y3Var.g;
        if (z3Var == z3.HTML || z3Var == z3.JAVASCRIPT) {
            WebView webView = y3Var.b;
            ws1Var = new ws1(uuid);
            if (webView != null && !webView.getSettings().getJavaScriptEnabled()) {
                webView.getSettings().setJavaScriptEnabled(true);
            }
            ws1Var.b = new ys1(webView);
        } else {
            ws1Var = new ct1(uuid, Collections.unmodifiableMap(y3Var.d));
        }
        this.e = ws1Var;
        this.e.f();
        gt1.c.a.add(this);
        a4 a4Var = this.e;
        wa waVar = wa.F;
        WebView e = a4Var.e();
        String str = a4Var.a;
        JSONObject jSONObject = new JSONObject();
        ft1.b(jSONObject, "impressionOwner", x3Var.a);
        ft1.b(jSONObject, "mediaEventsOwner", x3Var.b);
        ft1.b(jSONObject, "creativeType", x3Var.d);
        ft1.b(jSONObject, "impressionType", x3Var.e);
        ft1.b(jSONObject, "isolateVerificationScripts", Boolean.valueOf(x3Var.c));
        waVar.f(e, "init", jSONObject, str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.w3
    public final void a(View view) {
        if (this.g) {
            return;
        }
        kr1.a(view, "AdView is null");
        if (((View) this.d.get()) == view) {
            return;
        }
        this.d = new ys1(view);
        a4 a4Var = this.e;
        a4Var.getClass();
        a4Var.e = System.nanoTime();
        a4Var.d = 1;
        Collection<zs1> unmodifiableCollection = Collections.unmodifiableCollection(gt1.c.a);
        if (unmodifiableCollection == null || unmodifiableCollection.isEmpty()) {
            return;
        }
        for (zs1 zs1Var : unmodifiableCollection) {
            if (zs1Var != this && ((View) zs1Var.d.get()) == view) {
                zs1Var.d.clear();
            }
        }
    }

    @Override // defpackage.w3
    public final void b() {
        if (this.f) {
            return;
        }
        this.f = true;
        gt1 gt1Var = gt1.c;
        boolean z = gt1Var.b.size() > 0;
        gt1Var.b.add(this);
        if (!z) {
            ot1 b = ot1.b();
            b.getClass();
            bt1 bt1Var = bt1.s;
            bt1Var.r = b;
            bt1Var.p = true;
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            boolean z2 = runningAppProcessInfo.importance == 100 || bt1Var.b();
            bt1Var.q = z2;
            bt1Var.a(z2);
            vh1.f.getClass();
            vh1.b();
            kt1 kt1Var = b.c;
            kt1Var.e = kt1Var.a();
            kt1Var.b();
            kt1Var.a.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI, true, kt1Var);
        }
        float f = ot1.b().a;
        a4 a4Var = this.e;
        wa.F.f(a4Var.e(), "setDeviceVolume", Float.valueOf(f), a4Var.a);
        a4 a4Var2 = this.e;
        Date date = vs1.f.b;
        a4Var2.c(date != null ? (Date) date.clone() : null);
        this.e.a(this, this.a);
    }
}
