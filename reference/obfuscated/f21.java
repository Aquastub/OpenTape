package defpackage;

import android.os.SystemClock;
import android.view.OrientationEventListener;
import com.owner.tapee.MainActivity;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class f21 extends OrientationEventListener {
    public final /* synthetic */ g21 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f21(g21 g21Var, MainActivity mainActivity) {
        super(mainActivity, 2);
        this.a = g21Var;
    }

    @Override // android.view.OrientationEventListener
    public final void onOrientationChanged(int i) {
        int i2;
        int i3;
        if (i == -1) {
            return;
        }
        g21 g21Var = this.a;
        if (((zm0) g21Var.c).p.I()) {
            g21Var.a = -1L;
            return;
        }
        MainActivity mainActivity = ((zm0) g21Var.f).p;
        byte[] bArr = MainActivity.U1;
        int x = mainActivity.N() ? -1 : mainActivity.x();
        boolean z = g21Var.b;
        if (x < 0) {
            if (z) {
                g21Var.a(false);
                return;
            }
            return;
        }
        int i4 = (i + x) % 360;
        if (!z ? !(((((i4 - 90) % 360) + 540) % 360) - 180 < -3 || i2 > 45) : !((((i4 % 360) + 540) % 360) - 180 > 3 || i3 < -45)) {
            g21Var.a = -1L;
            return;
        }
        long uptimeMillis = SystemClock.uptimeMillis();
        long j = g21Var.a;
        if (j < 0) {
            g21Var.a = uptimeMillis;
        } else if (uptimeMillis - j >= 150) {
            g21Var.a(!g21Var.b);
        }
    }
}
