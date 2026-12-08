package defpackage;

import android.content.SharedPreferences;
import android.util.Log;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.AlarmManagerSchedulerBroadcastReceiver;
import com.owner.tapee.TapeeApp;
import com.superwall.sdk.Superwall;
import com.superwall.sdk.paywall.presentation.PublicPresentationKt;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class a5 implements Runnable {
    public final /* synthetic */ int p;

    public /* synthetic */ a5(int i) {
        this.p = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.p) {
            case 0:
                int i = AlarmManagerSchedulerBroadcastReceiver.a;
                break;
            case 1:
                bf bfVar = fz.c;
                if (bfVar == null) {
                    fz.d = true;
                    break;
                } else {
                    bfVar.run();
                    break;
                }
            case 2:
                if (qv0.d && !qv0.f) {
                    qv0.a();
                    break;
                }
                break;
            case 3:
                try {
                    PublicPresentationKt.dismissSync(Superwall.Companion.getInstance());
                    break;
                } catch (Throwable th) {
                    Log.w("SuperwallManager", "dismiss del paywall tardivo fallito: " + th.getMessage());
                    return;
                }
            case 4:
                ((SharedPreferences) TapeeApp.v.q).edit().putBoolean("onboarding_paywall_shown", true).apply();
                break;
            case 5:
                ((SharedPreferences) TapeeApp.v.q).edit().putLong("next_entry_paywall_time", System.currentTimeMillis() + 259200000).apply();
                break;
            default:
                ((SharedPreferences) TapeeApp.v.q).edit().putLong("next_entry_paywall_time", System.currentTimeMillis() + 86400000).apply();
                break;
        }
    }
}
