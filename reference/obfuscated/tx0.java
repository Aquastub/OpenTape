package defpackage;

import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class tx0 implements a71 {
    public final String a;
    public final sx0 b;

    public tx0(String str, sx0 sx0Var) {
        sx0Var.getClass();
        this.a = str;
        this.b = sx0Var;
    }

    public final void a() {
        throw new IllegalStateException(fo.s(new StringBuilder("Primitive descriptor "), this.a, " does not have elements"));
    }

    @Override // defpackage.a71
    public final int c(String str) {
        str.getClass();
        a();
        throw null;
    }

    @Override // defpackage.a71
    public final int d() {
        return 0;
    }

    @Override // defpackage.a71
    public final String e(int i) {
        a();
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tx0)) {
            return false;
        }
        tx0 tx0Var = (tx0) obj;
        return this.a.equals(tx0Var.a) && ef0.J(this.b, tx0Var.b);
    }

    @Override // defpackage.a71
    public final List f(int i) {
        a();
        throw null;
    }

    @Override // defpackage.a71
    public final a71 g(int i) {
        a();
        throw null;
    }

    @Override // defpackage.a71
    public final zu0 getKind() {
        return this.b;
    }

    @Override // defpackage.a71
    public final String h() {
        return this.a;
    }

    public final int hashCode() {
        return (this.b.hashCode() * 31) + this.a.hashCode();
    }

    @Override // defpackage.a71
    public final boolean i(int i) {
        a();
        throw null;
    }

    public final String toString() {
        return ev.r(new StringBuilder("PrimitiveDescriptor("), this.a, ')');
    }
}
