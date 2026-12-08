package defpackage;

import android.util.Log;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class lc1 {
    public final String a;
    public final Runnable b;
    public final Runnable c;
    public final Runnable d;
    public final Runnable e;
    public final ic1 f = new ic1(this, 1);
    public boolean g;
    public boolean h;
    public boolean i;

    public lc1(String str, Runnable runnable, Runnable runnable2, Runnable runnable3, Runnable runnable4) {
        this.a = str;
        this.b = runnable;
        this.c = runnable2;
        this.d = runnable3;
        this.e = runnable4;
    }

    public final void a(String str) {
        if (this.i) {
            return;
        }
        this.i = true;
        mc1.b.removeCallbacks(this.f);
        mc1.c = false;
        Log.d("SuperwallManager", "Paywall " + this.a + " → " + str);
        Runnable runnable = this.e;
        if (runnable != null) {
            runnable.run();
        }
    }
}
