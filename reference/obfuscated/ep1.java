package defpackage;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ep1 extends r2 implements kp0 {
    public final Context r;
    public final mp0 s;
    public n8 t;
    public WeakReference u;
    public final /* synthetic */ fp1 v;

    public ep1(fp1 fp1Var, Context context, n8 n8Var) {
        this.v = fp1Var;
        this.r = context;
        this.t = n8Var;
        mp0 mp0Var = new mp0(context);
        mp0Var.l = 1;
        this.s = mp0Var;
        mp0Var.e = this;
    }

    @Override // defpackage.r2
    public final void a() {
        fp1 fp1Var = this.v;
        if (fp1Var.i != this) {
            return;
        }
        boolean z = fp1Var.p;
        boolean z2 = fp1Var.q;
        if (z || z2) {
            fp1Var.j = this;
            fp1Var.k = this.t;
        } else {
            this.t.b(this);
        }
        this.t = null;
        fp1Var.s(false);
        ActionBarContextView actionBarContextView = fp1Var.f;
        if (actionBarContextView.z == null) {
            actionBarContextView.e();
        }
        fp1Var.c.setHideOnContentScrollEnabled(fp1Var.v);
        fp1Var.i = null;
    }

    @Override // defpackage.r2
    public final View b() {
        WeakReference weakReference = this.u;
        if (weakReference != null) {
            return (View) weakReference.get();
        }
        return null;
    }

    @Override // defpackage.r2
    public final mp0 c() {
        return this.s;
    }

    @Override // defpackage.r2
    public final MenuInflater d() {
        return new sc1(this.r);
    }

    @Override // defpackage.r2
    public final CharSequence e() {
        return this.v.f.getSubtitle();
    }

    @Override // defpackage.r2
    public final CharSequence f() {
        return this.v.f.getTitle();
    }

    @Override // defpackage.r2
    public final void g() {
        if (this.v.i != this) {
            return;
        }
        mp0 mp0Var = this.s;
        mp0Var.w();
        try {
            this.t.e(this, mp0Var);
        } finally {
            mp0Var.v();
        }
    }

    @Override // defpackage.r2
    public final boolean h() {
        return this.v.f.H;
    }

    @Override // defpackage.kp0
    public final void i(mp0 mp0Var) {
        if (this.t == null) {
            return;
        }
        g();
        m2 m2Var = this.v.f.s;
        if (m2Var != null) {
            m2Var.l();
        }
    }

    @Override // defpackage.r2
    public final void j(View view) {
        this.v.f.setCustomView(view);
        this.u = new WeakReference(view);
    }

    @Override // defpackage.r2
    public final void k(int i) {
        l(this.v.a.getResources().getString(i));
    }

    @Override // defpackage.r2
    public final void l(CharSequence charSequence) {
        this.v.f.setSubtitle(charSequence);
    }

    @Override // defpackage.kp0
    public final boolean m(mp0 mp0Var, MenuItem menuItem) {
        n8 n8Var = this.t;
        if (n8Var != null) {
            return ((q2) n8Var.q).a(this, menuItem);
        }
        return false;
    }

    @Override // defpackage.r2
    public final void n(int i) {
        o(this.v.a.getResources().getString(i));
    }

    @Override // defpackage.r2
    public final void o(CharSequence charSequence) {
        this.v.f.setTitle(charSequence);
    }

    @Override // defpackage.r2
    public final void p(boolean z) {
        this.q = z;
        this.v.f.setTitleOptional(z);
    }
}
