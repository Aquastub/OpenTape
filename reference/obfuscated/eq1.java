package defpackage;

import android.graphics.Rect;
import android.os.Build;
import android.view.View;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class eq1 {
    public static final hq1 b;
    public final hq1 a;

    static {
        int i = Build.VERSION.SDK_INT;
        b = (i >= 36 ? new up1() : i >= 35 ? new tp1() : i >= 34 ? new sp1() : i >= 31 ? new rp1() : i >= 30 ? new qp1() : i >= 29 ? new pp1() : new np1()).b().a.a().a.b().a.c();
    }

    public eq1(hq1 hq1Var) {
        this.a = hq1Var;
    }

    public hq1 a() {
        return this.a;
    }

    public hq1 b() {
        return this.a;
    }

    public hq1 c() {
        return this.a;
    }

    public List<Rect> e(int i) {
        return Collections.EMPTY_LIST;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eq1)) {
            return false;
        }
        eq1 eq1Var = (eq1) obj;
        return r() == eq1Var.r() && q() == eq1Var.q() && Objects.equals(l(), eq1Var.l()) && Objects.equals(j(), eq1Var.j()) && Objects.equals(g(), eq1Var.g());
    }

    public List<Rect> f(int i) {
        return Collections.EMPTY_LIST;
    }

    public bw g() {
        return null;
    }

    public le0 h(int i) {
        return le0.e;
    }

    public int hashCode() {
        return Objects.hash(Boolean.valueOf(r()), Boolean.valueOf(q()), l(), j(), g());
    }

    public le0 i() {
        return l();
    }

    public le0 j() {
        return le0.e;
    }

    public le0 k() {
        return l();
    }

    public le0 l() {
        return le0.e;
    }

    public le0 m() {
        return l();
    }

    public hq1 p(int i, int i2, int i3, int i4) {
        return b;
    }

    public boolean q() {
        return false;
    }

    public boolean r() {
        return false;
    }

    public void o() {
    }

    public void d(View view) {
    }

    public void n(View view) {
    }

    public void s(ew ewVar) {
    }

    public void t(le0[] le0VarArr) {
    }

    public void u(hq1 hq1Var) {
    }

    public void v(le0 le0Var) {
    }

    public void w(int i) {
    }

    public void x(Rect[][] rectArr) {
    }

    public void y(Rect[][] rectArr) {
    }
}
