package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class wh extends kt implements ue1, Comparable {
    @Override // defpackage.te1
    public abstract boolean m(ve1 ve1Var);

    public abstract long toEpochDay();

    @Override // defpackage.vs, defpackage.te1
    public Object u(we1 we1Var) {
        if (we1Var == fu1.e) {
            return nf0.p;
        }
        if (we1Var == fu1.f) {
            return yh.DAYS;
        }
        if (we1Var == fu1.i) {
            return rl0.C0(toEpochDay());
        }
        if (we1Var == fu1.j || we1Var == fu1.g || we1Var == fu1.d || we1Var == fu1.h) {
            return null;
        }
        return super.u(we1Var);
    }
}
