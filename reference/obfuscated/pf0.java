package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class pf0 extends sf0 {
    public pf0() {
        super("QUARTER_OF_YEAR", 1);
    }

    @Override // defpackage.ve1
    public final boolean d(te1 te1Var) {
        return te1Var.m(vh.MONTH_OF_YEAR) && ai.d(te1Var).equals(nf0.p);
    }

    @Override // defpackage.ve1
    public final se1 g(se1 se1Var, long j) {
        long h = h(se1Var);
        range().b(j, this);
        vh vhVar = vh.MONTH_OF_YEAR;
        return se1Var.n(((j - h) * 3) + se1Var.i(vhVar), vhVar);
    }

    @Override // defpackage.ve1
    public final long h(te1 te1Var) {
        if (te1Var.m(this)) {
            return (te1Var.i(vh.MONTH_OF_YEAR) + 2) / 3;
        }
        throw new rk1("Unsupported field: QuarterOfYear");
    }

    @Override // defpackage.ve1
    public final gl1 range() {
        return gl1.c(1L, 4L);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "QuarterOfYear";
    }
}
