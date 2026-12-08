package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class xh extends kt implements ue1, Comparable {
    @Override // defpackage.vs, defpackage.te1
    public Object u(we1 we1Var) {
        if (we1Var == fu1.e) {
            ((sl0) this).w.getClass();
            return nf0.p;
        }
        if (we1Var == fu1.f) {
            return yh.NANOS;
        }
        if (we1Var == fu1.i) {
            return rl0.C0(((sl0) this).w.toEpochDay());
        }
        if (we1Var == fu1.j) {
            return ((sl0) this).x;
        }
        if (we1Var == fu1.g || we1Var == fu1.d || we1Var == fu1.h) {
            return null;
        }
        return super.u(we1Var);
    }

    public final long u0(ks1 ks1Var) {
        us1.Q(ks1Var, "offset");
        return ((((sl0) this).w.toEpochDay() * 86400) + r4.x.H0()) - ks1Var.q;
    }
}
