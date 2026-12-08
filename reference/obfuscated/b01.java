package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class b01 implements ab1, t30, f90 {
    public final /* synthetic */ ab1 p;

    public b01(vr0 vr0Var) {
        this.p = vr0Var;
    }

    @Override // defpackage.f90
    public final t30 a(jo joVar, int i, cd cdVar) {
        return (((i < 0 || i >= 2) && i != -2) || cdVar != cd.q) ? oi1.z(this, joVar, i, cdVar) : this;
    }

    @Override // defpackage.t30
    public final Object collect(v30 v30Var, rn rnVar) {
        return this.p.collect(v30Var, rnVar);
    }

    @Override // defpackage.ab1
    public final Object getValue() {
        return this.p.getValue();
    }
}
