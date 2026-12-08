package defpackage;

import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class on extends qn {
    public final vi0 a;

    public on(vi0 vi0Var) {
        vi0Var.getClass();
        this.a = vi0Var;
    }

    @Override // defpackage.qn
    public final vi0 a(List list) {
        return this.a;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof on) && ef0.J(((on) obj).a, this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }
}
