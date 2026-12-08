package defpackage;

import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.animation.PathInterpolator;
import java.util.Collections;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class gp1 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ mp1 a;
    public final /* synthetic */ hq1 b;
    public final /* synthetic */ hq1 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ View e;

    public gp1(mp1 mp1Var, hq1 hq1Var, hq1 hq1Var2, int i, View view) {
        this.a = mp1Var;
        this.b = hq1Var;
        this.c = hq1Var2;
        this.d = i;
        this.e = view;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        float animatedFraction = valueAnimator.getAnimatedFraction();
        mp1 mp1Var = this.a;
        lp1 lp1Var = mp1Var.a;
        lp1Var.d(animatedFraction);
        float b = lp1Var.b();
        PathInterpolator pathInterpolator = ip1.e;
        int i = Build.VERSION.SDK_INT;
        hq1 hq1Var = this.b;
        vp1 up1Var = i >= 36 ? new up1(hq1Var) : i >= 35 ? new tp1(hq1Var) : i >= 34 ? new sp1(hq1Var) : i >= 31 ? new rp1(hq1Var) : i >= 30 ? new qp1(hq1Var) : i >= 29 ? new pp1(hq1Var) : new np1(hq1Var);
        for (int i2 = 1; i2 <= 512; i2 <<= 1) {
            int i3 = this.d & i2;
            eq1 eq1Var = hq1Var.a;
            if (i3 == 0) {
                up1Var.d(i2, eq1Var.h(i2));
            } else {
                le0 h = eq1Var.h(i2);
                le0 h2 = this.c.a.h(i2);
                float f = 1.0f - b;
                up1Var.d(i2, hq1.e(h, (int) (((h.a - h2.a) * f) + 0.5d), (int) (((h.b - h2.b) * f) + 0.5d), (int) (((h.c - h2.c) * f) + 0.5d), (int) (((h.d - h2.d) * f) + 0.5d)));
            }
        }
        ip1.g(this.e, up1Var.b(), Collections.singletonList(mp1Var));
    }
}
