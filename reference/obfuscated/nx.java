package defpackage;

import android.content.res.Resources;
import android.graphics.Color;
import android.os.Build;
import android.view.View;
import android.view.Window;
import com.sun.jna.Function;
import com.superwall.sdk.paywall.view.SuperwallPaywallActivity;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class nx {
    public static final int a = Color.argb(230, Function.USE_VARARGS, Function.USE_VARARGS, Function.USE_VARARGS);
    public static final int b = Color.argb(128, 27, 27, 27);

    public static final void a(g7 g7Var, md1 md1Var, md1 md1Var2) {
        md1Var.getClass();
        md1Var2.getClass();
        View decorView = g7Var.getWindow().getDecorView();
        decorView.getClass();
        o80 o80Var = md1Var.d;
        Resources resources = decorView.getResources();
        resources.getClass();
        boolean booleanValue = ((Boolean) o80Var.invoke(resources)).booleanValue();
        o80 o80Var2 = md1Var2.d;
        Resources resources2 = decorView.getResources();
        resources2.getClass();
        boolean booleanValue2 = ((Boolean) o80Var2.invoke(resources2)).booleanValue();
        int i = Build.VERSION.SDK_INT;
        xc sxVar = i >= 30 ? new sx() : i >= 29 ? new rx() : i >= 28 ? new qx() : i >= 26 ? new px() : new ox();
        Window window = g7Var.getWindow();
        window.getClass();
        sxVar.c0(md1Var, md1Var2, window, decorView, booleanValue, booleanValue2);
        Window window2 = g7Var.getWindow();
        window2.getClass();
        sxVar.f(window2);
    }

    public static void b(SuperwallPaywallActivity superwallPaywallActivity, md1 md1Var, md1 md1Var2, int i) {
        h10 h10Var = h10.s;
        if ((i & 1) != 0) {
            md1Var = new md1(0, 0, 0, h10Var);
        }
        if ((i & 2) != 0) {
            md1Var2 = new md1(a, b, 0, h10Var);
        }
        a(superwallPaywallActivity, md1Var, md1Var2);
    }
}
