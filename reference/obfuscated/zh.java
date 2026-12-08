package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class zh extends kt implements Comparable {
    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        zh zhVar = (zh) obj;
        int n = us1.n(toEpochSecond(), zhVar.toEpochSecond());
        if (n != 0) {
            return n;
        }
        ss1 ss1Var = (ss1) this;
        sl0 sl0Var = ss1Var.w;
        int i = sl0Var.x.z;
        ss1 ss1Var2 = (ss1) zhVar;
        sl0 sl0Var2 = ss1Var2.w;
        int i2 = i - sl0Var2.x.z;
        if (i2 != 0 || (i2 = sl0Var.compareTo(sl0Var2)) != 0) {
            return i2;
        }
        int compareTo = ss1Var.y.getId().compareTo(ss1Var2.y.getId());
        if (compareTo != 0) {
            return compareTo;
        }
        sl0Var.w.getClass();
        nf0 nf0Var = nf0.p;
        sl0Var2.w.getClass();
        return 0;
    }

    @Override // defpackage.vs, defpackage.te1
    public int l(ve1 ve1Var) {
        if (!(ve1Var instanceof vh)) {
            return super.l(ve1Var);
        }
        int ordinal = ((vh) ve1Var).ordinal();
        if (ordinal != 28) {
            return ordinal != 29 ? ((ss1) this).w.l(ve1Var) : ((ss1) this).x.q;
        }
        throw new rk1(fo.k("Field too large for an int: ", ve1Var));
    }

    public final long toEpochSecond() {
        return ((((ss1) this).w.w.toEpochDay() * 86400) + r0.x.H0()) - r5.x.q;
    }

    @Override // defpackage.vs, defpackage.te1
    public Object u(we1 we1Var) {
        if (we1Var == fu1.d || we1Var == fu1.g) {
            return ((ss1) this).y;
        }
        if (we1Var != fu1.e) {
            return we1Var == fu1.f ? yh.NANOS : we1Var == fu1.h ? ((ss1) this).x : we1Var == fu1.i ? rl0.C0(((ss1) this).w.w.toEpochDay()) : we1Var == fu1.j ? ((ss1) this).w.x : super.u(we1Var);
        }
        ((ss1) this).w.w.getClass();
        return nf0.p;
    }
}
