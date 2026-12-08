package defpackage;

import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ln implements a71 {
    public final c71 a;
    public final ji0 b;
    public final String c;

    public ln(c71 c71Var, ji0 ji0Var) {
        ji0Var.getClass();
        this.a = c71Var;
        this.b = ji0Var;
        this.c = c71Var.a + '<' + ((fi) ji0Var).c() + '>';
    }

    @Override // defpackage.a71
    public final boolean b() {
        return false;
    }

    @Override // defpackage.a71
    public final int c(String str) {
        str.getClass();
        return this.a.c(str);
    }

    @Override // defpackage.a71
    public final int d() {
        return this.a.c;
    }

    @Override // defpackage.a71
    public final String e(int i) {
        return this.a.f[i];
    }

    public final boolean equals(Object obj) {
        ln lnVar = obj instanceof ln ? (ln) obj : null;
        return lnVar != null && this.a.equals(lnVar.a) && ef0.J(lnVar.b, this.b);
    }

    @Override // defpackage.a71
    public final List f(int i) {
        return this.a.h[i];
    }

    @Override // defpackage.a71
    public final a71 g(int i) {
        return this.a.g[i];
    }

    @Override // defpackage.a71
    public final List getAnnotations() {
        return this.a.d;
    }

    @Override // defpackage.a71
    public final zu0 getKind() {
        return this.a.b;
    }

    @Override // defpackage.a71
    public final String h() {
        return this.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + (((fi) this.b).hashCode() * 31);
    }

    @Override // defpackage.a71
    public final boolean i(int i) {
        return this.a.i[i];
    }

    @Override // defpackage.a71
    public final boolean isInline() {
        return false;
    }

    public final String toString() {
        return "ContextDescriptor(kClass: " + this.b + ", original: " + this.a + ')';
    }
}
