package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class sk1 implements ho {
    public final sk1 p;
    public final rr q;

    public sk1(sk1 sk1Var, rr rrVar) {
        this.p = sk1Var;
        this.q = rrVar;
    }

    public final void a(rr rrVar) {
        if (this.q == rrVar) {
            t0.o("Calling updateData inside updateData on the same DataStore instance is not supported\nsince updates made in the parent updateData call will not be visible to the nested\nupdateData call. See https://issuetracker.google.com/issues/241760537 for details.");
            return;
        }
        sk1 sk1Var = this.p;
        if (sk1Var != null) {
            sk1Var.a(rrVar);
        }
    }

    @Override // defpackage.jo
    public final Object fold(Object obj, s80 s80Var) {
        return s80Var.invoke(obj, this);
    }

    @Override // defpackage.jo
    public final ho get(io ioVar) {
        return sc.z(this, ioVar);
    }

    @Override // defpackage.ho
    public final io getKey() {
        return wa.E;
    }

    @Override // defpackage.jo
    public final jo minusKey(io ioVar) {
        return sc.I(this, ioVar);
    }

    @Override // defpackage.jo
    public final jo plus(jo joVar) {
        return sc.Q(this, joVar);
    }
}
