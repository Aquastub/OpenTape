package defpackage;

import android.os.Build;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class rx extends qx {
    @Override // defpackage.px, defpackage.xc
    public void c0(md1 md1Var, md1 md1Var2, Window window, View view, boolean z, boolean z2) {
        md1Var.getClass();
        md1Var2.getClass();
        int i = md1Var2.c;
        window.getClass();
        view.getClass();
        kr1.H(window, false);
        window.setStatusBarColor(md1Var.c == 0 ? 0 : z ? md1Var.b : md1Var.a);
        window.setNavigationBarColor(i == 0 ? 0 : z2 ? md1Var2.b : md1Var2.a);
        window.setStatusBarContrastEnforced(false);
        window.setNavigationBarContrastEnforced(i == 0);
        u70 u70Var = new u70(view);
        int i2 = Build.VERSION.SDK_INT;
        fu1 mq1Var = i2 >= 35 ? new mq1(window, u70Var) : i2 >= 30 ? new lq1(window, u70Var) : i2 >= 26 ? new jq1(window, u70Var) : new iq1(window, u70Var);
        mq1Var.D(!z);
        mq1Var.C(!z2);
    }
}
