package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class rg extends pg {
    public final t30 s;

    public rg(int i, cd cdVar, jo joVar, t30 t30Var) {
        super(joVar, i, cdVar);
        this.s = t30Var;
    }

    @Override // defpackage.pg
    public final Object c(py0 py0Var, rn rnVar) {
        Object g = g(new t61(py0Var), rnVar);
        return g == vo.p ? g : ak1.a;
    }

    @Override // defpackage.pg, defpackage.t30
    public final Object collect(v30 v30Var, rn rnVar) {
        int i = this.q;
        vo voVar = vo.p;
        if (i == -3) {
            jo context = rnVar.getContext();
            Boolean bool = Boolean.FALSE;
            eb ebVar = new eb(4);
            jo joVar = this.p;
            jo plus = !((Boolean) joVar.fold(bool, ebVar)).booleanValue() ? context.plus(joVar) : xc.s(context, joVar, false);
            if (ef0.J(plus, context)) {
                Object g = g(v30Var, rnVar);
                if (g == voVar) {
                    return g;
                }
            } else {
                wa waVar = wa.r;
                if (ef0.J(plus.get(waVar), context.get(waVar))) {
                    jo context2 = rnVar.getContext();
                    if (!(v30Var instanceof t61) && !(v30Var instanceof xs0)) {
                        v30Var = new jw(v30Var, context2);
                    }
                    Object p0 = vs.p0(plus, v30Var, sc.X(plus), new og(this, null, 1), rnVar);
                    if (p0 == voVar) {
                        return p0;
                    }
                }
            }
            return ak1.a;
        }
        Object collect = super.collect(v30Var, rnVar);
        if (collect == voVar) {
            return collect;
        }
        return ak1.a;
    }

    public abstract Object g(v30 v30Var, rn rnVar);

    @Override // defpackage.pg
    public final String toString() {
        return this.s + " -> " + super.toString();
    }
}
