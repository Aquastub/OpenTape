package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public enum tf0 implements xe1 {
    /* JADX INFO: Fake field, exist only in values array */
    WEEK_BASED_YEARS("WeekBasedYears"),
    /* JADX INFO: Fake field, exist only in values array */
    QUARTER_YEARS("QuarterYears");

    public final String p;

    static {
        bx.e(0, 31556952L);
        bx.e(0, 7889238L);
    }

    tf0(String str) {
        this.p = str;
    }

    @Override // defpackage.xe1
    public final se1 d(se1 se1Var, long j) {
        int ordinal = ordinal();
        if (ordinal == 0) {
            int i = uf0.a;
            return se1Var.n(us1.T(se1Var.l(r4), j), sf0.s);
        }
        if (ordinal == 1) {
            return se1Var.s(j / 256, yh.YEARS).s((j % 256) * 3, yh.MONTHS);
        }
        t0.o("Unreachable");
        return null;
    }

    @Override // defpackage.xe1
    public final long e(se1 se1Var, se1 se1Var2) {
        int ordinal = ordinal();
        if (ordinal == 0) {
            int i = uf0.a;
            rf0 rf0Var = sf0.s;
            return us1.Y(se1Var2.i(rf0Var), se1Var.i(rf0Var));
        }
        if (ordinal == 1) {
            return se1Var.j(se1Var2, yh.MONTHS) / 3;
        }
        t0.o("Unreachable");
        return 0L;
    }

    @Override // java.lang.Enum
    public final String toString() {
        return this.p;
    }
}
