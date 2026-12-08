package defpackage;

import android.animation.ValueAnimator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class b10 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ c10 a;

    public b10(c10 c10Var) {
        this.a = c10Var;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int floatValue = (int) (((Float) valueAnimator.getAnimatedValue()).floatValue() * 255.0f);
        c10 c10Var = this.a;
        c10Var.c.setAlpha(floatValue);
        c10Var.d.setAlpha(floatValue);
        c10Var.s.invalidate();
    }
}
