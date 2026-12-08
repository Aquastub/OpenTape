package defpackage;

import android.content.SharedPreferences;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.util.Log;
import com.github.javiersantos.piracychecker.callbacks.PiracyCheckerCallback;
import com.github.javiersantos.piracychecker.enums.PiracyCheckerError;
import com.github.javiersantos.piracychecker.enums.PirateApp;
import com.owner.tapee.MainActivity;
import com.owner.tapee.TapeeApp;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ln0 extends PiracyCheckerCallback {
    public final /* synthetic */ MainActivity a;

    public ln0(MainActivity mainActivity) {
        this.a = mainActivity;
    }

    @Override // com.github.javiersantos.piracychecker.callbacks.AllowCallback
    public final void a() {
        ((SharedPreferences) TapeeApp.v.q).edit().putInt("license_failures", 0).apply();
    }

    @Override // com.github.javiersantos.piracychecker.callbacks.DoNotAllowCallback
    public final void b(PiracyCheckerError piracyCheckerError, PirateApp pirateApp) {
        Network activeNetwork;
        NetworkCapabilities networkCapabilities;
        byte[] bArr = MainActivity.U1;
        MainActivity mainActivity = this.a;
        if (pirateApp != null || piracyCheckerError == PiracyCheckerError.SIGNATURE_NOT_VALID || piracyCheckerError == PiracyCheckerError.PIRATE_APP_INSTALLED || piracyCheckerError == PiracyCheckerError.BLOCK_PIRATE_APP) {
            fu1.p(mainActivity);
            TapeeApp.u.b(null, "altered_app");
            return;
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) mainActivity.getSystemService("connectivity");
            if (connectivityManager != null && (activeNetwork = connectivityManager.getActiveNetwork()) != null && (networkCapabilities = connectivityManager.getNetworkCapabilities(activeNetwork)) != null) {
                if (networkCapabilities.hasCapability(16)) {
                    int i = ((SharedPreferences) TapeeApp.v.q).getInt("license_failures", 0) + 1;
                    ((SharedPreferences) TapeeApp.v.q).edit().putInt("license_failures", i).apply();
                    Log.w("Licensing", "Licenza non verificata (" + piracyCheckerError + "), fallimento " + i);
                    if (i < 3 || mainActivity.I() || mainActivity.isFinishing() || mainActivity.isDestroyed()) {
                        return;
                    }
                    fu1.p(mainActivity);
                    TapeeApp.u.b(null, "altered_app");
                    return;
                }
            }
        } catch (RuntimeException unused) {
        }
        Log.w("Licensing", "Licenza non verificata senza rete (" + piracyCheckerError + "): ignorata");
    }
}
