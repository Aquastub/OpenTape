package defpackage;

import com.owner.tapee.MainActivity;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oo0 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ ro0 q;

    public /* synthetic */ oo0(ro0 ro0Var, int i) {
        this.p = i;
        this.q = ro0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        ro0 ro0Var = this.q;
        switch (i) {
            case 0:
                MainActivity mainActivity = ro0Var.a;
                mainActivity.G.setVideo(false);
                mainActivity.B0();
                break;
            default:
                MainActivity mainActivity2 = ro0Var.a;
                o01 o01Var = mainActivity2.q1;
                if (o01Var != null && o01Var.D()) {
                    mainActivity2.t0();
                    break;
                } else if (mainActivity2.I0 && mainActivity2.J0) {
                    mainActivity2.v();
                    kr1.I(mainActivity2, "This video can't be played on this device", true);
                    break;
                }
                break;
        }
    }
}
