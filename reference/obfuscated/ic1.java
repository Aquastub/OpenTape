package defpackage;

import android.content.SharedPreferences;
import android.util.Log;
import com.owner.tapee.TapeeApp;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ic1 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ lc1 q;

    public /* synthetic */ ic1(lc1 lc1Var, int i) {
        this.p = i;
        this.q = lc1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean z;
        Runnable runnable;
        int i = this.p;
        lc1 lc1Var = this.q;
        switch (i) {
            case 0:
                String str = lc1Var.a;
                if (!lc1Var.h) {
                    if (!lc1Var.g) {
                        lc1Var.g = true;
                        mc1.b.removeCallbacks(lc1Var.f);
                        Log.d("SuperwallManager", "Paywall " + str + " a schermo");
                        ((SharedPreferences) TapeeApp.v.q).edit().putLong("last_auto_paywall_time", System.currentTimeMillis()).apply();
                        lc1Var.b.run();
                        break;
                    }
                } else {
                    Log.w("SuperwallManager", "Paywall " + str + " arrivato dopo il tetto di attesa: chiuso");
                    new Thread(new a5(3), "superwall-dismiss").start();
                    break;
                }
                break;
            default:
                boolean z2 = lc1Var.g;
                if (!z2 && !(z = lc1Var.i)) {
                    lc1Var.h = true;
                    if (!z2 && !z && (runnable = lc1Var.d) != null) {
                        runnable.run();
                    }
                    lc1Var.a("timeout (6000 ms)");
                    break;
                }
                break;
        }
    }
}
