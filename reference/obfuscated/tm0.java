package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class tm0 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ wm0 q;

    public /* synthetic */ tm0(wm0 wm0Var, int i) {
        this.p = i;
        this.q = wm0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        wm0 wm0Var = this.q;
        switch (i) {
            case 0:
                wm0Var.d();
                break;
            default:
                wm0Var.i = false;
                for (int i2 = 0; i2 < 30; i2++) {
                    n8 n8Var = xm0.m[i2];
                    if (!wm0Var.d.containsKey((String) n8Var.q) && !wm0Var.e.contains((String) n8Var.q)) {
                        wm0Var.b();
                        break;
                    }
                }
                break;
        }
    }
}
