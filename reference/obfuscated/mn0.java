package defpackage;

import com.google.android.gms.internal.ads.zzbtp;
import com.owner.tapee.MainActivity;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mn0 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ kn0 q;

    public /* synthetic */ mn0(kn0 kn0Var, int i) {
        this.p = i;
        this.q = kn0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        kn0 kn0Var = this.q;
        switch (i) {
            case 0:
                MainActivity mainActivity = kn0Var.a;
                byte[] bArr = MainActivity.U1;
                zzbtp zzbtpVar = z4.a;
                if (fz.e() && z4.c) {
                    z4.g(mainActivity.getApplicationContext());
                }
                mainActivity.runOnUiThread(new bf(mainActivity, 15));
                mainActivity.o0.setVisibility(8);
                iv0 iv0Var = mainActivity.W0;
                if (iv0Var != null) {
                    iv0Var.R(false);
                }
                mainActivity.Y();
                mainActivity.D0();
                break;
            default:
                MainActivity mainActivity2 = kn0Var.a;
                mainActivity2.F();
                mainActivity2.w0.m();
                mainActivity2.o0.setVisibility(0);
                mainActivity2.j0(2);
                mainActivity2.y.setState(1);
                mainActivity2.y.setContentDescription("Stop recording");
                break;
        }
    }
}
