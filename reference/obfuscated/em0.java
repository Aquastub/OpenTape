package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class em0 extends rx0 {
    public static final em0 c = new em0(hm0.a);

    @Override // defpackage.j
    public final int d(Object obj) {
        long[] jArr = (long[]) obj;
        jArr.getClass();
        return jArr.length;
    }

    @Override // defpackage.ej, defpackage.j
    public final void f(xk xkVar, int i, Object obj) {
        dm0 dm0Var = (dm0) obj;
        dm0Var.getClass();
        long q = xkVar.q(this.b, i);
        dm0Var.b(dm0Var.d() + 1);
        long[] jArr = dm0Var.a;
        int i2 = dm0Var.b;
        dm0Var.b = i2 + 1;
        jArr[i2] = q;
    }

    @Override // defpackage.j
    public final Object g(Object obj) {
        long[] jArr = (long[]) obj;
        jArr.getClass();
        dm0 dm0Var = new dm0();
        dm0Var.a = jArr;
        dm0Var.b = jArr.length;
        dm0Var.b(10);
        return dm0Var;
    }

    @Override // defpackage.rx0
    public final Object j() {
        return new long[0];
    }

    @Override // defpackage.rx0
    public final void k(yk ykVar, Object obj, int i) {
        long[] jArr = (long[]) obj;
        ykVar.getClass();
        jArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            ykVar.g(this.b, i2, jArr[i2]);
        }
    }
}
