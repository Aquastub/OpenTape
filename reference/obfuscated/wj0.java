package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class wj0 {
    public mj0 a;
    public rj0 b;

    public final void a(uj0 uj0Var, lj0 lj0Var) {
        mj0 d = lj0Var.d();
        mj0 mj0Var = this.a;
        if (d.compareTo(mj0Var) < 0) {
            mj0Var = d;
        }
        this.a = mj0Var;
        this.b.onStateChanged(uj0Var, lj0Var);
        this.a = d;
    }
}
