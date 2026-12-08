package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class qc extends rx0 {
    public static final qc c = new qc(rc.a);

    @Override // defpackage.j
    public final int d(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        zArr.getClass();
        return zArr.length;
    }

    @Override // defpackage.ej, defpackage.j
    public final void f(xk xkVar, int i, Object obj) {
        pc pcVar = (pc) obj;
        pcVar.getClass();
        boolean C = xkVar.C(this.b, i);
        pcVar.b(pcVar.d() + 1);
        boolean[] zArr = pcVar.a;
        int i2 = pcVar.b;
        pcVar.b = i2 + 1;
        zArr[i2] = C;
    }

    @Override // defpackage.j
    public final Object g(Object obj) {
        boolean[] zArr = (boolean[]) obj;
        zArr.getClass();
        pc pcVar = new pc();
        pcVar.a = zArr;
        pcVar.b = zArr.length;
        pcVar.b(10);
        return pcVar;
    }

    @Override // defpackage.rx0
    public final Object j() {
        return new boolean[0];
    }

    @Override // defpackage.rx0
    public final void k(yk ykVar, Object obj, int i) {
        boolean[] zArr = (boolean[]) obj;
        ykVar.getClass();
        zArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            ykVar.j(this.b, i2, zArr[i2]);
        }
    }
}
