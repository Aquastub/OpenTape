package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.WindowManager;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class xk0 implements dq0, AdapterView.OnItemClickListener {
    public Context p;
    public LayoutInflater q;
    public mp0 r;
    public ExpandedMenuView s;
    public cq0 t;
    public wk0 u;

    public xk0(ContextWrapper contextWrapper) {
        this.p = contextWrapper;
        this.q = LayoutInflater.from(contextWrapper);
    }

    @Override // defpackage.dq0
    public final void b(mp0 mp0Var, boolean z) {
        cq0 cq0Var = this.t;
        if (cq0Var != null) {
            cq0Var.b(mp0Var, z);
        }
    }

    @Override // defpackage.dq0
    public final boolean c(yb1 yb1Var) {
        boolean hasVisibleItems = yb1Var.hasVisibleItems();
        Context context = yb1Var.a;
        if (!hasVisibleItems) {
            return false;
        }
        np0 np0Var = new np0();
        np0Var.p = yb1Var;
        lw0 lw0Var = new lw0(context);
        e5 e5Var = (e5) lw0Var.c;
        xk0 xk0Var = new xk0(e5Var.a);
        np0Var.r = xk0Var;
        xk0Var.t = np0Var;
        yb1Var.b(xk0Var, context);
        xk0 xk0Var2 = np0Var.r;
        if (xk0Var2.u == null) {
            xk0Var2.u = new wk0(xk0Var2);
        }
        e5Var.p = xk0Var2.u;
        e5Var.q = np0Var;
        View view = yb1Var.o;
        if (view != null) {
            e5Var.e = view;
        } else {
            e5Var.c = yb1Var.n;
            e5Var.d = yb1Var.m;
        }
        e5Var.n = np0Var;
        j5 c = lw0Var.c();
        np0Var.q = c;
        c.setOnDismissListener(np0Var);
        WindowManager.LayoutParams attributes = np0Var.q.getWindow().getAttributes();
        attributes.type = 1003;
        attributes.flags |= 131072;
        np0Var.q.show();
        cq0 cq0Var = this.t;
        if (cq0Var == null) {
            return true;
        }
        cq0Var.k(yb1Var);
        return true;
    }

    @Override // defpackage.dq0
    public final boolean d(sp0 sp0Var) {
        return false;
    }

    @Override // defpackage.dq0
    public final void e(cq0 cq0Var) {
        throw null;
    }

    @Override // defpackage.dq0
    public final void f(boolean z) {
        wk0 wk0Var = this.u;
        if (wk0Var != null) {
            wk0Var.notifyDataSetChanged();
        }
    }

    @Override // defpackage.dq0
    public final boolean g() {
        return false;
    }

    @Override // defpackage.dq0
    public final boolean h(sp0 sp0Var) {
        return false;
    }

    @Override // defpackage.dq0
    public final void i(Context context, mp0 mp0Var) {
        if (this.p != null) {
            this.p = context;
            if (this.q == null) {
                this.q = LayoutInflater.from(context);
            }
        }
        this.r = mp0Var;
        wk0 wk0Var = this.u;
        if (wk0Var != null) {
            wk0Var.notifyDataSetChanged();
        }
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.r.q(this.u.getItem(i), this, 0);
    }
}
