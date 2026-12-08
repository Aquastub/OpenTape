package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class wt0 extends kt implements ue1, Comparable, Serializable {
    public static final po y;
    public final sl0 w;
    public final ks1 x;

    static {
        sl0 sl0Var = sl0.y;
        ks1 ks1Var = ks1.w;
        sl0Var.getClass();
        new wt0(sl0Var, ks1Var);
        sl0 sl0Var2 = sl0.z;
        ks1 ks1Var2 = ks1.v;
        sl0Var2.getClass();
        new wt0(sl0Var2, ks1Var2);
        y = new po(23);
    }

    public wt0(sl0 sl0Var, ks1 ks1Var) {
        us1.Q(sl0Var, "dateTime");
        this.w = sl0Var;
        us1.Q(ks1Var, "offset");
        this.x = ks1Var;
    }

    public static wt0 u0(te1 te1Var) {
        if (te1Var instanceof wt0) {
            return (wt0) te1Var;
        }
        try {
            ks1 q = ks1.q(te1Var);
            try {
                return new wt0(sl0.x0(te1Var), q);
            } catch (wr unused) {
                return v0(qe0.w0(te1Var), q);
            }
        } catch (wr unused2) {
            StringBuilder sb = new StringBuilder("Unable to obtain OffsetDateTime from TemporalAccessor: ");
            sb.append(te1Var);
            al1.h(sb, te1Var.getClass().getName());
            return null;
        }
    }

    public static wt0 v0(qe0 qe0Var, js1 js1Var) {
        us1.Q(qe0Var, "instant");
        us1.Q(js1Var, "zone");
        ks1 a = js1Var.h().a(qe0Var);
        return new wt0(sl0.A0(qe0Var.w, qe0Var.x, a), a);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        wt0 wt0Var = (wt0) obj;
        ks1 ks1Var = wt0Var.x;
        sl0 sl0Var = wt0Var.w;
        ks1 ks1Var2 = this.x;
        boolean equals = ks1Var2.equals(ks1Var);
        sl0 sl0Var2 = this.w;
        if (equals) {
            return sl0Var2.compareTo(sl0Var);
        }
        int n = us1.n(sl0Var2.u0(ks1Var2), sl0Var.u0(wt0Var.x));
        return (n == 0 && (n = sl0Var2.x.z - sl0Var.x.z) == 0) ? sl0Var2.compareTo(sl0Var) : n;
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
        vh vhVar = vh.EPOCH_DAY;
        sl0 sl0Var = this.w;
        return se1Var.n(sl0Var.w.toEpochDay(), vhVar).n(sl0Var.x.G0(), vh.NANO_OF_DAY).n(this.x.q, vh.OFFSET_SECONDS);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof wt0) {
            wt0 wt0Var = (wt0) obj;
            if (this.w.equals(wt0Var.w) && this.x.equals(wt0Var.x)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.x.q ^ this.w.hashCode();
    }

    @Override // defpackage.te1
    public final long i(ve1 ve1Var) {
        if (!(ve1Var instanceof vh)) {
            return ve1Var.h(this);
        }
        int ordinal = ((vh) ve1Var).ordinal();
        ks1 ks1Var = this.x;
        sl0 sl0Var = this.w;
        return ordinal != 28 ? ordinal != 29 ? sl0Var.i(ve1Var) : ks1Var.q : sl0Var.u0(ks1Var);
    }

    @Override // defpackage.se1
    public final long j(se1 se1Var, xe1 xe1Var) {
        wt0 u0 = u0(se1Var);
        if (!(xe1Var instanceof yh)) {
            return xe1Var.e(this, u0);
        }
        ks1 ks1Var = u0.x;
        ks1 ks1Var2 = this.x;
        if (!ks1Var2.equals(ks1Var)) {
            u0 = new wt0(u0.w.C0(ks1Var2.q - ks1Var.q), ks1Var2);
        }
        return this.w.j(u0.w, xe1Var);
    }

    @Override // defpackage.vs, defpackage.te1
    public final int l(ve1 ve1Var) {
        if (!(ve1Var instanceof vh)) {
            return super.l(ve1Var);
        }
        int ordinal = ((vh) ve1Var).ordinal();
        if (ordinal != 28) {
            return ordinal != 29 ? this.w.l(ve1Var) : this.x.q;
        }
        throw new wr(fo.k("Field too large for an int: ", ve1Var));
    }

    @Override // defpackage.te1
    public final boolean m(ve1 ve1Var) {
        if (ve1Var instanceof vh) {
            return true;
        }
        return ve1Var != null && ve1Var.d(this);
    }

    @Override // defpackage.se1
    public final se1 n(long j, ve1 ve1Var) {
        if (!(ve1Var instanceof vh)) {
            return (wt0) ve1Var.g(this, j);
        }
        vh vhVar = (vh) ve1Var;
        int ordinal = vhVar.ordinal();
        ks1 ks1Var = this.x;
        sl0 sl0Var = this.w;
        return ordinal != 28 ? ordinal != 29 ? x0(sl0Var.n(j, ve1Var), ks1Var) : x0(sl0Var, ks1.w(vhVar.q.a(j, vhVar))) : v0(qe0.z0(j, sl0Var.x.z), ks1Var);
    }

    @Override // defpackage.vs, defpackage.te1
    public final gl1 o(ve1 ve1Var) {
        return ve1Var instanceof vh ? (ve1Var == vh.INSTANT_SECONDS || ve1Var == vh.OFFSET_SECONDS) ? ((vh) ve1Var).q : this.w.o(ve1Var) : ve1Var.e(this);
    }

    @Override // defpackage.se1
    public final se1 t(rl0 rl0Var) {
        sl0 sl0Var = this.w;
        return x0(sl0Var.F0(rl0Var, sl0Var.x), this.x);
    }

    public final String toString() {
        return this.w.toString() + this.x.r;
    }

    @Override // defpackage.vs, defpackage.te1
    public final Object u(we1 we1Var) {
        if (we1Var == fu1.e) {
            return nf0.p;
        }
        if (we1Var == fu1.f) {
            return yh.NANOS;
        }
        if (we1Var == fu1.h || we1Var == fu1.g) {
            return this.x;
        }
        hz0 hz0Var = fu1.i;
        sl0 sl0Var = this.w;
        if (we1Var == hz0Var) {
            return sl0Var.w;
        }
        if (we1Var == fu1.j) {
            return sl0Var.x;
        }
        if (we1Var == fu1.d) {
            return null;
        }
        return super.u(we1Var);
    }

    @Override // defpackage.se1
    /* renamed from: w0, reason: merged with bridge method [inline-methods] */
    public final wt0 s(long j, xe1 xe1Var) {
        return xe1Var instanceof yh ? x0(this.w.s(j, xe1Var), this.x) : (wt0) xe1Var.d(this, j);
    }

    public final wt0 x0(sl0 sl0Var, ks1 ks1Var) {
        return (this.w == sl0Var && this.x.equals(ks1Var)) ? this : new wt0(sl0Var, ks1Var);
    }
}
