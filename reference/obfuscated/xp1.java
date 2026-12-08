package defpackage;

import android.view.WindowInsets;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class xp1 extends wp1 {
    public le0 r;

    public xp1(hq1 hq1Var, WindowInsets windowInsets) {
        super(hq1Var, windowInsets);
        this.r = null;
    }

    @Override // defpackage.eq1
    public hq1 b() {
        return hq1.g(null, this.c.consumeStableInsets());
    }

    @Override // defpackage.eq1
    public hq1 c() {
        return hq1.g(null, this.c.consumeSystemWindowInsets());
    }

    @Override // defpackage.eq1
    public final le0 j() {
        if (this.r == null) {
            WindowInsets windowInsets = this.c;
            this.r = le0.b(windowInsets.getStableInsetLeft(), windowInsets.getStableInsetTop(), windowInsets.getStableInsetRight(), windowInsets.getStableInsetBottom());
        }
        return this.r;
    }

    @Override // defpackage.eq1
    public boolean q() {
        return this.c.isConsumed();
    }

    @Override // defpackage.eq1
    public void v(le0 le0Var) {
        this.r = le0Var;
    }
}
