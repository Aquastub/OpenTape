package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class os extends vs {
    public final /* synthetic */ wh w;
    public final /* synthetic */ qe0 x;
    public final /* synthetic */ ai y;
    public final /* synthetic */ js1 z;

    public os(rl0 rl0Var, qe0 qe0Var, ai aiVar, js1 js1Var) {
        this.w = rl0Var;
        this.x = qe0Var;
        this.y = aiVar;
        this.z = js1Var;
    }

    @Override // defpackage.te1
    public final long i(ve1 ve1Var) {
        wh whVar = this.w;
        return (whVar == null || !ve1Var.isDateBased()) ? this.x.i(ve1Var) : ((rl0) whVar).i(ve1Var);
    }

    @Override // defpackage.te1
    public final boolean m(ve1 ve1Var) {
        wh whVar = this.w;
        return (whVar == null || !ve1Var.isDateBased()) ? this.x.m(ve1Var) : whVar.m(ve1Var);
    }

    @Override // defpackage.vs, defpackage.te1
    public final gl1 o(ve1 ve1Var) {
        wh whVar = this.w;
        return (whVar == null || !ve1Var.isDateBased()) ? this.x.o(ve1Var) : whVar.o(ve1Var);
    }

    @Override // defpackage.vs, defpackage.te1
    public final Object u(we1 we1Var) {
        return we1Var == fu1.e ? this.y : we1Var == fu1.d ? this.z : we1Var == fu1.f ? this.x.u(we1Var) : we1Var.e(this);
    }
}
