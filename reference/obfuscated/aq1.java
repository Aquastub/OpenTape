package defpackage;

import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class aq1 extends zp1 {
    public static final hq1 v;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        v = hq1.g(null, windowInsets);
    }

    public aq1(hq1 hq1Var, WindowInsets windowInsets) {
        super(hq1Var, windowInsets);
    }

    @Override // defpackage.wp1
    public le0 E(int i) {
        Insets insetsIgnoringVisibility;
        insetsIgnoringVisibility = this.c.getInsetsIgnoringVisibility(fq1.a(i));
        return le0.c(insetsIgnoringVisibility);
    }

    @Override // defpackage.wp1, defpackage.eq1
    public le0 h(int i) {
        Insets insets;
        insets = this.c.getInsets(fq1.a(i));
        return le0.c(insets);
    }

    @Override // defpackage.wp1, defpackage.eq1
    public final void d(View view) {
    }
}
