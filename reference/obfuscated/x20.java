package defpackage;

import android.content.SharedPreferences;
import android.view.View;
import android.widget.ImageButton;
import android.widget.TextView;
import com.owner.tapee.MainActivity;
import com.owner.tapee.TapeeApp;
import com.owner.tapee.Utils.TweakSlider;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class x20 implements ki1, z20 {
    public final /* synthetic */ int p = 0;
    public final /* synthetic */ float q;
    public final /* synthetic */ float r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;
    public final /* synthetic */ Object u;
    public final /* synthetic */ Object v;

    public x20(float f, float f2, TextView textView, z20 z20Var, TweakSlider tweakSlider, ImageButton imageButton) {
        this.q = f;
        this.r = f2;
        this.s = textView;
        this.t = z20Var;
        this.u = tweakSlider;
        this.v = imageButton;
    }

    public void a(float f) {
        float f2 = this.q;
        float c = fo.c(this.r, f2, f, f2);
        TextView textView = (TextView) this.s;
        z20 z20Var = (z20) this.t;
        textView.setText(z20Var.n(c));
        a30.t((TweakSlider) this.u, (ImageButton) this.v);
        z20Var.e(c);
    }

    @Override // defpackage.z20
    public void e(float f) {
        MainActivity mainActivity = ((a30) this.v).a;
        c30 c30Var = mainActivity.b1;
        fl1 fl1Var = mainActivity.c1;
        ze1 ze1Var = mainActivity.d1;
        String str = (String) this.s;
        String[] strArr = j20.a;
        String str2 = c30Var != null ? (String) ((LinkedHashMap) c30Var.D0.s).get(str) : null;
        if (str2 != null) {
            j20.l(c30Var, str2, f);
        }
        String str3 = fl1Var != null ? (String) ((LinkedHashMap) fl1Var.t0.s).get(str) : null;
        if (str3 != null) {
            j20.m(fl1Var, str3, f);
        }
        String O = ze1Var != null ? ze1Var.O(str) : null;
        if (O != null && ze1Var != null) {
            ze1Var.S(O, f);
        }
        mainActivity.b0();
    }

    @Override // defpackage.z20
    public String n(float f) {
        String str = (String) this.s;
        if ("saturation".equals(str) || "grain".equals(str) || "dot_crawl_strength".equals(str) || "luma_noise_strength".equals(str)) {
            return a30.a(f);
        }
        if ("blacks".equals(str) || "whites".equals(str)) {
            return a30.a(f);
        }
        float f2 = this.q;
        return a30.a((f - f2) / (this.r - f2));
    }

    @Override // defpackage.z20
    public final void p(float f) {
        int i = this.p;
        Object obj = this.t;
        switch (i) {
            case 0:
                float f2 = this.r;
                float f3 = this.q;
                ((z20) obj).p(((f2 - f3) * f) + f3);
                break;
            default:
                a30 a30Var = (a30) this.v;
                MainActivity mainActivity = a30Var.a;
                String str = mainActivity.V0;
                String str2 = (String) this.s;
                if (str != null) {
                    ((SharedPreferences) TapeeApp.v.q).edit().putFloat(io1.v(str, str2), f).apply();
                }
                a30.v(((View[]) obj)[0], us1.I(mainActivity.V0, (k20) this.u));
                a30Var.x();
                break;
        }
    }

    public x20(a30 a30Var, String str, float f, float f2, View[] viewArr, k20 k20Var) {
        this.v = a30Var;
        this.s = str;
        this.q = f;
        this.r = f2;
        this.t = viewArr;
        this.u = k20Var;
    }
}
