package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class mw extends rx0 {
    public static final mw c = new mw(ow.a);

    @Override // defpackage.j
    public final int d(Object obj) {
        double[] dArr = (double[]) obj;
        dArr.getClass();
        return dArr.length;
    }

    @Override // defpackage.ej, defpackage.j
    public final void f(xk xkVar, int i, Object obj) {
        lw lwVar = (lw) obj;
        lwVar.getClass();
        double E = xkVar.E(this.b, i);
        lwVar.b(lwVar.d() + 1);
        double[] dArr = lwVar.a;
        int i2 = lwVar.b;
        lwVar.b = i2 + 1;
        dArr[i2] = E;
    }

    @Override // defpackage.j
    public final Object g(Object obj) {
        double[] dArr = (double[]) obj;
        dArr.getClass();
        lw lwVar = new lw();
        lwVar.a = dArr;
        lwVar.b = dArr.length;
        lwVar.b(10);
        return lwVar;
    }

    @Override // defpackage.rx0
    public final Object j() {
        return new double[0];
    }

    @Override // defpackage.rx0
    public final void k(yk ykVar, Object obj, int i) {
        double[] dArr = (double[]) obj;
        ykVar.getClass();
        dArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            ykVar.l(this.b, i2, dArr[i2]);
        }
    }
}
