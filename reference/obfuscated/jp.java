package defpackage;

import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.google.firebase.crashlytics.internal.settings.SettingsController;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class jp implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ CrashlyticsCore q;
    public final /* synthetic */ SettingsController r;

    public /* synthetic */ jp(CrashlyticsCore crashlyticsCore, SettingsController settingsController, int i) {
        this.p = i;
        this.q = crashlyticsCore;
        this.r = settingsController;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        SettingsController settingsController = this.r;
        CrashlyticsCore crashlyticsCore = this.q;
        switch (i) {
            case 0:
                crashlyticsCore.a(settingsController);
                break;
            default:
                crashlyticsCore.a(settingsController);
                break;
        }
    }
}
