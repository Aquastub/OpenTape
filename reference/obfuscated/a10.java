package defpackage;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class a10 extends AnimatorListenerAdapter {
    public boolean a = false;
    public final /* synthetic */ c10 b;

    public a10(c10 c10Var) {
        this.b = c10Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationCancel(Animator animator) {
        this.a = true;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public final void onAnimationEnd(Animator animator) {
        if (this.a) {
            this.a = false;
            return;
        }
        c10 c10Var = this.b;
        if (((Float) c10Var.z.getAnimatedValue()).floatValue() == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            c10Var.A = 0;
            c10Var.g(0);
        } else {
            c10Var.A = 2;
            c10Var.s.invalidate();
        }
    }
}
