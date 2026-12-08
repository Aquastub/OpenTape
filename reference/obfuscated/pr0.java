package defpackage;

import android.os.Looper;
import android.util.Log;
import android.view.View;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class pr0 {
    public static final Object k = new Object();
    public final Object a = new Object();
    public final x41 b = new x41();
    public int c = 0;
    public boolean d;
    public volatile Object e;
    public volatile Object f;
    public int g;
    public boolean h;
    public boolean i;
    public final ab j;

    public pr0() {
        Object obj = k;
        this.f = obj;
        this.j = new ab(this, 8);
        this.e = obj;
        this.g = -1;
    }

    public static void a(String str) {
        y9.M().g.getClass();
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            return;
        }
        t0.o(ev.p("Cannot invoke ", str, " on a background thread"));
    }

    public final void b(ml0 ml0Var) {
        if (ml0Var.b) {
            int i = ml0Var.c;
            int i2 = this.g;
            if (i >= i2) {
                return;
            }
            ml0Var.c = i2;
            io1 io1Var = ml0Var.a;
            Object obj = this.e;
            io1Var.getClass();
            uj0 uj0Var = (uj0) obj;
            ov ovVar = (ov) io1Var.q;
            if (uj0Var == null || !ovVar.s0) {
                return;
            }
            View H = ovVar.H();
            if (H.getParent() != null) {
                t0.o("DialogFragment can not be attached to a container view");
                return;
            }
            if (ovVar.w0 != null) {
                if (c70.G(3)) {
                    Log.d("FragmentManager", "DialogFragment " + io1Var + " setting the content view on " + ovVar.w0);
                }
                ovVar.w0.setContentView(H);
            }
        }
    }

    public final void c(ml0 ml0Var) {
        if (this.h) {
            this.i = true;
            return;
        }
        this.h = true;
        do {
            this.i = false;
            if (ml0Var != null) {
                b(ml0Var);
                ml0Var = null;
            } else {
                x41 x41Var = this.b;
                x41Var.getClass();
                v41 v41Var = new v41(x41Var);
                x41Var.r.put(v41Var, Boolean.FALSE);
                while (v41Var.hasNext()) {
                    b((ml0) ((Map.Entry) v41Var.next()).getValue());
                    if (this.i) {
                        break;
                    }
                }
            }
        } while (this.i);
        this.h = false;
    }

    public final void d(Object obj) {
        a("setValue");
        this.g++;
        this.e = obj;
        c(null);
    }
}
