package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class hu0 implements qf {
    public final cu0 p;
    public final /* synthetic */ ju0 q;

    public hu0(ju0 ju0Var, cu0 cu0Var) {
        cu0Var.getClass();
        this.q = ju0Var;
        this.p = cu0Var;
    }

    @Override // defpackage.qf
    public final void cancel() {
        ju0 ju0Var = this.q;
        aa aaVar = ju0Var.b;
        cu0 cu0Var = this.p;
        aaVar.remove(cu0Var);
        if (ef0.J(ju0Var.c, cu0Var)) {
            cu0Var.handleOnBackCancelled();
            ju0Var.c = null;
        }
        cu0Var.removeCancellable(this);
        d80 enabledChangedCallback$activity_release = cu0Var.getEnabledChangedCallback$activity_release();
        if (enabledChangedCallback$activity_release != null) {
            enabledChangedCallback$activity_release.invoke();
        }
        cu0Var.setEnabledChangedCallback$activity_release(null);
    }
}
