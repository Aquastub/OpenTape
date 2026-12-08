package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class rf0 extends sf0 {
    public rf0() {
        super("WEEK_BASED_YEAR", 3);
    }

    @Override // defpackage.ve1
    public final boolean d(te1 te1Var) {
        return te1Var.m(vh.EPOCH_DAY) && ai.d(te1Var).equals(nf0.p);
    }

    @Override // defpackage.sf0, defpackage.ve1
    public final gl1 e(te1 te1Var) {
        return vh.YEAR.q;
    }

    @Override // defpackage.ve1
    public final se1 g(se1 se1Var, long j) {
        if (!d(se1Var)) {
            throw new rk1("Unsupported field: WeekBasedYear");
        }
        int a = vh.YEAR.q.a(j, sf0.s);
        rl0 w0 = rl0.w0(se1Var);
        int l = w0.l(vh.DAY_OF_WEEK);
        int j2 = sf0.j(w0);
        if (j2 == 53 && sf0.l(a) == 52) {
            j2 = 52;
        }
        return se1Var.t(rl0.B0(a, 1, 4).F0(((j2 - 1) * 7) + (l - r3.l(r6))));
    }

    @Override // defpackage.ve1
    public final long h(te1 te1Var) {
        if (te1Var.m(this)) {
            return sf0.k(rl0.w0(te1Var));
        }
        throw new rk1("Unsupported field: WeekBasedYear");
    }

    @Override // defpackage.ve1
    public final gl1 range() {
        return vh.YEAR.q;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "WeekBasedYear";
    }
}
