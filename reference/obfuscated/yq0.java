package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class yq0 implements te1, ue1 {
    public static final yq0 p;
    public static final yq0[] q;
    public static final /* synthetic */ yq0[] r;

    /* JADX INFO: Fake field, exist only in values array */
    yq0 EF0;

    static {
        yq0 yq0Var = new yq0("JANUARY", 0);
        yq0 yq0Var2 = new yq0("FEBRUARY", 1);
        p = yq0Var2;
        r = new yq0[]{yq0Var, yq0Var2, new yq0("MARCH", 2), new yq0("APRIL", 3), new yq0("MAY", 4), new yq0("JUNE", 5), new yq0("JULY", 6), new yq0("AUGUST", 7), new yq0("SEPTEMBER", 8), new yq0("OCTOBER", 9), new yq0("NOVEMBER", 10), new yq0("DECEMBER", 11)};
        q = values();
    }

    public static yq0 k(int i) {
        if (i < 1 || i > 12) {
            throw new wr(ev.m(i, "Invalid value for MonthOfYear: "));
        }
        return q[i - 1];
    }

    public static yq0 valueOf(String str) {
        return (yq0) Enum.valueOf(yq0.class, str);
    }

    public static yq0[] values() {
        return (yq0[]) r.clone();
    }

    @Override // defpackage.ue1
    public final se1 e(se1 se1Var) {
        if (!ai.d(se1Var).equals(nf0.p)) {
            throw new wr("Adjustment only supported on ISO date-time");
        }
        return se1Var.n(ordinal() + 1, vh.MONTH_OF_YEAR);
    }

    public final int g(boolean z) {
        switch (ordinal()) {
            case 0:
                return 1;
            case 1:
                return 32;
            case 2:
                return (z ? 1 : 0) + 60;
            case 3:
                return (z ? 1 : 0) + 91;
            case 4:
                return (z ? 1 : 0) + 121;
            case 5:
                return (z ? 1 : 0) + 152;
            case 6:
                return (z ? 1 : 0) + 182;
            case 7:
                return (z ? 1 : 0) + 213;
            case 8:
                return (z ? 1 : 0) + 244;
            case 9:
                return (z ? 1 : 0) + 274;
            case 10:
                return (z ? 1 : 0) + 305;
            default:
                return (z ? 1 : 0) + 335;
        }
    }

    public final int h(boolean z) {
        int ordinal = ordinal();
        return ordinal != 1 ? (ordinal == 3 || ordinal == 5 || ordinal == 8 || ordinal == 10) ? 30 : 31 : z ? 29 : 28;
    }

    @Override // defpackage.te1
    public final long i(ve1 ve1Var) {
        if (ve1Var == vh.MONTH_OF_YEAR) {
            return ordinal() + 1;
        }
        if (ve1Var instanceof vh) {
            throw new rk1(fo.k("Unsupported field: ", ve1Var));
        }
        return ve1Var.h(this);
    }

    @Override // defpackage.te1
    public final int l(ve1 ve1Var) {
        return ve1Var == vh.MONTH_OF_YEAR ? ordinal() + 1 : o(ve1Var).a(i(ve1Var), ve1Var);
    }

    @Override // defpackage.te1
    public final boolean m(ve1 ve1Var) {
        return ve1Var instanceof vh ? ve1Var == vh.MONTH_OF_YEAR : ve1Var != null && ve1Var.d(this);
    }

    @Override // defpackage.te1
    public final gl1 o(ve1 ve1Var) {
        if (ve1Var == vh.MONTH_OF_YEAR) {
            return ve1Var.range();
        }
        if (ve1Var instanceof vh) {
            throw new rk1(fo.k("Unsupported field: ", ve1Var));
        }
        return ve1Var.e(this);
    }

    @Override // defpackage.te1
    public final Object u(we1 we1Var) {
        if (we1Var == fu1.e) {
            return nf0.p;
        }
        if (we1Var == fu1.f) {
            return yh.MONTHS;
        }
        if (we1Var == fu1.i || we1Var == fu1.j || we1Var == fu1.g || we1Var == fu1.d || we1Var == fu1.h) {
            return null;
        }
        return we1Var.e(this);
    }
}
