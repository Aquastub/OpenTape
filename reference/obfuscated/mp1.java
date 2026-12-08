package defpackage;

import android.os.Build;
import android.view.animation.Interpolator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class mp1 {
    public lp1 a;

    public mp1(int i, Interpolator interpolator, long j) {
        if (Build.VERSION.SDK_INT >= 30) {
            this.a = new kp1(y91.i(i, interpolator, j));
        } else {
            this.a = new ip1(i, interpolator, j);
        }
    }
}
