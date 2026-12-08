package defpackage;

import android.content.Context;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.ActionBarContextView;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class sa1 extends r2 implements kp0 {
    public Context r;
    public ActionBarContextView s;
    public n8 t;
    public WeakReference u;
    public boolean v;
    public mp0 w;

    @Override // defpackage.r2
    public final void a() {
        if (this.v) {
            return;
        }
        this.v = true;
        this.t.b(this);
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
        return this.w;
    }

    @Override // defpackage.r2
    public final MenuInflater d() {
        return new sc1(this.s.getContext());
    }

    @Override // defpackage.r2
    public final CharSequence e() {
        return this.s.getSubtitle();
    }

    @Override // defpackage.r2
    public final CharSequence f() {
        return this.s.getTitle();
    }

    @Override // defpackage.r2
    public final void g() {
        this.t.e(this, this.w);
    }

    @Override // defpackage.r2
    public final boolean h() {
        return this.s.H;
    }

    @Override // defpackage.kp0
    public final void i(mp0 mp0Var) {
        g();
        m2 m2Var = this.s.s;
        if (m2Var != null) {
            m2Var.l();
        }
    }

    @Override // defpackage.r2
    public final void j(View view) {
        this.s.setCustomView(view);
        this.u = view != null ? new WeakReference(view) : null;
    }

    @Override // defpackage.r2
    public final void k(int i) {
        l(this.r.getString(i));
    }

    @Override // defpackage.r2
    public final void l(CharSequence charSequence) {
        this.s.setSubtitle(charSequence);
    }

    @Override // defpackage.kp0
    public final boolean m(mp0 mp0Var, MenuItem menuItem) {
        return ((q2) this.t.q).a(this, menuItem);
    }

    @Override // defpackage.r2
    public final void n(int i) {
        o(this.r.getString(i));
    }

    @Override // defpackage.r2
    public final void o(CharSequence charSequence) {
        this.s.setTitle(charSequence);
    }

    @Override // defpackage.r2
    public final void p(boolean z) {
        this.q = z;
        this.s.setTitleOptional(z);
    }
}
