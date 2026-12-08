package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class gu0 implements rj0, qf {
    public final nj0 p;
    public final cu0 q;
    public hu0 r;
    public final /* synthetic */ ju0 s;

    public gu0(ju0 ju0Var, nj0 nj0Var, cu0 cu0Var) {
        cu0Var.getClass();
        this.s = ju0Var;
        this.p = nj0Var;
        this.q = cu0Var;
        nj0Var.a(this);
    }

    @Override // defpackage.qf
    public final void cancel() {
        this.p.b(this);
        this.q.removeCancellable(this);
        hu0 hu0Var = this.r;
        if (hu0Var != null) {
            hu0Var.cancel();
        }
        this.r = null;
    }

    @Override // defpackage.rj0
    public final void onStateChanged(uj0 uj0Var, lj0 lj0Var) {
        if (lj0Var == lj0.ON_START) {
            cu0 cu0Var = this.q;
            cu0Var.getClass();
            ju0 ju0Var = this.s;
            ju0Var.b.addLast(cu0Var);
            hu0 hu0Var = new hu0(ju0Var, cu0Var);
            cu0Var.addCancellable(hu0Var);
            ju0Var.e();
            cu0Var.setEnabledChangedCallback$activity_release(new iu0(0, ju0Var, ju0.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 1));
            this.r = hu0Var;
            return;
        }
        if (lj0Var != lj0.ON_STOP) {
            if (lj0Var == lj0.ON_DESTROY) {
                cancel();
            }
        } else {
            hu0 hu0Var2 = this.r;
            if (hu0Var2 != null) {
                hu0Var2.cancel();
            }
        }
    }
}
