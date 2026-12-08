package defpackage;

import java.io.Serializable;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ss1 extends zh implements Serializable {
    public final sl0 w;
    public final ks1 x;
    public final js1 y;

    public ss1(sl0 sl0Var, js1 js1Var, ks1 ks1Var) {
        this.w = sl0Var;
        this.x = ks1Var;
        this.y = js1Var;
    }

    public static ss1 u0(long j, int i, js1 js1Var) {
        ks1 a = js1Var.h().a(qe0.z0(j, i));
        return new ss1(sl0.A0(j, i, a), js1Var, a);
    }

    public static ss1 v0(sl0 sl0Var, js1 js1Var, ks1 ks1Var) {
        us1.Q(sl0Var, "localDateTime");
        us1.Q(js1Var, "zone");
        if (js1Var instanceof ks1) {
            return new ss1(sl0Var, js1Var, (ks1) js1Var);
        }
        ps1 h = js1Var.h();
        List c = h.c(sl0Var);
        if (c.size() == 1) {
            ks1Var = (ks1) c.get(0);
        } else if (c.size() == 0) {
            ls1 b = h.b(sl0Var);
            sl0Var = sl0Var.C0(bx.e(0, b.r.q - b.q.q).p);
            ks1Var = b.r;
        } else if (ks1Var == null || !c.contains(ks1Var)) {
            Object obj = c.get(0);
            us1.Q(obj, "offset");
            ks1Var = (ks1) obj;
        }
        return new ss1(sl0Var, js1Var, ks1Var);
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

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ss1) {
            ss1 ss1Var = (ss1) obj;
            if (this.w.equals(ss1Var.w) && this.x.equals(ss1Var.x) && this.y.equals(ss1Var.y)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.rotateLeft(this.y.hashCode(), 3) ^ (this.w.hashCode() ^ this.x.q);
    }

    @Override // defpackage.te1
    public final long i(ve1 ve1Var) {
        if (!(ve1Var instanceof vh)) {
            return ve1Var.h(this);
        }
        int ordinal = ((vh) ve1Var).ordinal();
        return ordinal != 28 ? ordinal != 29 ? this.w.i(ve1Var) : this.x.q : toEpochSecond();
    }

    @Override // defpackage.se1
    public final long j(se1 se1Var, xe1 xe1Var) {
        ss1 ss1Var;
        if (se1Var instanceof ss1) {
            ss1Var = (ss1) se1Var;
        } else {
            try {
                js1 g = js1.g(se1Var);
                vh vhVar = vh.INSTANT_SECONDS;
                if (se1Var.m(vhVar)) {
                    try {
                        ss1Var = u0(se1Var.i(vhVar), se1Var.l(vh.NANO_OF_SECOND), g);
                    } catch (wr unused) {
                    }
                }
                ss1Var = v0(sl0.x0(se1Var), g, null);
            } catch (wr unused2) {
                StringBuilder sb = new StringBuilder("Unable to obtain ZonedDateTime from TemporalAccessor: ");
                sb.append(se1Var);
                al1.h(sb, se1Var.getClass().getName());
                ss1Var = null;
            }
        }
        if (!(xe1Var instanceof yh)) {
            return xe1Var.e(this, ss1Var);
        }
        sl0 sl0Var = ss1Var.w;
        js1 js1Var = this.y;
        us1.Q(js1Var, "zone");
        if (!ss1Var.y.equals(js1Var)) {
            ss1Var = u0(sl0Var.u0(ss1Var.x), sl0Var.x.z, js1Var);
        }
        sl0 sl0Var2 = ss1Var.w;
        yh yhVar = (yh) xe1Var;
        int compareTo = yhVar.compareTo(yh.DAYS);
        sl0 sl0Var3 = this.w;
        return (compareTo < 0 || yhVar == yh.FOREVER) ? new wt0(sl0Var3, this.x).j(new wt0(sl0Var2, ss1Var.x), xe1Var) : sl0Var3.j(sl0Var2, xe1Var);
    }

    @Override // defpackage.zh, defpackage.vs, defpackage.te1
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
            return (ss1) ve1Var.g(this, j);
        }
        vh vhVar = (vh) ve1Var;
        int ordinal = vhVar.ordinal();
        js1 js1Var = this.y;
        sl0 sl0Var = this.w;
        if (ordinal == 28) {
            return u0(j, sl0Var.x.z, js1Var);
        }
        ks1 ks1Var = this.x;
        if (ordinal != 29) {
            return v0(sl0Var.n(j, ve1Var), js1Var, ks1Var);
        }
        ks1 w = ks1.w(vhVar.q.a(j, vhVar));
        return (w.equals(ks1Var) || !js1Var.h().d(sl0Var, w)) ? this : new ss1(sl0Var, js1Var, w);
    }

    @Override // defpackage.vs, defpackage.te1
    public final gl1 o(ve1 ve1Var) {
        return ve1Var instanceof vh ? (ve1Var == vh.INSTANT_SECONDS || ve1Var == vh.OFFSET_SECONDS) ? ((vh) ve1Var).q : this.w.o(ve1Var) : ve1Var.e(this);
    }

    @Override // defpackage.se1
    public final se1 t(rl0 rl0Var) {
        return v0(sl0.z0(rl0Var, this.w.x), this.y, this.x);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.w.toString());
        ks1 ks1Var = this.x;
        sb.append(ks1Var.r);
        String sb2 = sb.toString();
        js1 js1Var = this.y;
        if (ks1Var == js1Var) {
            return sb2;
        }
        return sb2 + '[' + js1Var.toString() + ']';
    }

    @Override // defpackage.zh, defpackage.vs, defpackage.te1
    public final Object u(we1 we1Var) {
        return we1Var == fu1.i ? this.w.w : super.u(we1Var);
    }

    @Override // defpackage.se1
    /* renamed from: w0, reason: merged with bridge method [inline-methods] */
    public final ss1 s(long j, xe1 xe1Var) {
        if (!(xe1Var instanceof yh)) {
            return (ss1) xe1Var.d(this, j);
        }
        yh yhVar = (yh) xe1Var;
        boolean z = yhVar.compareTo(yh.DAYS) >= 0 && yhVar != yh.FOREVER;
        ks1 ks1Var = this.x;
        js1 js1Var = this.y;
        sl0 sl0Var = this.w;
        if (z) {
            return v0(sl0Var.s(j, xe1Var), js1Var, ks1Var);
        }
        sl0 s = sl0Var.s(j, xe1Var);
        us1.Q(s, "localDateTime");
        us1.Q(ks1Var, "offset");
        us1.Q(js1Var, "zone");
        return u0(s.u0(ks1Var), s.x.z, js1Var);
    }
}
