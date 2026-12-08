package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class m71 implements Runnable {
    public final xj0 p;
    public final lj0 q;
    public boolean r;

    public m71(xj0 xj0Var, lj0 lj0Var) {
        xj0Var.getClass();
        lj0Var.getClass();
        this.p = xj0Var;
        this.q = lj0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (this.r) {
            return;
        }
        this.p.e(this.q);
        this.r = true;
    }
}
