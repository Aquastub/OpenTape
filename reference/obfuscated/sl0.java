package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class sl0 extends xh implements Serializable {
    public static final sl0 y = z0(rl0.z, tl0.A);
    public static final sl0 z = z0(rl0.A, tl0.B);
    public final rl0 w;
    public final tl0 x;

    public sl0(rl0 rl0Var, tl0 tl0Var) {
        this.w = rl0Var;
        this.x = tl0Var;
    }

    public static sl0 A0(long j, int i, ks1 ks1Var) {
        us1.Q(ks1Var, "offset");
        long j2 = j + ks1Var.q;
        long w = us1.w(j2, 86400L);
        int x = us1.x(86400, j2);
        rl0 C0 = rl0.C0(w);
        long j3 = x;
        tl0 tl0Var = tl0.A;
        vh.SECOND_OF_DAY.j(j3);
        vh.NANO_OF_SECOND.j(i);
        int i2 = (int) (j3 / 3600);
        long j4 = j3 - (i2 * 3600);
        return new sl0(C0, tl0.v0(i2, (int) (j4 / 60), (int) (j4 - (r7 * 60)), i));
    }

    public static sl0 x0(te1 te1Var) {
        if (te1Var instanceof sl0) {
            return (sl0) te1Var;
        }
        if (te1Var instanceof ss1) {
            return ((ss1) te1Var).w;
        }
        try {
            return new sl0(rl0.w0(te1Var), tl0.w0(te1Var));
        } catch (wr unused) {
            StringBuilder sb = new StringBuilder("Unable to obtain LocalDateTime from TemporalAccessor: ");
            sb.append(te1Var);
            al1.h(sb, te1Var.getClass().getName());
            return null;
        }
    }

    public static sl0 z0(rl0 rl0Var, tl0 tl0Var) {
        us1.Q(rl0Var, "date");
        us1.Q(tl0Var, "time");
        return new sl0(rl0Var, tl0Var);
    }

    @Override // defpackage.se1
    /* renamed from: B0, reason: merged with bridge method [inline-methods] */
    public final sl0 s(long j, xe1 xe1Var) {
        if (!(xe1Var instanceof yh)) {
            return (sl0) xe1Var.d(this, j);
        }
        int ordinal = ((yh) xe1Var).ordinal();
        tl0 tl0Var = this.x;
        rl0 rl0Var = this.w;
        switch (ordinal) {
            case 0:
                return D0(this.w, 0L, 0L, 0L, j);
            case 1:
                sl0 F0 = F0(rl0Var.F0(j / 86400000000L), tl0Var);
                return F0.D0(F0.w, 0L, 0L, 0L, (j % 86400000000L) * 1000);
            case 2:
                sl0 F02 = F0(rl0Var.F0(j / 86400000), tl0Var);
                return F02.D0(F02.w, 0L, 0L, 0L, (j % 86400000) * 1000000);
            case 3:
                return C0(j);
            case 4:
                return D0(this.w, 0L, j, 0L, 0L);
            case 5:
                return D0(this.w, j, 0L, 0L, 0L);
            case 6:
                sl0 F03 = F0(rl0Var.F0(j / 256), tl0Var);
                return F03.D0(F03.w, (j % 256) * 12, 0L, 0L, 0L);
            default:
                return F0(rl0Var.s(j, xe1Var), tl0Var);
        }
    }

    public final sl0 C0(long j) {
        return D0(this.w, 0L, 0L, j, 0L);
    }

    public final sl0 D0(rl0 rl0Var, long j, long j2, long j3, long j4) {
        long j5 = j | j2 | j3 | j4;
        tl0 tl0Var = this.x;
        if (j5 == 0) {
            return F0(rl0Var, tl0Var);
        }
        long j6 = j2 / 1440;
        long j7 = j / 24;
        long j8 = (j2 % 1440) * 60000000000L;
        long j9 = ((j % 24) * 3600000000000L) + j8 + ((j3 % 86400) * 1000000000) + (j4 % 86400000000000L);
        long G0 = tl0Var.G0();
        long j10 = j9 + G0;
        long w = us1.w(j10, 86400000000000L) + j7 + j6 + (j3 / 86400) + (j4 / 86400000000000L);
        long j11 = ((j10 % 86400000000000L) + 86400000000000L) % 86400000000000L;
        if (j11 != G0) {
            tl0Var = tl0.z0(j11);
        }
        return F0(rl0Var.F0(w), tl0Var);
    }

    @Override // defpackage.se1
    /* renamed from: E0, reason: merged with bridge method [inline-methods] */
    public final sl0 n(long j, ve1 ve1Var) {
        if (!(ve1Var instanceof vh)) {
            return (sl0) ve1Var.g(this, j);
        }
        boolean k = ((vh) ve1Var).k();
        tl0 tl0Var = this.x;
        rl0 rl0Var = this.w;
        return k ? F0(rl0Var, tl0Var.n(j, ve1Var)) : F0(rl0Var.n(j, ve1Var), tl0Var);
    }

    public final sl0 F0(rl0 rl0Var, tl0 tl0Var) {
        return (this.w == rl0Var && this.x == tl0Var) ? this : new sl0(rl0Var, tl0Var);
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
        return se1Var.n(this.w.toEpochDay(), vh.EPOCH_DAY).n(this.x.G0(), vh.NANO_OF_DAY);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof sl0) {
            sl0 sl0Var = (sl0) obj;
            if (this.w.equals(sl0Var.w) && this.x.equals(sl0Var.x)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.x.hashCode() ^ this.w.hashCode();
    }

    @Override // defpackage.te1
    public final long i(ve1 ve1Var) {
        return ve1Var instanceof vh ? ((vh) ve1Var).k() ? this.x.i(ve1Var) : this.w.i(ve1Var) : ve1Var.h(this);
    }

    @Override // defpackage.se1
    public final long j(se1 se1Var, xe1 xe1Var) {
        sl0 x0 = x0(se1Var);
        if (!(xe1Var instanceof yh)) {
            return xe1Var.e(this, x0);
        }
        yh yhVar = (yh) xe1Var;
        int compareTo = yhVar.compareTo(yh.DAYS);
        tl0 tl0Var = this.x;
        rl0 rl0Var = this.w;
        if (compareTo >= 0) {
            rl0 rl0Var2 = x0.w;
            tl0 tl0Var2 = x0.x;
            boolean z2 = false;
            if (rl0Var == null ? rl0Var2.toEpochDay() > rl0Var.toEpochDay() : rl0Var2.u0(rl0Var) > 0) {
                z2 = true;
            }
            if (z2 && tl0Var2.compareTo(tl0Var) < 0) {
                rl0Var2 = rl0Var2.F0(-1L);
            } else if (rl0Var == null ? rl0Var2.toEpochDay() < rl0Var.toEpochDay() : rl0Var2.u0(rl0Var) < 0) {
                if (tl0Var2.compareTo(tl0Var) > 0) {
                    rl0Var2 = rl0Var2.F0(1L);
                }
            }
            return rl0Var.j(rl0Var2, xe1Var);
        }
        rl0 rl0Var3 = x0.w;
        rl0Var.getClass();
        long epochDay = rl0Var3.toEpochDay() - rl0Var.toEpochDay();
        long G0 = x0.x.G0() - tl0Var.G0();
        if (epochDay > 0 && G0 < 0) {
            epochDay--;
            G0 += 86400000000000L;
        } else if (epochDay < 0 && G0 > 0) {
            epochDay++;
            G0 -= 86400000000000L;
        }
        switch (yhVar) {
            case NANOS:
                return us1.T(us1.W(epochDay, 86400000000000L), G0);
            case MICROS:
                return us1.T(us1.W(epochDay, 86400000000L), G0 / 1000);
            case MINUTES:
                return us1.T(us1.W(epochDay, 86400000L), G0 / 1000000);
            case SECONDS:
                return us1.T(us1.V(86400, epochDay), G0 / 1000000000);
            case MINUTES:
                return us1.T(us1.V(1440, epochDay), G0 / 60000000000L);
            case HOURS:
                return us1.T(us1.V(24, epochDay), G0 / 3600000000000L);
            case HALF_DAYS:
                return us1.T(us1.V(2, epochDay), G0 / 43200000000000L);
            default:
                b20.d(xe1Var);
                return 0L;
        }
    }

    @Override // defpackage.vs, defpackage.te1
    public final int l(ve1 ve1Var) {
        return ve1Var instanceof vh ? ((vh) ve1Var).k() ? this.x.l(ve1Var) : this.w.l(ve1Var) : super.l(ve1Var);
    }

    @Override // defpackage.te1
    public final boolean m(ve1 ve1Var) {
        if (!(ve1Var instanceof vh)) {
            return ve1Var != null && ve1Var.d(this);
        }
        vh vhVar = (vh) ve1Var;
        return vhVar.isDateBased() || vhVar.k();
    }

    @Override // defpackage.vs, defpackage.te1
    public final gl1 o(ve1 ve1Var) {
        return ve1Var instanceof vh ? ((vh) ve1Var).k() ? this.x.o(ve1Var) : this.w.o(ve1Var) : ve1Var.e(this);
    }

    @Override // defpackage.se1
    public final se1 t(rl0 rl0Var) {
        return F0(rl0Var, this.x);
    }

    public final String toString() {
        return this.w.toString() + 'T' + this.x.toString();
    }

    @Override // defpackage.xh, defpackage.vs, defpackage.te1
    public final Object u(we1 we1Var) {
        return we1Var == fu1.i ? this.w : super.u(we1Var);
    }

    @Override // java.lang.Comparable
    /* renamed from: v0, reason: merged with bridge method [inline-methods] */
    public final int compareTo(xh xhVar) {
        int n;
        if (xhVar instanceof sl0) {
            return w0((sl0) xhVar);
        }
        rl0 rl0Var = ((sl0) xhVar).w;
        rl0 rl0Var2 = this.w;
        if (rl0Var != null) {
            n = rl0Var2.u0(rl0Var);
        } else {
            n = us1.n(rl0Var2.toEpochDay(), rl0Var.toEpochDay());
            if (n == 0) {
                nf0 nf0Var = nf0.p;
                n = 0;
            }
        }
        if (n != 0) {
            return n;
        }
        sl0 sl0Var = (sl0) xhVar;
        int compareTo = this.x.compareTo(sl0Var.x);
        if (compareTo != 0) {
            return compareTo;
        }
        rl0Var2.getClass();
        nf0 nf0Var2 = nf0.p;
        sl0Var.w.getClass();
        return 0;
    }

    public final int w0(sl0 sl0Var) {
        int u0 = this.w.u0(sl0Var.w);
        return u0 == 0 ? this.x.compareTo(sl0Var.x) : u0;
    }

    public final boolean y0(sl0 sl0Var) {
        if (sl0Var != null) {
            return w0(sl0Var) < 0;
        }
        long epochDay = this.w.toEpochDay();
        long epochDay2 = sl0Var.w.toEpochDay();
        if (epochDay >= epochDay2) {
            return epochDay == epochDay2 && this.x.G0() < sl0Var.x.G0();
        }
        return true;
    }
}
