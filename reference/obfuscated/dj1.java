package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class dj1 extends rx0 {
    public static final dj1 c = new dj1(ej1.a);

    @Override // defpackage.j
    public final int d(Object obj) {
        return ((bj1) obj).p.length;
    }

    @Override // defpackage.ej, defpackage.j
    public final void f(xk xkVar, int i, Object obj) {
        cj1 cj1Var = (cj1) obj;
        cj1Var.getClass();
        byte D = xkVar.e(this.b, i).D();
        cj1Var.b(cj1Var.d() + 1);
        byte[] bArr = cj1Var.a;
        int i2 = cj1Var.b;
        cj1Var.b = i2 + 1;
        bArr[i2] = D;
    }

    @Override // defpackage.j
    public final Object g(Object obj) {
        byte[] bArr = ((bj1) obj).p;
        cj1 cj1Var = new cj1();
        cj1Var.a = bArr;
        cj1Var.b = bArr.length;
        cj1Var.b(10);
        return cj1Var;
    }

    @Override // defpackage.rx0
    public final Object j() {
        return new bj1(new byte[0]);
    }

    @Override // defpackage.rx0
    public final void k(yk ykVar, Object obj, int i) {
        byte[] bArr = ((bj1) obj).p;
        ykVar.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            ykVar.s(this.b, i2).h(bArr[i2]);
        }
    }
}
