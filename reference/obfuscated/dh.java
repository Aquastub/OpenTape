package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class dh extends rx0 {
    public static final dh c = new dh(fh.a);

    @Override // defpackage.j
    public final int d(Object obj) {
        char[] cArr = (char[]) obj;
        cArr.getClass();
        return cArr.length;
    }

    @Override // defpackage.ej, defpackage.j
    public final void f(xk xkVar, int i, Object obj) {
        bh bhVar = (bh) obj;
        bhVar.getClass();
        char f = xkVar.f(this.b, i);
        bhVar.b(bhVar.d() + 1);
        char[] cArr = bhVar.a;
        int i2 = bhVar.b;
        bhVar.b = i2 + 1;
        cArr[i2] = f;
    }

    @Override // defpackage.j
    public final Object g(Object obj) {
        char[] cArr = (char[]) obj;
        cArr.getClass();
        bh bhVar = new bh();
        bhVar.a = cArr;
        bhVar.b = cArr.length;
        bhVar.b(10);
        return bhVar;
    }

    @Override // defpackage.rx0
    public final Object j() {
        return new char[0];
    }

    @Override // defpackage.rx0
    public final void k(yk ykVar, Object obj, int i) {
        char[] cArr = (char[]) obj;
        ykVar.getClass();
        cArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            ykVar.B(this.b, i2, cArr[i2]);
        }
    }
}
