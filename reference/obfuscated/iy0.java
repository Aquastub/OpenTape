package defpackage;

import android.os.Handler;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class iy0 implements uj0 {
    public static final iy0 x = new iy0();
    public int p;
    public int q;
    public Handler t;
    public boolean r = true;
    public boolean s = true;
    public final xj0 u = new xj0(this);
    public final o4 v = new o4(this, 26);
    public final u70 w = new u70(this, 9);

    public final void a() {
        int i = this.q + 1;
        this.q = i;
        if (i == 1) {
            if (this.r) {
                this.u.e(lj0.ON_RESUME);
                this.r = false;
            } else {
                Handler handler = this.t;
                handler.getClass();
                handler.removeCallbacks(this.v);
            }
        }
    }

    @Override // defpackage.uj0
    public final nj0 getLifecycle() {
        return this.u;
    }
}
