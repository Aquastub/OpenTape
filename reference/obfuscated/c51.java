package defpackage;

import java.io.File;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class c51 implements d80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;

    public /* synthetic */ c51(Object obj, int i) {
        this.p = i;
        this.q = obj;
    }

    @Override // defpackage.d80
    public final Object invoke() {
        ak1 immediate$lambda$4;
        File createDataStore$lambda$3;
        int i = this.p;
        Object obj = this.q;
        switch (i) {
            case 0:
                return ef0.l0((en1) obj);
            case 1:
                k51 k51Var = (k51) obj;
                k51Var.getLifecycle().a(new p01(k51Var, 0));
                return ak1.a;
            case 2:
                c71 c71Var = (c71) obj;
                return Integer.valueOf(qd.t(c71Var, c71Var.k));
            default:
                throw new UnsupportedOperationException("Removed advertising/purchase SDK callback");
        }
    }
}
