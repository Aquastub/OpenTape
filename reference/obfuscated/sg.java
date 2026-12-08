package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class sg extends rg {
    public sg(t30 t30Var, int i, cd cdVar, int i2) {
        super((i2 & 4) != 0 ? -3 : i, (i2 & 8) != 0 ? cd.p : cdVar, vy.p, t30Var);
    }

    @Override // defpackage.pg
    public final pg d(jo joVar, int i, cd cdVar) {
        return new sg(i, cdVar, joVar, this.s);
    }

    @Override // defpackage.pg
    public final t30 e() {
        return this.s;
    }

    @Override // defpackage.rg
    public final Object g(v30 v30Var, rn rnVar) {
        Object collect = this.s.collect(v30Var, rnVar);
        return collect == vo.p ? collect : ak1.a;
    }
}
