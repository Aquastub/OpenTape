package defpackage;

import android.app.Activity;
import android.os.Bundle;
import com.owner.tapee.TapeeApp;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fy0 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ Activity q;
    public final /* synthetic */ String r;
    public final /* synthetic */ String s;
    public final /* synthetic */ Runnable t;

    public /* synthetic */ fy0(Activity activity, Runnable runnable, String str, String str2) {
        this.p = 2;
        this.r = str;
        this.s = str2;
        this.q = activity;
        this.t = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        Runnable runnable = this.t;
        Activity activity = this.q;
        String str = this.s;
        String str2 = this.r;
        switch (i) {
            case 0:
                Activity activity2 = this.q;
                boolean j = z4.j(activity2);
                String str3 = this.r;
                String str4 = this.s;
                Runnable runnable2 = this.t;
                if (!j) {
                    fu1.A(activity2, runnable2, str3, str4);
                    break;
                } else {
                    z4.b(activity2, new fy0(activity2, str3, str4, runnable2, 1));
                    break;
                }
            case 1:
                z4.c(activity);
                if (!activity.isFinishing() && !activity.isDestroyed()) {
                    if (!z4.j(activity)) {
                        kr1.I(activity, "Loading ad…", false);
                        fu1.A(activity, runnable, str2, str);
                        break;
                    } else if (!activity.isFinishing() && !activity.isDestroyed()) {
                        kr1.I(activity, "No ad available right now, try again later", false);
                        break;
                    }
                }
                break;
            default:
                ms[] msVarArr = dy0.a;
                TapeeApp.v.Q(str2, true);
                Bundle bundle = new Bundle();
                bundle.putString("feature", str);
                TapeeApp.u.b(bundle, "rewarded_unlock");
                if (!activity.isFinishing() && !activity.isDestroyed()) {
                    kr1.I(activity, "Unlocked for one recording!", false);
                    runnable.run();
                    break;
                }
                break;
        }
    }

    public /* synthetic */ fy0(Activity activity, String str, String str2, Runnable runnable, int i) {
        this.p = i;
        this.q = activity;
        this.r = str;
        this.s = str2;
        this.t = runnable;
    }
}
