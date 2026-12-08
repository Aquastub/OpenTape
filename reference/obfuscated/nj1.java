package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class nj1 extends rx0 {
    public static final nj1 c = new nj1(oj1.a);

    @Override // defpackage.j
    public final int d(Object obj) {
        return ((lj1) obj).p.length;
    }

    @Override // defpackage.ej, defpackage.j
    public final void f(xk xkVar, int i, Object obj) {
        mj1 mj1Var = (mj1) obj;
        mj1Var.getClass();
        long m = xkVar.e(this.b, i).m();
        mj1Var.b(mj1Var.d() + 1);
        long[] jArr = mj1Var.a;
        int i2 = mj1Var.b;
        mj1Var.b = i2 + 1;
        jArr[i2] = m;
    }

    @Override // defpackage.j
    public final Object g(Object obj) {
        long[] jArr = ((lj1) obj).p;
        mj1 mj1Var = new mj1();
        mj1Var.a = jArr;
        mj1Var.b = jArr.length;
        mj1Var.b(10);
        return mj1Var;
    }

    @Override // defpackage.rx0
    public final Object j() {
        return new lj1(new long[0]);
    }

    @Override // defpackage.rx0
    public final void k(yk ykVar, Object obj, int i) {
        long[] jArr = ((lj1) obj).p;
        ykVar.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            ykVar.s(this.b, i2).r(jArr[i2]);
        }
    }
}
