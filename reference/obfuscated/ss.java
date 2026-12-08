package defpackage;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ss implements te1, ue1 {
    public static final ss p;
    public static final ss q;
    public static final ss[] r;
    public static final /* synthetic */ ss[] s;

    /* JADX INFO: Fake field, exist only in values array */
    ss EF0;

    static {
        ss ssVar = new ss("MONDAY", 0);
        ss ssVar2 = new ss("TUESDAY", 1);
        ss ssVar3 = new ss("WEDNESDAY", 2);
        p = ssVar3;
        ss ssVar4 = new ss("THURSDAY", 3);
        q = ssVar4;
        s = new ss[]{ssVar, ssVar2, ssVar3, ssVar4, new ss("FRIDAY", 4), new ss("SATURDAY", 5), new ss("SUNDAY", 6)};
        r = values();
    }

    public static ss h(int i) {
        if (i < 1 || i > 7) {
            throw new wr(ev.m(i, "Invalid value for DayOfWeek: "));
        }
        return r[i - 1];
    }

    public static ss valueOf(String str) {
        return (ss) Enum.valueOf(ss.class, str);
    }

    public static ss[] values() {
        return (ss[]) s.clone();
    }

    @Override // defpackage.ue1
    public final se1 e(se1 se1Var) {
        return se1Var.n(g(), vh.DAY_OF_WEEK);
    }

    public final int g() {
        return ordinal() + 1;
    }

    @Override // defpackage.te1
    public final long i(ve1 ve1Var) {
        if (ve1Var == vh.DAY_OF_WEEK) {
            return g();
        }
        if (ve1Var instanceof vh) {
            throw new rk1(fo.k("Unsupported field: ", ve1Var));
        }
        return ve1Var.h(this);
    }

    @Override // defpackage.te1
    public final int l(ve1 ve1Var) {
        return ve1Var == vh.DAY_OF_WEEK ? g() : o(ve1Var).a(i(ve1Var), ve1Var);
    }

    @Override // defpackage.te1
    public final boolean m(ve1 ve1Var) {
        return ve1Var instanceof vh ? ve1Var == vh.DAY_OF_WEEK : ve1Var != null && ve1Var.d(this);
    }

    @Override // defpackage.te1
    public final gl1 o(ve1 ve1Var) {
        if (ve1Var == vh.DAY_OF_WEEK) {
            return ve1Var.range();
        }
        if (ve1Var instanceof vh) {
            throw new rk1(fo.k("Unsupported field: ", ve1Var));
        }
        return ve1Var.e(this);
    }

    @Override // defpackage.te1
    public final Object u(we1 we1Var) {
        if (we1Var == fu1.f) {
            return yh.DAYS;
        }
        if (we1Var == fu1.i || we1Var == fu1.j || we1Var == fu1.e || we1Var == fu1.g || we1Var == fu1.d || we1Var == fu1.h) {
            return null;
        }
        return we1Var.e(this);
    }
}
