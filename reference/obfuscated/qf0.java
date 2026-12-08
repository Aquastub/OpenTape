package defpackage;

import java.util.HashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class qf0 extends sf0 {
    public qf0() {
        super("WEEK_OF_WEEK_BASED_YEAR", 2);
    }

    @Override // defpackage.ve1
    public final boolean d(te1 te1Var) {
        return te1Var.m(vh.EPOCH_DAY) && ai.d(te1Var).equals(nf0.p);
    }

    @Override // defpackage.sf0, defpackage.ve1
    public final gl1 e(te1 te1Var) {
        if (te1Var.m(this)) {
            return sf0.m(rl0.w0(te1Var));
        }
        throw new rk1("Unsupported field: WeekOfWeekBasedYear");
    }

    @Override // defpackage.ve1
    public final se1 g(se1 se1Var, long j) {
        range().b(j, this);
        return se1Var.s(us1.Y(j, h(se1Var)), yh.WEEKS);
    }

    @Override // defpackage.ve1
    public final long h(te1 te1Var) {
        if (te1Var.m(this)) {
            return sf0.j(rl0.w0(te1Var));
        }
        throw new rk1("Unsupported field: WeekOfWeekBasedYear");
    }

    @Override // defpackage.sf0, defpackage.ve1
    public final te1 i(HashMap hashMap, z21 z21Var) {
        rl0 n;
        long j;
        rf0 rf0Var = sf0.s;
        Long l = (Long) hashMap.get(rf0Var);
        vh vhVar = vh.DAY_OF_WEEK;
        Long l2 = (Long) hashMap.get(vhVar);
        if (l == null || l2 == null) {
            return null;
        }
        int a = vh.YEAR.q.a(l.longValue(), rf0Var);
        long longValue = ((Long) hashMap.get(sf0.r)).longValue();
        if (z21Var == z21.r) {
            long longValue2 = l2.longValue();
            if (longValue2 > 7) {
                long j2 = longValue2 - 1;
                j = j2 / 7;
                longValue2 = (j2 % 7) + 1;
            } else if (longValue2 < 1) {
                j = (longValue2 / 7) - 1;
                longValue2 = (longValue2 % 7) + 7;
            } else {
                j = 0;
            }
            n = rl0.B0(a, 1, 4).H0(longValue - 1).H0(j).n(longValue2, vhVar);
        } else {
            int a2 = vhVar.q.a(l2.longValue(), vhVar);
            if (z21Var == z21.p) {
                sf0.m(rl0.B0(a, 1, 4)).b(longValue, this);
            } else {
                range().b(longValue, this);
            }
            n = rl0.B0(a, 1, 4).H0(longValue - 1).n(a2, vhVar);
        }
        hashMap.remove(this);
        hashMap.remove(rf0Var);
        hashMap.remove(vhVar);
        return n;
    }

    @Override // defpackage.ve1
    public final gl1 range() {
        return gl1.d(52L, 53L);
    }

    @Override // java.lang.Enum
    public final String toString() {
        return "WeekOfWeekBasedYear";
    }
}
