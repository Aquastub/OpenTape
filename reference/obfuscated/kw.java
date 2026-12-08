package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class kw implements t30 {
    public final t30 p;
    public final s80 q;

    public kw(t30 t30Var, s80 s80Var) {
        this.p = t30Var;
        this.q = s80Var;
    }

    @Override // defpackage.t30
    public final Object collect(v30 v30Var, rn rnVar) {
        w11 w11Var = new w11();
        w11Var.p = zu0.g;
        Object collect = this.p.collect(new jw(this, w11Var, v30Var), rnVar);
        return collect == vo.p ? collect : ak1.a;
    }
}
