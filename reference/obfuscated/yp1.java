package defpackage;

import android.view.DisplayCutout;
import android.view.WindowInsets;
import java.util.Objects;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class yp1 extends xp1 {
    public yp1(hq1 hq1Var, WindowInsets windowInsets) {
        super(hq1Var, windowInsets);
    }

    @Override // defpackage.eq1
    public hq1 a() {
        WindowInsets consumeDisplayCutout;
        consumeDisplayCutout = this.c.consumeDisplayCutout();
        return hq1.g(null, consumeDisplayCutout);
    }

    @Override // defpackage.wp1, defpackage.eq1
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yp1)) {
            return false;
        }
        yp1 yp1Var = (yp1) obj;
        return Objects.equals(this.c, yp1Var.c) && Objects.equals(this.g, yp1Var.g) && wp1.J(this.h, yp1Var.h);
    }

    @Override // defpackage.eq1
    public bw g() {
        DisplayCutout displayCutout;
        displayCutout = this.c.getDisplayCutout();
        if (displayCutout == null) {
            return null;
        }
        return new bw(displayCutout);
    }

    @Override // defpackage.eq1
    public int hashCode() {
        return this.c.hashCode();
    }
}
