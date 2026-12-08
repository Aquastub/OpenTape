package defpackage;

import android.graphics.Insets;
import android.view.WindowInsets;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class zp1 extends yp1 {
    public le0 s;
    public le0 t;
    public le0 u;

    public zp1(hq1 hq1Var, WindowInsets windowInsets) {
        super(hq1Var, windowInsets);
        this.s = null;
        this.t = null;
        this.u = null;
    }

    @Override // defpackage.eq1
    public le0 i() {
        Insets mandatorySystemGestureInsets;
        if (this.t == null) {
            mandatorySystemGestureInsets = this.c.getMandatorySystemGestureInsets();
            this.t = le0.c(mandatorySystemGestureInsets);
        }
        return this.t;
    }

    @Override // defpackage.eq1
    public le0 k() {
        Insets systemGestureInsets;
        if (this.s == null) {
            systemGestureInsets = this.c.getSystemGestureInsets();
            this.s = le0.c(systemGestureInsets);
        }
        return this.s;
    }

    @Override // defpackage.eq1
    public le0 m() {
        Insets tappableElementInsets;
        if (this.u == null) {
            tappableElementInsets = this.c.getTappableElementInsets();
            this.u = le0.c(tappableElementInsets);
        }
        return this.u;
    }

    @Override // defpackage.wp1, defpackage.eq1
    public hq1 p(int i, int i2, int i3, int i4) {
        WindowInsets inset;
        inset = this.c.inset(i, i2, i3, i4);
        return hq1.g(null, inset);
    }

    @Override // defpackage.xp1, defpackage.eq1
    public void v(le0 le0Var) {
    }
}
