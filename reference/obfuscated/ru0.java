package defpackage;

import android.view.View;
import com.owner.tapee.Onboarding.OnboardingActivity;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ru0 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ View q;
    public final /* synthetic */ float r;

    public /* synthetic */ ru0(View view, float f, int i) {
        this.p = i;
        this.q = view;
        this.r = f;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        int i2 = 1;
        float f = this.r;
        View view = this.q;
        switch (i) {
            case 0:
                int i3 = OnboardingActivity.L;
                view.animate().translationX(f).setDuration(70L).withEndAction(new ru0(view, f, i2)).start();
                break;
            default:
                int i4 = OnboardingActivity.L;
                view.animate().translationX((-f) * 0.5f).setDuration(60L).withEndAction(new ur(view, 1)).start();
                break;
        }
    }
}
