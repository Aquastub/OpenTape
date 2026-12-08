package defpackage;

import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class vk0 implements a71 {
    public final a71 a;

    public vk0(a71 a71Var) {
        this.a = a71Var;
    }

    @Override // defpackage.a71
    public final int c(String str) {
        str.getClass();
        Integer j0 = ub1.j0(str);
        if (j0 != null) {
            return j0.intValue();
        }
        t0.k(str.concat(" is not a valid list index"));
        return 0;
    }

    @Override // defpackage.a71
    public final int d() {
        return 1;
    }

    @Override // defpackage.a71
    public final String e(int i) {
        return String.valueOf(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vk0)) {
            return false;
        }
        vk0 vk0Var = (vk0) obj;
        return ef0.J(this.a, vk0Var.a) && ef0.J(h(), vk0Var.h());
    }

    @Override // defpackage.a71
    public final List f(int i) {
        if (i >= 0) {
            return xy.p;
        }
        StringBuilder t = fo.t(i, "Illegal index ", ", ");
        t.append(h());
        t.append(" expects only non-negative indices");
        throw new IllegalArgumentException(t.toString().toString());
    }

    @Override // defpackage.a71
    public final a71 g(int i) {
        if (i >= 0) {
            return this.a;
        }
        StringBuilder t = fo.t(i, "Illegal index ", ", ");
        t.append(h());
        t.append(" expects only non-negative indices");
        throw new IllegalArgumentException(t.toString().toString());
    }

    @Override // defpackage.a71
    public final zu0 getKind() {
        return xb1.t;
    }

    public final int hashCode() {
        return h().hashCode() + (this.a.hashCode() * 31);
    }

    @Override // defpackage.a71
    public final boolean i(int i) {
        if (i >= 0) {
            return false;
        }
        StringBuilder t = fo.t(i, "Illegal index ", ", ");
        t.append(h());
        t.append(" expects only non-negative indices");
        throw new IllegalArgumentException(t.toString().toString());
    }

    public final String toString() {
        return h() + '(' + this.a + ')';
    }
}
