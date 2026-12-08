package defpackage;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.Window;
import androidx.appcompat.widget.ActionMenuView;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class mg1 extends w1 {
    public final pg1 a;
    public final Window.Callback b;
    public final lg1 c;
    public boolean d;
    public boolean e;
    public boolean f;
    public final ArrayList g = new ArrayList();
    public final ab h = new ab(this, 15);

    public mg1(Toolbar toolbar, CharSequence charSequence, t7 t7Var) {
        lg1 lg1Var = new lg1(this);
        pg1 pg1Var = new pg1(toolbar, false);
        this.a = pg1Var;
        t7Var.getClass();
        this.b = t7Var;
        pg1Var.k = t7Var;
        toolbar.setOnMenuItemClickListener(lg1Var);
        if (!pg1Var.g) {
            pg1Var.h = charSequence;
            if ((pg1Var.b & 8) != 0) {
                toolbar.setTitle(charSequence);
                if (pg1Var.g) {
                    pm1.n(toolbar.getRootView(), charSequence);
                }
            }
        }
        this.c = new lg1(this);
    }

    @Override // defpackage.w1
    public final boolean a() {
        m2 m2Var;
        ActionMenuView actionMenuView = this.a.a.p;
        return (actionMenuView == null || (m2Var = actionMenuView.I) == null || !m2Var.j()) ? false : true;
    }

    @Override // defpackage.w1
    public final boolean b() {
        sp0 sp0Var;
        hg1 hg1Var = this.a.a.e0;
        if (hg1Var == null || (sp0Var = hg1Var.q) == null) {
            return false;
        }
        if (hg1Var == null) {
            sp0Var = null;
        }
        if (sp0Var == null) {
            return true;
        }
        sp0Var.collapseActionView();
        return true;
    }

    @Override // defpackage.w1
    public final void c(boolean z) {
        if (z == this.f) {
            return;
        }
        this.f = z;
        ArrayList arrayList = this.g;
        if (arrayList.size() <= 0) {
            return;
        }
        arrayList.get(0).getClass();
        te0.y();
    }

    @Override // defpackage.w1
    public final int d() {
        return this.a.b;
    }

    @Override // defpackage.w1
    public final Context e() {
        return this.a.a.getContext();
    }

    @Override // defpackage.w1
    public final void f() {
        this.a.a.setVisibility(8);
    }

    @Override // defpackage.w1
    public final boolean g() {
        pg1 pg1Var = this.a;
        Toolbar toolbar = pg1Var.a;
        ab abVar = this.h;
        toolbar.removeCallbacks(abVar);
        Toolbar toolbar2 = pg1Var.a;
        WeakHashMap weakHashMap = pm1.a;
        toolbar2.postOnAnimation(abVar);
        return true;
    }

    @Override // defpackage.w1
    public final void i() {
        this.a.a.removeCallbacks(this.h);
    }

    @Override // defpackage.w1
    public final boolean j(int i, KeyEvent keyEvent) {
        Menu s = s();
        if (s == null) {
            return false;
        }
        s.setQwertyMode(KeyCharacterMap.load(keyEvent.getDeviceId()).getKeyboardType() != 1);
        return s.performShortcut(i, keyEvent, 0);
    }

    @Override // defpackage.w1
    public final boolean k(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 1) {
            l();
        }
        return true;
    }

    @Override // defpackage.w1
    public final boolean l() {
        return this.a.a.v();
    }

    @Override // defpackage.w1
    public final void m(ColorDrawable colorDrawable) {
        this.a.a.setBackground(colorDrawable);
    }

    @Override // defpackage.w1
    public final void p(String str) {
        pg1 pg1Var = this.a;
        pg1Var.g = true;
        Toolbar toolbar = pg1Var.a;
        pg1Var.h = str;
        if ((pg1Var.b & 8) != 0) {
            toolbar.setTitle(str);
            if (pg1Var.g) {
                pm1.n(toolbar.getRootView(), str);
            }
        }
    }

    @Override // defpackage.w1
    public final void q(CharSequence charSequence) {
        pg1 pg1Var = this.a;
        if (pg1Var.g) {
            return;
        }
        Toolbar toolbar = pg1Var.a;
        pg1Var.h = charSequence;
        if ((pg1Var.b & 8) != 0) {
            toolbar.setTitle(charSequence);
            if (pg1Var.g) {
                pm1.n(toolbar.getRootView(), charSequence);
            }
        }
    }

    public final Menu s() {
        boolean z = this.e;
        pg1 pg1Var = this.a;
        if (!z) {
            uk ukVar = new uk(this);
            lg1 lg1Var = new lg1(this);
            Toolbar toolbar = pg1Var.a;
            toolbar.f0 = ukVar;
            toolbar.g0 = lg1Var;
            ActionMenuView actionMenuView = toolbar.p;
            if (actionMenuView != null) {
                actionMenuView.J = ukVar;
                actionMenuView.K = lg1Var;
            }
            this.e = true;
        }
        return pg1Var.a.getMenu();
    }

    @Override // defpackage.w1
    public final void h() {
    }

    @Override // defpackage.w1
    public final void n(boolean z) {
    }

    @Override // defpackage.w1
    public final void o(boolean z) {
    }
}
