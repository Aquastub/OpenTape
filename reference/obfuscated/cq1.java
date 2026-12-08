package defpackage;

import android.graphics.Insets;
import android.view.View;
import android.view.WindowInsets;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class cq1 extends bq1 {
    public static final hq1 w;

    static {
        WindowInsets windowInsets;
        windowInsets = WindowInsets.CONSUMED;
        w = hq1.g(null, windowInsets);
    }

    public cq1(hq1 hq1Var, WindowInsets windowInsets) {
        super(hq1Var, windowInsets);
    }

    @Override // defpackage.aq1, defpackage.wp1
    public le0 E(int i) {
        Insets insetsIgnoringVisibility;
        insetsIgnoringVisibility = this.c.getInsetsIgnoringVisibility(gq1.a(i));
        return le0.c(insetsIgnoringVisibility);
    }

    @Override // defpackage.aq1, defpackage.wp1, defpackage.eq1
    public le0 h(int i) {
        Insets insets;
        insets = this.c.getInsets(gq1.a(i));
        return le0.c(insets);
    }

    @Override // defpackage.wp1, defpackage.eq1
    public void n(View view) {
    }
}
