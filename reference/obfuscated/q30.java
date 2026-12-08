package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class q30 extends rx0 {
    public static final q30 c = new q30(r30.a);

    @Override // defpackage.j
    public final int d(Object obj) {
        float[] fArr = (float[]) obj;
        fArr.getClass();
        return fArr.length;
    }

    @Override // defpackage.ej, defpackage.j
    public final void f(xk xkVar, int i, Object obj) {
        p30 p30Var = (p30) obj;
        p30Var.getClass();
        float v = xkVar.v(this.b, i);
        p30Var.b(p30Var.d() + 1);
        float[] fArr = p30Var.a;
        int i2 = p30Var.b;
        p30Var.b = i2 + 1;
        fArr[i2] = v;
    }

    @Override // defpackage.j
    public final Object g(Object obj) {
        float[] fArr = (float[]) obj;
        fArr.getClass();
        p30 p30Var = new p30();
        p30Var.a = fArr;
        p30Var.b = fArr.length;
        p30Var.b(10);
        return p30Var;
    }

    @Override // defpackage.rx0
    public final Object j() {
        return new float[0];
    }

    @Override // defpackage.rx0
    public final void k(yk ykVar, Object obj, int i) {
        float[] fArr = (float[]) obj;
        ykVar.getClass();
        fArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            ykVar.E(this.b, i2, fArr[i2]);
        }
    }
}
