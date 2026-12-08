package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ue0 extends rx0 {
    public static final ue0 c = new ue0(ye0.a);

    @Override // defpackage.j
    public final int d(Object obj) {
        int[] iArr = (int[]) obj;
        iArr.getClass();
        return iArr.length;
    }

    @Override // defpackage.ej, defpackage.j
    public final void f(xk xkVar, int i, Object obj) {
        se0 se0Var = (se0) obj;
        se0Var.getClass();
        int l = xkVar.l(this.b, i);
        se0Var.b(se0Var.d() + 1);
        int[] iArr = se0Var.a;
        int i2 = se0Var.b;
        se0Var.b = i2 + 1;
        iArr[i2] = l;
    }

    @Override // defpackage.j
    public final Object g(Object obj) {
        int[] iArr = (int[]) obj;
        iArr.getClass();
        se0 se0Var = new se0();
        se0Var.a = iArr;
        se0Var.b = iArr.length;
        se0Var.b(10);
        return se0Var;
    }

    @Override // defpackage.rx0
    public final Object j() {
        return new int[0];
    }

    @Override // defpackage.rx0
    public final void k(yk ykVar, Object obj, int i) {
        int[] iArr = (int[]) obj;
        ykVar.getClass();
        iArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            ykVar.z(i2, iArr[i2], this.b);
        }
    }
}
