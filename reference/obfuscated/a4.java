package defpackage;

import android.webkit.WebView;
import java.util.Date;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public abstract class a4 {
    public final String a;
    public n3 c;
    public long e = System.nanoTime();
    public int d = 1;
    public ys1 b = new ys1(null);

    public a4(String str) {
        this.a = str;
    }

    public void a(zs1 zs1Var, y3 y3Var) {
        b(zs1Var, y3Var, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0066  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(defpackage.zs1 r8, defpackage.y3 r9, org.json.JSONObject r10) {
        /*
            Method dump skipped, instructions count: 268
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.a4.b(zs1, y3, org.json.JSONObject):void");
    }

    public final void c(Date date) {
        if (date == null) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        ft1.b(jSONObject, "timestamp", Long.valueOf(date.getTime()));
        wa.F.f(e(), "setLastActivity", jSONObject);
    }

    public void d() {
        this.b.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final WebView e() {
        return (WebView) this.b.get();
    }

    public void f() {
    }
}
