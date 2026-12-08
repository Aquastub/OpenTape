package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class a51 implements rj0, AutoCloseable {
    public final String p;
    public final z41 q;
    public boolean r;

    public a51(String str, z41 z41Var) {
        this.p = str;
        this.q = z41Var;
    }

    public final void g(nj0 nj0Var, h51 h51Var) {
        h51Var.getClass();
        nj0Var.getClass();
        if (this.r) {
            t0.o("Already attached to lifecycleOwner");
            return;
        }
        this.r = true;
        nj0Var.a(this);
        h51Var.c(this.p, (i60) this.q.a.e);
    }

    @Override // defpackage.rj0
    public final void onStateChanged(uj0 uj0Var, lj0 lj0Var) {
        if (lj0Var == lj0.ON_DESTROY) {
            this.r = false;
            uj0Var.getLifecycle().b(this);
        }
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
    }
}
