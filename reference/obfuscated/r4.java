package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.util.Log;
import androidx.lifecycle.DefaultLifecycleObserver;
import com.google.android.gms.internal.ads.zzbtp;
import com.owner.tapee.MainActivity;
import com.owner.tapee.TapeeApp;
import java.util.Calendar;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class r4 implements DefaultLifecycleObserver {
    public final /* synthetic */ TapeeApp p;

    public r4(TapeeApp tapeeApp) {
        this.p = tapeeApp;
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStart(uj0 uj0Var) {
        mv0 c;
        io1 io1Var = TapeeApp.v;
        io1Var.getClass();
        Calendar calendar = Calendar.getInstance();
        boolean z = true;
        int i = calendar.get(6) + (calendar.get(1) * 1000);
        SharedPreferences sharedPreferences = (SharedPreferences) io1Var.q;
        if (sharedPreferences.getInt("last_active_day", 0) != i) {
            sharedPreferences.edit().putInt("last_active_day", i).putInt("active_days", sharedPreferences.getInt("active_days", 0) + 1).apply();
        }
        io1 io1Var2 = TapeeApp.v;
        SharedPreferences sharedPreferences2 = (SharedPreferences) io1Var2.q;
        long j = sharedPreferences2.getLong("last_background_time", 0L);
        boolean contains = sharedPreferences2.contains("ad_session");
        if (!contains || j == 0 || System.currentTimeMillis() - j >= 1800000) {
            sharedPreferences2.edit().putInt("ad_session", (contains ? sharedPreferences2.getInt("ad_session", 0) : io1Var2.G() ? 0 : 1) + 1).apply();
            Log.d("AdsManager", "Nuova sessione ads: " + ((SharedPreferences) TapeeApp.v.q).getInt("ad_session", 1));
        }
        boolean z2 = z4.n == 0;
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j2 = z4.o;
        if ((j2 != 0 && elapsedRealtime - j2 < 600000) || (!z2 && elapsedRealtime - z4.n < 60000)) {
            z = false;
        }
        z4.o = 0L;
        z4.p = z;
        if (z) {
            Activity activity = z4.m;
            if ((activity instanceof MainActivity) && (((c = nv0.c(activity)) == null || nv0.g(c) == null) && !z4.l)) {
                System.currentTimeMillis();
            }
        }
        z4.f = 0;
        zzbtp zzbtpVar = z4.a;
        z4.g = 0;
        Context applicationContext = this.p.getApplicationContext();
        if (z4.d && fz.e()) {
            z4.g(applicationContext);
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onStop(uj0 uj0Var) {
        z4.n = SystemClock.elapsedRealtime();
        ((SharedPreferences) TapeeApp.v.q).edit().putLong("last_background_time", System.currentTimeMillis()).apply();
    }
}
