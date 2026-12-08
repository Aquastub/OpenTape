package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class fb1 implements Runnable {
    public final my0 p;
    public final xa1 q;
    public final boolean r;
    public final int s;

    public fb1(my0 my0Var, xa1 xa1Var, boolean z, int i) {
        my0Var.getClass();
        xa1Var.getClass();
        this.p = my0Var;
        this.q = xa1Var;
        this.r = z;
        this.s = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean d;
        es1 b;
        boolean z = this.r;
        my0 my0Var = this.p;
        xa1 xa1Var = this.q;
        if (z) {
            int i = this.s;
            my0Var.getClass();
            String str = xa1Var.a.a;
            synchronized (my0Var.k) {
                b = my0Var.b(str);
            }
            d = my0.d(str, b, i);
        } else {
            int i2 = this.s;
            my0Var.getClass();
            String str2 = xa1Var.a.a;
            synchronized (my0Var.k) {
                try {
                    if (my0Var.f.get(str2) != null) {
                        cm0.e().a(my0.l, "Ignored stopWork. WorkerWrapper " + str2 + " is in foreground");
                    } else {
                        Set set = (Set) my0Var.h.get(str2);
                        if (set != null && set.contains(xa1Var)) {
                            d = my0.d(str2, my0Var.b(str2), i2);
                        }
                    }
                    d = false;
                } finally {
                }
            }
        }
        cm0.e().a(cm0.i("StopWorkRunnable"), "StopWorkRunnable for " + this.q.a.a + "; Processor.stopWork = " + d);
    }
}
