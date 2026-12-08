package defpackage;

import android.view.View;
import com.owner.tapee.SettingsActivity;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j81 implements View.OnClickListener {
    public final /* synthetic */ int p;
    public final /* synthetic */ SettingsActivity q;

    public /* synthetic */ j81(SettingsActivity settingsActivity, int i) {
        this.p = i;
        this.q = settingsActivity;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.p;
        SettingsActivity settingsActivity = this.q;
        switch (i) {
            case 0:
                int i2 = SettingsActivity.s;
                mc1.b(settingsActivity, "settings", null);
                break;
            case 1:
                int i3 = SettingsActivity.s;
                settingsActivity.finish();
                break;
            default:
                int i4 = SettingsActivity.s;
                us1.c0(settingsActivity, new h81(settingsActivity, 2));
                break;
        }
    }
}
