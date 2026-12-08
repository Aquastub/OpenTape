package defpackage;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class yb1 extends mp0 implements SubMenu {
    public final sp0 A;
    public final mp0 z;

    public yb1(Context context, mp0 mp0Var, sp0 sp0Var) {
        super(context);
        this.z = mp0Var;
        this.A = sp0Var;
    }

    @Override // defpackage.mp0
    public final boolean d(sp0 sp0Var) {
        return this.z.d(sp0Var);
    }

    @Override // defpackage.mp0
    public final boolean e(mp0 mp0Var, MenuItem menuItem) {
        return super.e(mp0Var, menuItem) || this.z.e(mp0Var, menuItem);
    }

    @Override // defpackage.mp0
    public final boolean f(sp0 sp0Var) {
        return this.z.f(sp0Var);
    }

    @Override // android.view.SubMenu
    public final MenuItem getItem() {
        return this.A;
    }

    @Override // defpackage.mp0
    public final String j() {
        sp0 sp0Var = this.A;
        int i = sp0Var != null ? sp0Var.a : 0;
        if (i == 0) {
            return null;
        }
        return ev.m(i, "android:menu:actionviewstates:");
    }

    @Override // defpackage.mp0
    public final mp0 k() {
        return this.z.k();
    }

    @Override // defpackage.mp0
    public final boolean m() {
        return this.z.m();
    }

    @Override // defpackage.mp0
    public final boolean n() {
        return this.z.n();
    }

    @Override // defpackage.mp0
    public final boolean o() {
        return this.z.o();
    }

    @Override // defpackage.mp0, android.view.Menu
    public final void setGroupDividerEnabled(boolean z) {
        this.z.setGroupDividerEnabled(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(Drawable drawable) {
        u(0, null, 0, drawable, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(CharSequence charSequence) {
        u(0, charSequence, 0, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderView(View view) {
        u(0, null, 0, null, view);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(Drawable drawable) {
        this.A.setIcon(drawable);
        return this;
    }

    @Override // defpackage.mp0, android.view.Menu
    public final void setQwertyMode(boolean z) {
        this.z.setQwertyMode(z);
    }

    @Override // android.view.SubMenu
    public final SubMenu setIcon(int i) {
        this.A.setIcon(i);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderIcon(int i) {
        u(0, null, i, null, null);
        return this;
    }

    @Override // android.view.SubMenu
    public final SubMenu setHeaderTitle(int i) {
        u(i, null, 0, null, null);
        return this;
    }
}
