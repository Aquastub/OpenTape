package defpackage;

import com.owner.tapee.MainActivity;
import com.owner.tapee.Onboarding.OnboardingActivity;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class u60 extends cu0 {
    public final /* synthetic */ int a;
    public final /* synthetic */ Object b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u60(g7 g7Var, int i) {
        super(true);
        this.a = i;
        this.b = g7Var;
    }

    @Override // defpackage.cu0
    public final void handleOnBackPressed() {
        o01 o01Var;
        int i = this.a;
        Object obj = this.b;
        switch (i) {
            case 0:
                c70 c70Var = (c70) obj;
                c70Var.y(true);
                if (!c70Var.h.isEnabled()) {
                    c70Var.g.c();
                    break;
                } else {
                    c70Var.N();
                    break;
                }
            case 1:
                MainActivity mainActivity = (MainActivity) obj;
                byte[] bArr = MainActivity.U1;
                nv0 g = nv0.g(mainActivity);
                if (g != null) {
                    g.a();
                    break;
                } else {
                    bi1 bi1Var = mainActivity.G0;
                    if (bi1Var != null && bi1Var.c) {
                        bi1Var.f();
                        break;
                    } else if (!mainActivity.D0.c()) {
                        if (!mainActivity.H0 || (o01Var = mainActivity.q1) == null || !o01Var.D()) {
                            o00 o00Var = mainActivity.C0;
                            if (!o00Var.D) {
                                if (mainActivity.w0.c.getVisibility() != 0) {
                                    if (!mainActivity.s0) {
                                        setEnabled(false);
                                        mainActivity.getOnBackPressedDispatcher().c();
                                        setEnabled(true);
                                        break;
                                    } else {
                                        mainActivity.F();
                                        break;
                                    }
                                } else {
                                    mainActivity.w0.m();
                                    break;
                                }
                            } else {
                                o00Var.a(true);
                                break;
                            }
                        } else {
                            mainActivity.t0();
                            break;
                        }
                    } else {
                        mainActivity.D0.a();
                        break;
                    }
                }
                break;
            default:
                OnboardingActivity onboardingActivity = (OnboardingActivity) obj;
                int i2 = onboardingActivity.q;
                int i3 = i2 - 1;
                if (i3 >= 0 && onboardingActivity.p.get(i3) == vu0.PERMISSIONS && OnboardingActivity.l(onboardingActivity)) {
                    i3 = i2 - 2;
                }
                if (i3 < 0) {
                    onboardingActivity.finish();
                    break;
                } else {
                    onboardingActivity.u(i3, true);
                    break;
                }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u60(c70 c70Var) {
        super(false);
        this.a = 0;
        this.b = c70Var;
    }
}
