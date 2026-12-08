package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class px extends xc {
    @Override // defpackage.xc
    public void c0(md1 md1Var, md1 md1Var2, Window window, View view, boolean z, boolean z2) {
        md1Var.getClass();
        md1Var2.getClass();
        window.getClass();
        view.getClass();
        kr1.H(window, false);
        window.setStatusBarColor(z ? md1Var.b : md1Var.a);
        window.setNavigationBarColor(z2 ? md1Var2.b : md1Var2.a);
        u70 u70Var = new u70(view);
        int i = Build.VERSION.SDK_INT;
        fu1 mq1Var = i >= 35 ? new mq1(window, u70Var) : i >= 30 ? new lq1(window, u70Var) : i >= 26 ? new jq1(window, u70Var) : new iq1(window, u70Var);
        mq1Var.D(!z);
        mq1Var.C(!z2);
    }
}
