package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class hm1 {
    public static hq1 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        hq1 g = hq1.g(null, rootWindowInsets);
        eq1 eq1Var = g.a;
        eq1Var.u(g);
        View rootView = view.getRootView();
        eq1Var.d(rootView);
        eq1Var.n(rootView);
        eq1Var.o();
        return g;
    }
}
