package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import com.owner.tapee.Onboarding.BeforeAfterView;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class yb extends AnimatorListenerAdapter {
    public boolean a;
    public final /* synthetic */ float b;
    public final /* synthetic */ float c;
    public final /* synthetic */ BeforeAfterView d;

    public yb(BeforeAfterView beforeAfterView, float f, float f2) {
        this.d = beforeAfterView;
        this.b = f;
        this.c = f2;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.a) {
            return;
        }
        BeforeAfterView beforeAfterView = this.d;
        if (beforeAfterView.F) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b, this.c);
            ofFloat.setDuration(2600L);
            ofFloat.setInterpolator(new AccelerateDecelerateInterpolator());
            ofFloat.setRepeatMode(2);
            ofFloat.setRepeatCount(-1);
            ofFloat.addUpdateListener(new wb(this, 1));
            beforeAfterView.E = ofFloat;
            ofFloat.start();
        }
    }
}
