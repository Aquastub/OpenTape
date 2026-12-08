package defpackage;

import android.util.Size;
import com.google.android.gms.internal.ads.zzbtp;
import com.google.android.gms.internal.consent_sdk.zza;
import com.owner.tapee.SettingsActivity;
import com.owner.tapee.TapeeApp;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h81 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ SettingsActivity q;

    public /* synthetic */ h81(SettingsActivity settingsActivity, int i) {
        this.p = i;
        this.q = settingsActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        SettingsActivity settingsActivity = this.q;
        switch (i) {
            case 0:
                int i2 = SettingsActivity.s;
                Size size = TapeeApp.p;
                settingsActivity.k("https://discord.gg/yRTZ6Zerps", "com.discord");
                break;
            case 1:
                int i3 = SettingsActivity.s;
                Size size2 = TapeeApp.p;
                settingsActivity.k("https://www.tiktok.com/@jellolab", "com.zhiliaoapp.musically");
                break;
            case 2:
                int i4 = SettingsActivity.s;
                settingsActivity.i();
                break;
            case 3:
                int i5 = SettingsActivity.s;
                Size size3 = TapeeApp.p;
                settingsActivity.k("https://www.instagram.com/glitchee.android/", "com.instagram.android");
                break;
            case 4:
                int i6 = SettingsActivity.s;
                settingsActivity.k("https://jellolab.com/tapee-privacy-policy.html", null);
                break;
            case 5:
                int i7 = SettingsActivity.s;
                settingsActivity.k("https://jellolab.com/tapee-terms.html", null);
                break;
            default:
                int i8 = SettingsActivity.s;
                zzbtp zzbtpVar = z4.a;
                zza.a(settingsActivity).c().b(settingsActivity, new m4());
                break;
        }
    }
}
