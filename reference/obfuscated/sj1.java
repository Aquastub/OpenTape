package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class sj1 extends rx0 {
    public static final sj1 c = new sj1(tj1.a);

    @Override // defpackage.j
    public final int d(Object obj) {
        return ((qj1) obj).p.length;
    }

    @Override // defpackage.ej, defpackage.j
    public final void f(xk xkVar, int i, Object obj) {
        rj1 rj1Var = (rj1) obj;
        rj1Var.getClass();
        short o = xkVar.e(this.b, i).o();
        rj1Var.b(rj1Var.d() + 1);
        short[] sArr = rj1Var.a;
        int i2 = rj1Var.b;
        rj1Var.b = i2 + 1;
        sArr[i2] = o;
    }

    @Override // defpackage.j
    public final Object g(Object obj) {
        short[] sArr = ((qj1) obj).p;
        rj1 rj1Var = new rj1();
        rj1Var.a = sArr;
        rj1Var.b = sArr.length;
        rj1Var.b(10);
        return rj1Var;
    }

    @Override // defpackage.rx0
    public final Object j() {
        return new qj1(new short[0]);
    }

    @Override // defpackage.rx0
    public final void k(yk ykVar, Object obj, int i) {
        short[] sArr = ((qj1) obj).p;
        ykVar.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            ykVar.s(this.b, i2).v(sArr[i2]);
        }
    }
}
