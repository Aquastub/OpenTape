package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class pt0 implements vi0 {
    public final vi0 a;
    public final b71 b;

    public pt0(vi0 vi0Var) {
        vi0Var.getClass();
        this.a = vi0Var;
        this.b = new b71(vi0Var.getDescriptor());
    }

    @Override // defpackage.vi0
    public final Object deserialize(zs zsVar) {
        if (zsVar.B()) {
            return zsVar.s(this.a);
        }
        return null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && pt0.class == obj.getClass() && ef0.J(this.a, ((pt0) obj).a);
    }

    @Override // defpackage.vi0
    public final a71 getDescriptor() {
        return this.b;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    @Override // defpackage.vi0
    public final void serialize(bz bzVar, Object obj) {
        if (obj != null) {
            bzVar.u(this.a, obj);
        } else {
            bzVar.t();
        }
    }
}
