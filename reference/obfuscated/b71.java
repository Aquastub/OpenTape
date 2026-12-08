package defpackage;

import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class b71 implements a71, be {
    public final a71 a;
    public final String b;
    public final Set c;

    public b71(a71 a71Var) {
        a71Var.getClass();
        this.a = a71Var;
        this.b = a71Var.h() + '?';
        this.c = us1.j(a71Var);
    }

    @Override // defpackage.be
    public final Set a() {
        return this.c;
    }

    @Override // defpackage.a71
    public final boolean b() {
        return true;
    }

    @Override // defpackage.a71
    public final int c(String str) {
        str.getClass();
        return this.a.c(str);
    }

    @Override // defpackage.a71
    public final int d() {
        return this.a.d();
    }

    @Override // defpackage.a71
    public final String e(int i) {
        return this.a.e(i);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b71) {
            return ef0.J(this.a, ((b71) obj).a);
        }
        return false;
    }

    @Override // defpackage.a71
    public final List f(int i) {
        return this.a.f(i);
    }

    @Override // defpackage.a71
    public final a71 g(int i) {
        return this.a.g(i);
    }

    @Override // defpackage.a71
    public final List getAnnotations() {
        return this.a.getAnnotations();
    }

    @Override // defpackage.a71
    public final zu0 getKind() {
        return this.a.getKind();
    }

    @Override // defpackage.a71
    public final String h() {
        return this.b;
    }

    public final int hashCode() {
        return this.a.hashCode() * 31;
    }

    @Override // defpackage.a71
    public final boolean i(int i) {
        return this.a.i(i);
    }

    @Override // defpackage.a71
    public final boolean isInline() {
        return this.a.isInline();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.a);
        sb.append('?');
        return sb.toString();
    }
}
