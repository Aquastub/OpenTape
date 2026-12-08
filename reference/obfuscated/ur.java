package defpackage;

import android.view.View;
import android.view.animation.OvershootInterpolator;
import android.view.inputmethod.InputMethodManager;
import com.owner.tapee.Onboarding.OnboardingActivity;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ur implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ View q;

    public /* synthetic */ ur(View view, int i) {
        this.p = i;
        this.q = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        View view = this.q;
        switch (i) {
            case 0:
                view.requestFocus();
                view.post(new ur(view, 4));
                break;
            case 1:
                int i2 = OnboardingActivity.L;
                view.animate().translationX(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT).setDuration(50L).start();
                break;
            case 2:
                int i3 = OnboardingActivity.L;
                view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(260L).setInterpolator(new OvershootInterpolator(2.5f)).start();
                break;
            case 3:
                kr1.b(view);
                break;
            default:
                ((InputMethodManager) view.getContext().getSystemService(InputMethodManager.class)).showSoftInput(view, 1);
                break;
        }
    }
}
