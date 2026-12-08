package defpackage;

import android.view.MenuItem;
import android.view.Window;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class lg1 implements jg1, kp0 {
    public final /* synthetic */ mg1 p;

    public /* synthetic */ lg1(mg1 mg1Var) {
        this.p = mg1Var;
    }

    @Override // defpackage.kp0
    public void i(mp0 mp0Var) {
        mg1 mg1Var = this.p;
        boolean p = mg1Var.a.a.p();
        Window.Callback callback = mg1Var.b;
        if (p) {
            callback.onPanelClosed(FacebookMediationAdapter.ERROR_MAPPING_NATIVE_ASSETS, mp0Var);
        } else if (callback.onPreparePanel(0, null, mp0Var)) {
            callback.onMenuOpened(FacebookMediationAdapter.ERROR_MAPPING_NATIVE_ASSETS, mp0Var);
        }
    }

    @Override // defpackage.kp0
    public boolean m(mp0 mp0Var, MenuItem menuItem) {
        return false;
    }
}
