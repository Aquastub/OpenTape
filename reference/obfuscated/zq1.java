package defpackage;

import android.content.Context;
import android.os.Build;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class zq1 implements Runnable {
    public static final String v = cm0.i("WorkForegroundRunnable");
    public final f81 p = new f81();
    public final Context q;
    public final ur1 r;
    public final ll0 s;
    public final br1 t;
    public final he1 u;

    public zq1(Context context, ur1 ur1Var, ll0 ll0Var, br1 br1Var, lr1 lr1Var) {
        this.q = context;
        this.r = ur1Var;
        this.s = ll0Var;
        this.t = br1Var;
        this.u = lr1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (!this.r.q || Build.VERSION.SDK_INT >= 31) {
            this.p.h(null);
            return;
        }
        f81 f81Var = new f81();
        lr1 lr1Var = (lr1) this.u;
        lr1Var.d.execute(new di1(2, this, f81Var));
        f81Var.c0(new k2(14, this, f81Var), lr1Var.d);
    }
}
