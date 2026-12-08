package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class q31 extends y {
    public int r;
    public int s;
    public final /* synthetic */ r31 t;

    public q31(r31 r31Var) {
        this.t = r31Var;
        this.r = r31Var.s;
        this.s = r31Var.r;
    }

    @Override // defpackage.y
    public final void a() {
        int i = this.r;
        if (i == 0) {
            this.p = 2;
            return;
        }
        r31 r31Var = this.t;
        Object[] objArr = r31Var.p;
        int i2 = this.s;
        this.q = objArr[i2];
        this.p = 1;
        this.s = (i2 + 1) % r31Var.q;
        this.r = i - 1;
    }
}
