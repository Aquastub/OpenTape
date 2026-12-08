package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class f91 extends rx0 {
    public static final f91 c = new f91(g91.a);

    @Override // defpackage.j
    public final int d(Object obj) {
        short[] sArr = (short[]) obj;
        sArr.getClass();
        return sArr.length;
    }

    @Override // defpackage.ej, defpackage.j
    public final void f(xk xkVar, int i, Object obj) {
        e91 e91Var = (e91) obj;
        e91Var.getClass();
        short x = xkVar.x(this.b, i);
        e91Var.b(e91Var.d() + 1);
        short[] sArr = e91Var.a;
        int i2 = e91Var.b;
        e91Var.b = i2 + 1;
        sArr[i2] = x;
    }

    @Override // defpackage.j
    public final Object g(Object obj) {
        short[] sArr = (short[]) obj;
        sArr.getClass();
        e91 e91Var = new e91();
        e91Var.a = sArr;
        e91Var.b = sArr.length;
        e91Var.b(10);
        return e91Var;
    }

    @Override // defpackage.rx0
    public final Object j() {
        return new short[0];
    }

    @Override // defpackage.rx0
    public final void k(yk ykVar, Object obj, int i) {
        short[] sArr = (short[]) obj;
        ykVar.getClass();
        sArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            ykVar.o(this.b, i2, sArr[i2]);
        }
    }
}
