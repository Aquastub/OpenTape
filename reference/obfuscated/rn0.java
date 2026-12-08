package defpackage;

import android.os.Build;
import android.view.View;
import java.nio.ByteBuffer;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class rn0 {
    public int p;
    public int q;
    public int r;
    public Object s;

    public rn0() {
        if (hz0.q == null) {
            hz0.q = new hz0(20);
        }
    }

    public int a(int i) {
        if (i < this.r) {
            return ((ByteBuffer) this.s).getShort(this.q + i);
        }
        return 0;
    }

    public void b() {
        if (((sn0) this.s).w == this.r) {
            return;
        }
        t0.f();
    }

    public abstract Object c(View view);

    public abstract void d(View view, Object obj);

    public void e() {
        while (true) {
            int i = this.p;
            sn0 sn0Var = (sn0) this.s;
            if (i >= sn0Var.u || sn0Var.r[i] >= 0) {
                return;
            } else {
                this.p = i + 1;
            }
        }
    }

    public void f(View view, Object obj) {
        Object tag;
        if (Build.VERSION.SDK_INT >= this.q) {
            d(view, obj);
            return;
        }
        if (Build.VERSION.SDK_INT >= this.q) {
            tag = c(view);
        } else {
            tag = view.getTag(this.p);
            if (!((Class) this.s).isInstance(tag)) {
                tag = null;
            }
        }
        if (g(tag, obj)) {
            View.AccessibilityDelegate d = pm1.d(view);
            x0 x0Var = d != null ? d instanceof w0 ? ((w0) d).a : new x0(d) : null;
            if (x0Var == null) {
                x0Var = new x0();
            }
            pm1.m(view, x0Var);
            view.setTag(this.p, obj);
            pm1.h(view, this.r);
        }
    }

    public abstract boolean g(Object obj, Object obj2);

    public boolean hasNext() {
        return this.p < ((sn0) this.s).u;
    }

    public void remove() {
        sn0 sn0Var = (sn0) this.s;
        b();
        if (this.q == -1) {
            t0.o("Call next() before removing element from the iterator.");
            return;
        }
        sn0Var.c();
        sn0Var.k(this.q);
        this.q = -1;
        this.r = sn0Var.w;
    }
}
