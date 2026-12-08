package defpackage;

import com.owner.tapee.Onboarding.OnboardingActivity;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qu0 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ OnboardingActivity q;

    public /* synthetic */ qu0(OnboardingActivity onboardingActivity, int i) {
        this.p = i;
        this.q = onboardingActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        vu0 vu0Var = vu0.PERMISSIONS;
        OnboardingActivity onboardingActivity = this.q;
        switch (i) {
            case 0:
                onboardingActivity.v.setVisibility(8);
                break;
            case 1:
                onboardingActivity.C.setVisibility(4);
                break;
            case 2:
                int i2 = OnboardingActivity.L;
                onboardingActivity.i();
                break;
            case 3:
                onboardingActivity.J = false;
                if (!onboardingActivity.isFinishing() && !onboardingActivity.isDestroyed() && !onboardingActivity.r && onboardingActivity.h() == vu0Var && OnboardingActivity.l(onboardingActivity)) {
                    onboardingActivity.o();
                    break;
                }
                break;
            case 4:
                onboardingActivity.j(onboardingActivity.s, vu0.WELCOME);
                break;
            case 5:
                onboardingActivity.j(onboardingActivity.t, vu0.IMPORT);
                break;
            default:
                onboardingActivity.j(onboardingActivity.u, vu0Var);
                break;
        }
    }
}
