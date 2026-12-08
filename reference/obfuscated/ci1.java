package defpackage;

import android.view.ViewGroup;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ci1 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ ii1 q;

    public /* synthetic */ ci1(ii1 ii1Var, int i) {
        this.p = i;
        this.q = ii1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        ii1 ii1Var = this.q;
        switch (i) {
            case 0:
                ii1Var.d();
                if (ii1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) ii1Var.getParent()).removeView(ii1Var);
                }
                ii1Var.u.removeView(ii1Var.v);
                break;
            default:
                ii1Var.d();
                if (ii1Var.getParent() instanceof ViewGroup) {
                    ((ViewGroup) ii1Var.getParent()).removeView(ii1Var);
                }
                ii1Var.u.removeView(ii1Var.v);
                break;
        }
    }
}
