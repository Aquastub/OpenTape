package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class ol0 extends xm1 {
    public static final f70 b = new f70(1);
    public final ga1 a = new ga1();

    @Override // defpackage.xm1
    public final void onCleared() {
        super.onCleared();
        ga1 ga1Var = this.a;
        int i = ga1Var.r;
        if (i > 0) {
            ga1Var.c(0).getClass();
            te0.y();
            return;
        }
        Object[] objArr = ga1Var.q;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        ga1Var.r = 0;
    }
}
