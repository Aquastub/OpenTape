package defpackage;

import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class nk0 implements a71 {
    public final String a;
    public final a71 b;
    public final a71 c;

    public nk0(String str, a71 a71Var, a71 a71Var2) {
        this.a = str;
        this.b = a71Var;
        this.c = a71Var2;
    }

    @Override // defpackage.a71
    public final int c(String str) {
        str.getClass();
        Integer j0 = ub1.j0(str);
        if (j0 != null) {
            return j0.intValue();
        }
        t0.k(str.concat(" is not a valid map index"));
        return 0;
    }

    @Override // defpackage.a71
    public final int d() {
        return 2;
    }

    @Override // defpackage.a71
    public final String e(int i) {
        return String.valueOf(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nk0)) {
            return false;
        }
        nk0 nk0Var = (nk0) obj;
        return this.a.equals(nk0Var.a) && ef0.J(this.b, nk0Var.b) && ef0.J(this.c, nk0Var.c);
    }

    @Override // defpackage.a71
    public final List f(int i) {
        if (i >= 0) {
            return xy.p;
        }
        t0.h(fo.s(fo.t(i, "Illegal index ", ", "), this.a, " expects only non-negative indices"));
        return null;
    }

    @Override // defpackage.a71
    public final a71 g(int i) {
        if (i < 0) {
            t0.h(fo.s(fo.t(i, "Illegal index ", ", "), this.a, " expects only non-negative indices"));
            return null;
        }
        int i2 = i % 2;
        if (i2 == 0) {
            return this.b;
        }
        if (i2 == 1) {
            return this.c;
        }
        t0.o("Unreached");
        return null;
    }

    @Override // defpackage.a71
    public final zu0 getKind() {
        return xb1.u;
    }

    @Override // defpackage.a71
    public final String h() {
        return this.a;
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    @Override // defpackage.a71
    public final boolean i(int i) {
        if (i >= 0) {
            return false;
        }
        t0.h(fo.s(fo.t(i, "Illegal index ", ", "), this.a, " expects only non-negative indices"));
        return false;
    }

    public final String toString() {
        return this.a + '(' + this.b + ", " + this.c + ')';
    }
}
