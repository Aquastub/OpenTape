package defpackage;

import com.unity3d.services.UnityAdsConstants;
import java.io.Serializable;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class rl0 extends wh implements Serializable {
    public final int w;
    public final short x;
    public final short y;
    public static final rl0 z = B0(-999999999, 1, 1);
    public static final rl0 A = B0(999999999, 12, 31);
    public static final po B = new po(18);

    public rl0(int i, int i2, int i3) {
        this.w = i;
        this.x = (short) i2;
        this.y = (short) i3;
    }

    public static rl0 B0(int i, int i2, int i3) {
        vh.YEAR.j(i);
        vh.MONTH_OF_YEAR.j(i2);
        vh.DAY_OF_MONTH.j(i3);
        return v0(i, yq0.k(i2), i3);
    }

    public static rl0 C0(long j) {
        long j2;
        vh.EPOCH_DAY.j(j);
        long j3 = 719468 + j;
        if (j3 < 0) {
            long j4 = ((j + 719469) / 146097) - 1;
            j2 = j4 * 400;
            j3 += (-j4) * 146097;
        } else {
            j2 = 0;
        }
        long j5 = ((j3 * 400) + 591) / 146097;
        long j6 = j3 - ((j5 / 400) + (((j5 / 4) + (j5 * 365)) - (j5 / 100)));
        if (j6 < 0) {
            j5--;
            j6 = j3 - ((j5 / 400) + (((j5 / 4) + (365 * j5)) - (j5 / 100)));
        }
        int i = (int) j6;
        int i2 = ((i * 5) + 2) / 153;
        int i3 = ((i2 + 2) % 12) + 1;
        int i4 = (i - (((i2 * 306) + 5) / 10)) + 1;
        long j7 = j5 + j2 + (i2 / 10);
        vh vhVar = vh.YEAR;
        return new rl0(vhVar.q.a(j7, vhVar), i3, i4);
    }

    public static rl0 D0(int i, int i2) {
        long j = i;
        vh.YEAR.j(j);
        vh.DAY_OF_YEAR.j(i2);
        nf0 nf0Var = nf0.p;
        boolean isLeapYear = nf0.isLeapYear(j);
        if (i2 == 366 && !isLeapYear) {
            throw new wr(fo.i(i, "Invalid date 'DayOfYear 366' as '", "' is not a leap year"));
        }
        yq0 k = yq0.k(((i2 - 1) / 31) + 1);
        if (i2 > (k.h(isLeapYear) + k.g(isLeapYear)) - 1) {
            k = yq0.q[(k.ordinal() + 13) % 12];
        }
        return v0(i, k, (i2 - k.g(isLeapYear)) + 1);
    }

    public static rl0 J0(int i, int i2, int i3) {
        if (i2 == 2) {
            nf0 nf0Var = nf0.p;
            i3 = Math.min(i3, nf0.isLeapYear((long) i) ? 29 : 28);
        } else if (i2 == 4 || i2 == 6 || i2 == 9 || i2 == 11) {
            i3 = Math.min(i3, 30);
        }
        return B0(i, i2, i3);
    }

    public static rl0 v0(int i, yq0 yq0Var, int i2) {
        if (i2 > 28) {
            nf0 nf0Var = nf0.p;
            if (i2 > yq0Var.h(nf0.isLeapYear(i))) {
                if (i2 == 29) {
                    throw new wr(fo.i(i, "Invalid date 'February 29' as '", "' is not a leap year"));
                }
                throw new wr("Invalid date '" + yq0Var.name() + " " + i2 + "'");
            }
        }
        return new rl0(i, yq0Var.ordinal() + 1, i2);
    }

    public static rl0 w0(te1 te1Var) {
        rl0 rl0Var = (rl0) te1Var.u(fu1.i);
        if (rl0Var != null) {
            return rl0Var;
        }
        StringBuilder sb = new StringBuilder("Unable to obtain LocalDate from TemporalAccessor: ");
        sb.append(te1Var);
        al1.h(sb, te1Var.getClass().getName());
        return null;
    }

    public final long A0(rl0 rl0Var) {
        return (((((rl0Var.w * 12) + (rl0Var.x - 1)) * 32) + rl0Var.y) - ((((this.w * 12) + (this.x - 1)) * 32) + this.y)) / 32;
    }

    @Override // defpackage.se1
    /* renamed from: E0, reason: merged with bridge method [inline-methods] */
    public final rl0 s(long j, xe1 xe1Var) {
        if (!(xe1Var instanceof yh)) {
            return (rl0) xe1Var.d(this, j);
        }
        switch (((yh) xe1Var).ordinal()) {
            case 7:
                return F0(j);
            case 8:
                return H0(j);
            case 9:
                return G0(j);
            case 10:
                return I0(j);
            case 11:
                return I0(us1.V(10, j));
            case 12:
                return I0(us1.V(100, j));
            case 13:
                return I0(us1.V(1000, j));
            case 14:
                vh vhVar = vh.ERA;
                return n(us1.T(i(vhVar), j), vhVar);
            default:
                b20.d(xe1Var);
                return null;
        }
    }

    public final rl0 F0(long j) {
        return j == 0 ? this : C0(us1.T(toEpochDay(), j));
    }

    public final rl0 G0(long j) {
        if (j == 0) {
            return this;
        }
        long j2 = (this.w * 12) + (this.x - 1) + j;
        vh vhVar = vh.YEAR;
        return J0(vhVar.q.a(us1.w(j2, 12L), vhVar), us1.x(12, j2) + 1, this.y);
    }

    public final rl0 H0(long j) {
        return F0(us1.V(7, j));
    }

    public final rl0 I0(long j) {
        if (j == 0) {
            return this;
        }
        vh vhVar = vh.YEAR;
        return J0(vhVar.q.a(this.w + j, vhVar), this.x, this.y);
    }

    @Override // defpackage.se1
    /* renamed from: K0, reason: merged with bridge method [inline-methods] */
    public final rl0 n(long j, ve1 ve1Var) {
        if (!(ve1Var instanceof vh)) {
            return (rl0) ve1Var.g(this, j);
        }
        vh vhVar = (vh) ve1Var;
        vhVar.j(j);
        int ordinal = vhVar.ordinal();
        short s = this.y;
        short s2 = this.x;
        int i = this.w;
        switch (ordinal) {
            case 15:
                return F0(j - y0().g());
            case 16:
                return F0(j - i(vh.ALIGNED_DAY_OF_WEEK_IN_MONTH));
            case 17:
                return F0(j - i(vh.ALIGNED_DAY_OF_WEEK_IN_YEAR));
            case 18:
                int i2 = (int) j;
                if (s != i2) {
                    return B0(i, s2, i2);
                }
                return this;
            case 19:
                int i3 = (int) j;
                if (z0() != i3) {
                    return D0(i, i3);
                }
                return this;
            case 20:
                return C0(j);
            case 21:
                return H0(j - i(vh.ALIGNED_WEEK_OF_MONTH));
            case 22:
                return H0(j - i(vh.ALIGNED_WEEK_OF_YEAR));
            case 23:
                int i4 = (int) j;
                if (s2 != i4) {
                    vh.MONTH_OF_YEAR.j(i4);
                    return J0(i, i4, s);
                }
                return this;
            case 24:
                return G0(j - i(vh.PROLEPTIC_MONTH));
            case 25:
                if (i < 1) {
                    j = 1 - j;
                }
                return M0((int) j);
            case 26:
                return M0((int) j);
            case 27:
                if (i(vh.ERA) != j) {
                    return M0(1 - i);
                }
                return this;
            default:
                throw new rk1(fo.k("Unsupported field: ", ve1Var));
        }
    }

    @Override // defpackage.se1
    /* renamed from: L0, reason: merged with bridge method [inline-methods] */
    public final rl0 t(ue1 ue1Var) {
        return ue1Var instanceof rl0 ? (rl0) ue1Var : (rl0) ue1Var.e(this);
    }

    public final rl0 M0(int i) {
        if (this.w == i) {
            return this;
        }
        vh.YEAR.j(i);
        return J0(i, this.x, this.y);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        wh whVar = (wh) obj;
        if (whVar instanceof rl0) {
            return u0((rl0) whVar);
        }
        int n = us1.n(toEpochDay(), whVar.toEpochDay());
        if (n != 0) {
            return n;
        }
        nf0 nf0Var = nf0.p;
        return 0;
    }

    @Override // defpackage.se1
    public final se1 d(long j, xe1 xe1Var) {
        long j2;
        if (j == Long.MIN_VALUE) {
            this = s(Long.MAX_VALUE, xe1Var);
            j2 = 1;
        } else {
            j2 = -j;
        }
        return this.s(j2, xe1Var);
    }

    @Override // defpackage.ue1
    public final se1 e(se1 se1Var) {
        return se1Var.n(toEpochDay(), vh.EPOCH_DAY);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof rl0) && u0((rl0) obj) == 0;
    }

    public final int hashCode() {
        int i = this.w;
        return (i & (-2048)) ^ (((i << 11) + (this.x << 6)) + this.y);
    }

    @Override // defpackage.te1
    public final long i(ve1 ve1Var) {
        return ve1Var instanceof vh ? ve1Var == vh.EPOCH_DAY ? toEpochDay() : ve1Var == vh.PROLEPTIC_MONTH ? (this.w * 12) + (this.x - 1) : x0(ve1Var) : ve1Var.h(this);
    }

    public final boolean isLeapYear() {
        nf0 nf0Var = nf0.p;
        return nf0.isLeapYear(this.w);
    }

    @Override // defpackage.se1
    public final long j(se1 se1Var, xe1 xe1Var) {
        rl0 w0 = w0(se1Var);
        if (!(xe1Var instanceof yh)) {
            return xe1Var.e(this, w0);
        }
        switch (((yh) xe1Var).ordinal()) {
            case 7:
                return w0.toEpochDay() - toEpochDay();
            case 8:
                return (w0.toEpochDay() - toEpochDay()) / 7;
            case 9:
                return A0(w0);
            case 10:
                return A0(w0) / 12;
            case 11:
                return A0(w0) / 120;
            case 12:
                return A0(w0) / 1200;
            case 13:
                return A0(w0) / 12000;
            case 14:
                vh vhVar = vh.ERA;
                return w0.i(vhVar) - i(vhVar);
            default:
                b20.d(xe1Var);
                return 0L;
        }
    }

    @Override // defpackage.vs, defpackage.te1
    public final int l(ve1 ve1Var) {
        return ve1Var instanceof vh ? x0(ve1Var) : super.l(ve1Var);
    }

    @Override // defpackage.wh, defpackage.te1
    public final boolean m(ve1 ve1Var) {
        return ve1Var instanceof vh ? ((vh) ve1Var).isDateBased() : ve1Var != null && ve1Var.d(this);
    }

    @Override // defpackage.vs, defpackage.te1
    public final gl1 o(ve1 ve1Var) {
        if (!(ve1Var instanceof vh)) {
            return ve1Var.e(this);
        }
        vh vhVar = (vh) ve1Var;
        if (!vhVar.isDateBased()) {
            throw new rk1(fo.k("Unsupported field: ", ve1Var));
        }
        int ordinal = vhVar.ordinal();
        short s = this.x;
        if (ordinal == 18) {
            return gl1.c(1L, s != 2 ? (s == 4 || s == 6 || s == 9 || s == 11) ? 30 : 31 : isLeapYear() ? 29 : 28);
        }
        if (ordinal == 19) {
            return gl1.c(1L, isLeapYear() ? 366 : 365);
        }
        if (ordinal != 21) {
            return ordinal != 25 ? vhVar.q : this.w <= 0 ? gl1.c(1L, 1000000000L) : gl1.c(1L, 999999999L);
        }
        return gl1.c(1L, (yq0.k(s) != yq0.p || isLeapYear()) ? 5L : 4L);
    }

    @Override // defpackage.wh
    public final long toEpochDay() {
        long j = this.w;
        long j2 = this.x;
        long j3 = 365 * j;
        long j4 = (((367 * j2) - 362) / 12) + (j >= 0 ? ((j + 399) / 400) + (((3 + j) / 4) - ((99 + j) / 100)) + j3 : j3 - ((j / (-400)) + ((j / (-4)) - (j / (-100))))) + (this.y - 1);
        if (j2 > 2) {
            j4 = !isLeapYear() ? j4 - 2 : j4 - 1;
        }
        return j4 - 719528;
    }

    public final String toString() {
        int i = this.w;
        int abs = Math.abs(i);
        StringBuilder sb = new StringBuilder(10);
        if (abs >= 1000) {
            if (i > 9999) {
                sb.append('+');
            }
            sb.append(i);
        } else if (i < 0) {
            sb.append(i - 10000);
            sb.deleteCharAt(1);
        } else {
            sb.append(i + UnityAdsConstants.AdOperations.SHOW_TIMEOUT_MS);
            sb.deleteCharAt(0);
        }
        short s = this.x;
        sb.append(s < 10 ? "-0" : "-");
        sb.append((int) s);
        short s2 = this.y;
        return fo.r(sb, s2 < 10 ? "-0" : "-", s2);
    }

    @Override // defpackage.wh, defpackage.vs, defpackage.te1
    public final Object u(we1 we1Var) {
        return we1Var == fu1.i ? this : super.u(we1Var);
    }

    public final int u0(rl0 rl0Var) {
        int i = this.w - rl0Var.w;
        return (i == 0 && (i = this.x - rl0Var.x) == 0) ? this.y - rl0Var.y : i;
    }

    public final int x0(ve1 ve1Var) {
        int i;
        int ordinal = ((vh) ve1Var).ordinal();
        short s = this.y;
        int i2 = this.w;
        switch (ordinal) {
            case 15:
                return y0().g();
            case 16:
                i = (s - 1) % 7;
                break;
            case 17:
                return ((z0() - 1) % 7) + 1;
            case 18:
                return s;
            case 19:
                return z0();
            case 20:
                throw new wr(fo.k("Field too large for an int: ", ve1Var));
            case 21:
                i = (s - 1) / 7;
                break;
            case 22:
                return ((z0() - 1) / 7) + 1;
            case 23:
                return this.x;
            case 24:
                throw new wr(fo.k("Field too large for an int: ", ve1Var));
            case 25:
                return i2 >= 1 ? i2 : 1 - i2;
            case 26:
                return i2;
            case 27:
                return i2 >= 1 ? 1 : 0;
            default:
                throw new rk1(fo.k("Unsupported field: ", ve1Var));
        }
        return i + 1;
    }

    public final ss y0() {
        return ss.h(us1.x(7, toEpochDay() + 3) + 1);
    }

    public final int z0() {
        return (yq0.k(this.x).g(isLeapYear()) + this.y) - 1;
    }
}
