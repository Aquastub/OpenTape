package defpackage;

import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class f20 {
    public final String a;
    public final String b;
    public boolean c;
    public boolean d;
    public String f;
    public boolean g;
    public boolean i;
    public float k;
    public d20 n;
    public h20 o;
    public g20 p;
    public i20 q;
    public e20 r;
    public e20 s;
    public String[] e = j20.g;
    public boolean h = true;
    public int j = 60;
    public int l = 1;
    public int m = 1;
    public final ArrayList t = new ArrayList(4);

    public f20(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public final void a(String str, float f, float f2) {
        this.t.add(new c20(str, f, f2, true));
    }

    public final void b(String str, float f, float f2) {
        this.t.add(new c20(str, f, f2, false));
    }

    public final void c(String str, float f, float f2) {
        this.t.add(new c20(str, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, f, f2, false));
    }

    public final void d(int i) {
        this.l = i;
    }

    public final void e(d20 d20Var) {
        this.n = d20Var;
    }

    public final void f() {
        this.d = true;
    }

    public final void g() {
        this.m = 3;
    }

    public final void h() {
        this.h = false;
    }

    public final void i(String str) {
        this.f = str;
    }

    public final void j(String... strArr) {
        if (strArr.length > 0) {
            this.e = strArr;
        }
    }

    public final void k() {
        this.c = true;
    }

    public final void l(g20 g20Var) {
        this.p = g20Var;
    }

    public final void m() {
        this.i = true;
    }

    public final void n(h20 h20Var) {
        this.o = h20Var;
    }

    public final void o(i20 i20Var) {
        this.q = i20Var;
    }
}
