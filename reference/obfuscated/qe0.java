package defpackage;

import java.io.IOException;
import java.io.Serializable;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class qe0 extends vs implements se1, ue1, Comparable, Serializable {
    public static final qe0 y = new qe0(0, 0);
    public final long w;
    public final int x;

    static {
        z0(-31557014167219200L, 0L);
        z0(31556889864403199L, 999999999L);
    }

    public qe0(int i, long j) {
        this.w = j;
        this.x = i;
    }

    public static qe0 v0(int i, long j) {
        if ((i | j) == 0) {
            return y;
        }
        if (j < -31557014167219200L || j > 31556889864403199L) {
            throw new wr("Instant exceeds minimum or maximum instant");
        }
        return new qe0(i, j);
    }

    public static qe0 w0(te1 te1Var) {
        try {
            return z0(te1Var.i(vh.INSTANT_SECONDS), te1Var.l(vh.NANO_OF_SECOND));
        } catch (wr e) {
            StringBuilder sb = new StringBuilder("Unable to obtain Instant from TemporalAccessor: ");
            sb.append(te1Var);
            String name = te1Var.getClass().getName();
            sb.append(", type ");
            sb.append(name);
            throw new wr(sb.toString(), e);
        }
    }

    public static qe0 x0() {
        ConcurrentHashMap concurrentHashMap = ks1.s;
        return y0(System.currentTimeMillis());
    }

    public static qe0 y0(long j) {
        return v0(us1.x(1000, j) * 1000000, us1.w(j, 1000L));
    }

    public static qe0 z0(long j, long j2) {
        return v0(us1.x(1000000000, j2), us1.T(j, us1.w(j2, 1000000000L)));
    }

    public final qe0 A0(long j, long j2) {
        if ((j | j2) == 0) {
            return this;
        }
        return z0(us1.T(us1.T(this.w, j), j2 / 1000000000), this.x + (j2 % 1000000000));
    }

    @Override // defpackage.se1
    /* renamed from: B0, reason: merged with bridge method [inline-methods] */
    public final qe0 s(long j, xe1 xe1Var) {
        if (!(xe1Var instanceof yh)) {
            return (qe0) xe1Var.d(this, j);
        }
        switch ((yh) xe1Var) {
            case NANOS:
                return A0(0L, j);
            case MICROS:
                return A0(j / 1000000, (j % 1000000) * 1000);
            case MINUTES:
                return A0(j / 1000, (j % 1000) * 1000000);
            case SECONDS:
                return A0(j, 0L);
            case MINUTES:
                return A0(us1.V(60, j), 0L);
            case HOURS:
                return A0(us1.V(3600, j), 0L);
            case HALF_DAYS:
                return A0(us1.V(43200, j), 0L);
            case DAYS:
                return A0(us1.V(86400, j), 0L);
            default:
                b20.d(xe1Var);
                return null;
        }
    }

    public final long C0(qe0 qe0Var) {
        long Y = us1.Y(qe0Var.w, this.w);
        long j = qe0Var.x - this.x;
        return (Y <= 0 || j >= 0) ? (Y >= 0 || j <= 0) ? Y : Y + 1 : Y - 1;
    }

    public final long D0() {
        long j = this.w;
        int i = this.x;
        return j >= 0 ? us1.T(us1.W(j, 1000L), i / 1000000) : us1.Y(us1.W(j + 1, 1000L), 1000 - (i / 1000000));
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
        return se1Var.n(this.w, vh.INSTANT_SECONDS).n(this.x, vh.NANO_OF_SECOND);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof qe0) {
            qe0 qe0Var = (qe0) obj;
            if (this.w == qe0Var.w && this.x == qe0Var.x) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        long j = this.w;
        return (this.x * 51) + ((int) (j ^ (j >>> 32)));
    }

    @Override // defpackage.te1
    public final long i(ve1 ve1Var) {
        int i;
        if (!(ve1Var instanceof vh)) {
            return ve1Var.h(this);
        }
        int ordinal = ((vh) ve1Var).ordinal();
        int i2 = this.x;
        if (ordinal == 0) {
            return i2;
        }
        if (ordinal == 2) {
            i = i2 / 1000;
        } else {
            if (ordinal != 4) {
                if (ordinal == 28) {
                    return this.w;
                }
                throw new rk1(fo.k("Unsupported field: ", ve1Var));
            }
            i = i2 / 1000000;
        }
        return i;
    }

    @Override // defpackage.se1
    public final long j(se1 se1Var, xe1 xe1Var) {
        qe0 w0 = w0(se1Var);
        if (!(xe1Var instanceof yh)) {
            return xe1Var.e(this, w0);
        }
        int ordinal = ((yh) xe1Var).ordinal();
        int i = this.x;
        long j = this.w;
        switch (ordinal) {
            case 0:
                return us1.T(us1.V(1000000000, us1.Y(w0.w, j)), w0.x - i);
            case 1:
                return us1.T(us1.V(1000000000, us1.Y(w0.w, j)), w0.x - i) / 1000;
            case 2:
                return us1.Y(w0.D0(), D0());
            case 3:
                return C0(w0);
            case 4:
                return C0(w0) / 60;
            case 5:
                return C0(w0) / 3600;
            case 6:
                return C0(w0) / 43200;
            case 7:
                return C0(w0) / 86400;
            default:
                b20.d(xe1Var);
                return 0L;
        }
    }

    @Override // defpackage.vs, defpackage.te1
    public final int l(ve1 ve1Var) {
        if (!(ve1Var instanceof vh)) {
            return super.o(ve1Var).a(ve1Var.h(this), ve1Var);
        }
        int ordinal = ((vh) ve1Var).ordinal();
        int i = this.x;
        if (ordinal == 0) {
            return i;
        }
        if (ordinal == 2) {
            return i / 1000;
        }
        if (ordinal == 4) {
            return i / 1000000;
        }
        throw new rk1(fo.k("Unsupported field: ", ve1Var));
    }

    @Override // defpackage.te1
    public final boolean m(ve1 ve1Var) {
        return ve1Var instanceof vh ? ve1Var == vh.INSTANT_SECONDS || ve1Var == vh.NANO_OF_SECOND || ve1Var == vh.MICRO_OF_SECOND || ve1Var == vh.MILLI_OF_SECOND : ve1Var != null && ve1Var.d(this);
    }

    @Override // defpackage.se1
    public final se1 n(long j, ve1 ve1Var) {
        if (!(ve1Var instanceof vh)) {
            return (qe0) ve1Var.g(this, j);
        }
        vh vhVar = (vh) ve1Var;
        vhVar.j(j);
        int ordinal = vhVar.ordinal();
        int i = this.x;
        long j2 = this.w;
        if (ordinal == 0) {
            return j != ((long) i) ? v0((int) j, j2) : this;
        }
        if (ordinal == 2) {
            int i2 = ((int) j) * 1000;
            return i2 != i ? v0(i2, j2) : this;
        }
        if (ordinal == 4) {
            int i3 = ((int) j) * 1000000;
            return i3 != i ? v0(i3, j2) : this;
        }
        if (ordinal == 28) {
            return j != j2 ? v0(i, j) : this;
        }
        throw new rk1(fo.k("Unsupported field: ", ve1Var));
    }

    @Override // defpackage.se1
    public final se1 t(rl0 rl0Var) {
        return (qe0) rl0Var.e(this);
    }

    public final String toString() {
        xr xrVar = xr.h;
        StringBuilder sb = new StringBuilder(32);
        try {
            xrVar.a.e(new j8(this, xrVar), sb);
            return sb.toString();
        } catch (IOException e) {
            throw new wr(e.getMessage(), e);
        }
    }

    @Override // defpackage.vs, defpackage.te1
    public final Object u(we1 we1Var) {
        if (we1Var == fu1.f) {
            return yh.NANOS;
        }
        if (we1Var == fu1.i || we1Var == fu1.j || we1Var == fu1.e || we1Var == fu1.d || we1Var == fu1.g || we1Var == fu1.h) {
            return null;
        }
        return we1Var.e(this);
    }

    @Override // java.lang.Comparable
    /* renamed from: u0, reason: merged with bridge method [inline-methods] */
    public final int compareTo(qe0 qe0Var) {
        int n = us1.n(this.w, qe0Var.w);
        return n != 0 ? n : this.x - qe0Var.x;
    }
}
