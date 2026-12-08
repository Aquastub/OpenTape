package defpackage;

import java.util.HashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ls extends vs {
    public final /* synthetic */ ms A;
    public boolean y;
    public js1 w = null;
    public final HashMap x = new HashMap();
    public final hw0 z = hw0.F;

    public ls(ms msVar) {
        this.A = msVar;
    }

    @Override // defpackage.te1
    public final long i(ve1 ve1Var) {
        HashMap hashMap = this.x;
        if (hashMap.containsKey(ve1Var)) {
            return ((Long) hashMap.get(ve1Var)).longValue();
        }
        throw new rk1(fo.k("Unsupported field: ", ve1Var));
    }

    @Override // defpackage.vs, defpackage.te1
    public final int l(ve1 ve1Var) {
        HashMap hashMap = this.x;
        if (hashMap.containsKey(ve1Var)) {
            return us1.Z(((Long) hashMap.get(ve1Var)).longValue());
        }
        throw new rk1(fo.k("Unsupported field: ", ve1Var));
    }

    @Override // defpackage.te1
    public final boolean m(ve1 ve1Var) {
        return this.x.containsKey(ve1Var);
    }

    public final String toString() {
        return this.x.toString() + ",null," + this.w;
    }

    @Override // defpackage.vs, defpackage.te1
    public final Object u(we1 we1Var) {
        if (we1Var == fu1.e) {
            return null;
        }
        return (we1Var == fu1.d || we1Var == fu1.g) ? this.w : super.u(we1Var);
    }
}
