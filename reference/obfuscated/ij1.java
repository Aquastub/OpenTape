package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ij1 extends rx0 {
    public static final ij1 c = new ij1(jj1.a);

    @Override // defpackage.j
    public final int d(Object obj) {
        return ((gj1) obj).p.length;
    }

    @Override // defpackage.ej, defpackage.j
    public final void f(xk xkVar, int i, Object obj) {
        hj1 hj1Var = (hj1) obj;
        hj1Var.getClass();
        int j = xkVar.e(this.b, i).j();
        hj1Var.b(hj1Var.d() + 1);
        int[] iArr = hj1Var.a;
        int i2 = hj1Var.b;
        hj1Var.b = i2 + 1;
        iArr[i2] = j;
    }

    @Override // defpackage.j
    public final Object g(Object obj) {
        int[] iArr = ((gj1) obj).p;
        hj1 hj1Var = new hj1();
        hj1Var.a = iArr;
        hj1Var.b = iArr.length;
        hj1Var.b(10);
        return hj1Var;
    }

    @Override // defpackage.rx0
    public final Object j() {
        return new gj1(new int[0]);
    }

    @Override // defpackage.rx0
    public final void k(yk ykVar, Object obj, int i) {
        int[] iArr = ((gj1) obj).p;
        ykVar.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            ykVar.s(this.b, i2).C(iArr[i2]);
        }
    }
}
