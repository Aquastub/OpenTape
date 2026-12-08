package defpackage;

import java.util.HashMap;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class sf0 implements ve1 {
    private final String enumName;
    private final int enumOrdinal;

    protected sf0() { this("DayOfQuarter", 0); }
    protected sf0(String name, int ordinal) { this.enumName = name; this.enumOrdinal = ordinal; }
    public final String name() { return this.enumName; }
    public final int ordinal() { return this.enumOrdinal; }
    @Override public String toString() { return this.enumName; }

    public static final sf0 p;
    public static final pf0 q;
    public static final qf0 r;
    public static final rf0 s;
    public static final int[] t;
    public static final /* synthetic */ sf0[] u;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [of0] */
    static {
        var r0 = new sf0() { // from class: of0
            @Override // defpackage.ve1
            public final boolean d(te1 te1Var) {
                return te1Var.m(vh.DAY_OF_YEAR) && te1Var.m(vh.MONTH_OF_YEAR) && te1Var.m(vh.YEAR) && ai.d(te1Var).equals(nf0.p);
            }

            @Override // defpackage.sf0, defpackage.ve1
            public final gl1 e(te1 te1Var) {
                if (!te1Var.m(this)) {
                    throw new rk1("Unsupported field: DayOfQuarter");
                }
                long i = te1Var.i(sf0.q);
                if (i != 1) {
                    return i == 2 ? gl1.c(1L, 91L) : (i == 3 || i == 4) ? gl1.c(1L, 92L) : range();
                }
                long i2 = te1Var.i(vh.YEAR);
                nf0 nf0Var = nf0.p;
                return nf0.isLeapYear(i2) ? gl1.c(1L, 91L) : gl1.c(1L, 90L);
            }

            @Override // defpackage.ve1
            public final se1 g(se1 se1Var, long j) {
                long h = h(se1Var);
                range().b(j, this);
                vh vhVar = vh.DAY_OF_YEAR;
                return se1Var.n((j - h) + se1Var.i(vhVar), vhVar);
            }

            @Override // defpackage.ve1
            public final long h(te1 te1Var) {
                if (!te1Var.m(this)) {
                    throw new rk1("Unsupported field: DayOfQuarter");
                }
                int l = te1Var.l(vh.DAY_OF_YEAR);
                int l2 = te1Var.l(vh.MONTH_OF_YEAR);
                long i = te1Var.i(vh.YEAR);
                int i2 = (l2 - 1) / 3;
                nf0 nf0Var = nf0.p;
                return l - sf0.t[i2 + (nf0.isLeapYear(i) ? 4 : 0)];
            }

            @Override // defpackage.sf0, defpackage.ve1
            public final te1 i(HashMap hashMap, z21 z21Var) {
                rl0 F0;
                vh vhVar = vh.YEAR;
                Long l = (Long) hashMap.get(vhVar);
                ve1 ve1Var = sf0.q;
                Long l2 = (Long) hashMap.get(ve1Var);
                if (l == null || l2 == null) {
                    return null;
                }
                int a = vhVar.q.a(l.longValue(), vhVar);
                long longValue = ((Long) hashMap.get(sf0.p)).longValue();
                if (z21Var == z21.r) {
                    F0 = rl0.B0(a, 1, 1).G0(us1.V(3, us1.Y(l2.longValue(), 1L))).F0(us1.Y(longValue, 1L));
                } else {
                    int a2 = ve1Var.range().a(l2.longValue(), ve1Var);
                    if (z21Var == z21.p) {
                        int i = 91;
                        if (a2 == 1) {
                            nf0 nf0Var = nf0.p;
                            if (!nf0.isLeapYear(a)) {
                                i = 90;
                            }
                        } else if (a2 != 2) {
                            i = 92;
                        }
                        gl1.c(1L, i).b(longValue, this);
                    } else {
                        range().b(longValue, this);
                    }
                    F0 = rl0.B0(a, ((a2 - 1) * 3) + 1, 1).F0(longValue - 1);
                }
                hashMap.remove(this);
                hashMap.remove(vhVar);
                hashMap.remove(ve1Var);
                return F0;
            }

            @Override // defpackage.ve1
            public final gl1 range() {
                return gl1.d(90L, 92L);
            }

            @Override // java.lang.Enum
            public final String toString() {
                return "DayOfQuarter";
            }
        };
        p = r0;
        pf0 pf0Var = new pf0();
        q = pf0Var;
        qf0 qf0Var = new qf0();
        r = qf0Var;
        rf0 rf0Var = new rf0();
        s = rf0Var;
        u = new sf0[]{r0, pf0Var, qf0Var, rf0Var};
        t = new int[]{0, 90, 181, 273, 0, 91, 182, 274};
    }

    public static int j(rl0 rl0Var) {
        int ordinal = rl0Var.y0().ordinal();
        int z0 = rl0Var.z0() - 1;
        int i = (3 - ordinal) + z0;
        int i2 = i - ((i / 7) * 7);
        int i3 = i2 - 3;
        if (i3 < -3) {
            i3 = i2 + 4;
        }
        if (z0 < i3) {
            if (rl0Var.z0() != 180) {
                rl0Var = rl0.D0(rl0Var.w, 180);
            }
            return (int) m(rl0Var.I0(-1L)).s;
        }
        int i4 = ((z0 - i3) / 7) + 1;
        if (i4 != 53 || i3 == -3 || (i3 == -2 && rl0Var.isLeapYear())) {
            return i4;
        }
        return 1;
    }

    public static int k(rl0 rl0Var) {
        int i = rl0Var.w;
        int z0 = rl0Var.z0();
        if (z0 <= 3) {
            return z0 - rl0Var.y0().ordinal() < -2 ? i - 1 : i;
        }
        if (z0 >= 363) {
            return ((z0 - 363) - (rl0Var.isLeapYear() ? 1 : 0)) - rl0Var.y0().ordinal() >= 0 ? i + 1 : i;
        }
        return i;
    }

    public static int l(int i) {
        rl0 B0 = rl0.B0(i, 1, 1);
        if (B0.y0() != ss.q) {
            return (B0.y0() == ss.p && B0.isLeapYear()) ? 53 : 52;
        }
        return 53;
    }

    public static gl1 m(rl0 rl0Var) {
        return gl1.c(1L, l(k(rl0Var)));
    }

    public static sf0 valueOf(String str) {
        for (sf0 value : values()) if (value.name().equals(str)) return value;
        throw new IllegalArgumentException("No enum constant " + str);
    }

    public static sf0[] values() {
        return (sf0[]) u.clone();
    }

    public gl1 e(te1 te1Var) {
        return range();
    }

    public te1 i(HashMap hashMap, z21 z21Var) {
        return null;
    }

    @Override // defpackage.ve1
    public final boolean isDateBased() {
        return true;
    }
}
