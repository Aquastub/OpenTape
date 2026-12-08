package defpackage;

import android.animation.Animator;
import android.animation.ObjectAnimator;
import android.view.View;
import android.view.ViewGroup;
import com.owner.tapee.R;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class v00 extends co1 {
    public v00(int i) {
        this.P = i;
    }

    public static float P(uh1 uh1Var, float f) {
        Float f2;
        return (uh1Var == null || (f2 = (Float) uh1Var.a.get("android:fade:transitionAlpha")) == null) ? f : f2.floatValue();
    }

    @Override // defpackage.co1
    public final Animator M(ViewGroup viewGroup, View view, uh1 uh1Var) {
        jn1.a.getClass();
        return O(view, P(uh1Var, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT), 1.0f);
    }

    @Override // defpackage.co1
    public final Animator N(ViewGroup viewGroup, View view, uh1 uh1Var, uh1 uh1Var2) {
        pn1 pn1Var = jn1.a;
        pn1Var.getClass();
        ObjectAnimator O = O(view, P(uh1Var, 1.0f), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        if (O == null) {
            pn1Var.D0(view, P(uh1Var2, 1.0f));
        }
        return O;
    }

    public final ObjectAnimator O(View view, float f, float f2) {
        if (f == f2) {
            return null;
        }
        jn1.a.D0(view, f);
        ObjectAnimator ofFloat = ObjectAnimator.ofFloat(view, jn1.b, f2);
        u00 u00Var = new u00(view);
        ofFloat.addListener(u00Var);
        p().a(u00Var);
        return ofFloat;
    }

    @Override // defpackage.co1, defpackage.mh1
    public final void h(uh1 uh1Var) {
        co1.K(uh1Var);
        Float f = (Float) uh1Var.b.getTag(R.id.transition_pause_alpha);
        if (f == null) {
            if (uh1Var.b.getVisibility() == 0) {
                f = Float.valueOf(jn1.a.m0(uh1Var.b));
            } else {
                f = Float.valueOf(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            }
        }
        uh1Var.a.put("android:fade:transitionAlpha", f);
    }
}
