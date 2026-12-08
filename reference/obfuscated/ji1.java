package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.owner.tapee.Utils.TweakSlider;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ji1 extends AnimatorListenerAdapter {
    public final /* synthetic */ float a;
    public final /* synthetic */ TweakSlider b;

    public ji1(TweakSlider tweakSlider, float f) {
        this.b = tweakSlider;
        this.a = f;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        float f = this.a;
        TweakSlider tweakSlider = this.b;
        tweakSlider.C = f;
        tweakSlider.invalidate();
        ki1 ki1Var = tweakSlider.M;
        if (ki1Var != null) {
            ((x20) ki1Var).a(tweakSlider.C);
            ((x20) tweakSlider.M).p(tweakSlider.C);
        }
    }
}
