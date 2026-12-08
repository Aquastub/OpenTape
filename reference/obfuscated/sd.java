package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class sd extends rx0 {
    public static final sd c = new sd(td.a);

    @Override // defpackage.j
    public final int d(Object obj) {
        byte[] bArr = (byte[]) obj;
        bArr.getClass();
        return bArr.length;
    }

    @Override // defpackage.ej, defpackage.j
    public final void f(xk xkVar, int i, Object obj) {
        rd rdVar = (rd) obj;
        rdVar.getClass();
        byte h = xkVar.h(this.b, i);
        rdVar.b(rdVar.d() + 1);
        byte[] bArr = rdVar.a;
        int i2 = rdVar.b;
        rdVar.b = i2 + 1;
        bArr[i2] = h;
    }

    @Override // defpackage.j
    public final Object g(Object obj) {
        byte[] bArr = (byte[]) obj;
        bArr.getClass();
        rd rdVar = new rd();
        rdVar.a = bArr;
        rdVar.b = bArr.length;
        rdVar.b(10);
        return rdVar;
    }

    @Override // defpackage.rx0
    public final Object j() {
        return new byte[0];
    }

    @Override // defpackage.rx0
    public final void k(yk ykVar, Object obj, int i) {
        byte[] bArr = (byte[]) obj;
        ykVar.getClass();
        bArr.getClass();
        for (int i2 = 0; i2 < i; i2++) {
            ykVar.m(this.b, i2, bArr[i2]);
        }
    }
}
