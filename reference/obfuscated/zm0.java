package defpackage;

import android.view.View;
import com.owner.tapee.MainActivity;
import com.owner.tapee.Onboarding.OnboardingActivity;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class zm0 implements a3, o5, n5, bu0 {
    public final /* synthetic */ MainActivity p;

    public /* synthetic */ zm0(MainActivity mainActivity) {
        this.p = mainActivity;
    }

    public void a(int i) {
        MainActivity mainActivity = this.p;
        if (mainActivity.I0 && !mainActivity.J0) {
            if (mainActivity.k1 != 0) {
                mainActivity.k1 = 0;
                mainActivity.k();
                mainActivity.p.c();
                return;
            }
            return;
        }
        if (i == mainActivity.k1) {
            return;
        }
        mainActivity.k1 = i;
        if (j20.b(mainActivity.V0)) {
            if (mainActivity.b1 == null && mainActivity.c1 == null) {
                return;
            }
            mainActivity.k();
            mainActivity.b0();
        }
    }

    public void b(float f, float f2) {
        MainActivity mainActivity = this.p;
        if (mainActivity.b1 == null) {
            return;
        }
        int x = (((mainActivity.x() + (mainActivity.z1 ? 270 : 0)) % 360) + 360) % 360;
        if (x != 90) {
            if (x == 180) {
                f = -f;
                f2 = -f2;
            } else if (x == 270) {
                f = -f;
            }
            c30 c30Var = mainActivity.b1;
            j20.l(c30Var, "fisheyeMoveX", f * 1.0f);
            j20.l(c30Var, "fisheyeMoveY", f2 * 1.0f);
            mainActivity.b0();
        }
        f2 = -f2;
        float f3 = f2;
        f2 = f;
        f = f3;
        c30 c30Var2 = mainActivity.b1;
        j20.l(c30Var2, "fisheyeMoveX", f * 1.0f);
        j20.l(c30Var2, "fisheyeMoveY", f2 * 1.0f);
        mainActivity.b0();
    }

    @Override // defpackage.a3
    public void onActivityResult(Object obj) {
        byte[] bArr = MainActivity.U1;
        MainActivity mainActivity = this.p;
        if (!OnboardingActivity.l(mainActivity)) {
            mainActivity.n0(true);
            return;
        }
        mainActivity.D();
        if (mainActivity.I0) {
            return;
        }
        mainActivity.W();
    }

    @Override // defpackage.bu0
    public hq1 q(View view, hq1 hq1Var) {
        byte[] bArr = MainActivity.U1;
        eq1 eq1Var = hq1Var.a;
        int max = this.p.z1 ? 0 : Math.max(0, eq1Var.h(8).d - eq1Var.h(192).d);
        if (view.getPaddingBottom() != max) {
            view.setPadding(0, 0, 0, max);
        }
        return hq1Var;
    }
}
