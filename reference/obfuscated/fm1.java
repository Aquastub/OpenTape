package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class fm1 implements View.OnApplyWindowInsetsListener {
    public hq1 a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ bu0 c;

    public fm1(View view, bu0 bu0Var) {
        this.b = view;
        this.c = bu0Var;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        hq1 g = hq1.g(view, windowInsets);
        int i = Build.VERSION.SDK_INT;
        bu0 bu0Var = this.c;
        if (i < 30) {
            gm1.a(windowInsets, this.b);
            if (g.equals(this.a)) {
                return bu0Var.q(view, g).f();
            }
        }
        this.a = g;
        hq1 q = bu0Var.q(view, g);
        if (i >= 30) {
            return q.f();
        }
        WeakHashMap weakHashMap = pm1.a;
        view.requestApplyInsets();
        return q.f();
    }
}
