package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.owner.tapee.R;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class va1 extends xp0 implements PopupWindow.OnDismissListener, View.OnKeyListener {
    public View A;
    public View B;
    public cq0 C;
    public ViewTreeObserver D;
    public boolean E;
    public boolean F;
    public int G;
    public int H = 0;
    public boolean I;
    public final Context q;
    public final mp0 r;
    public final jp0 s;
    public final boolean t;
    public final int u;
    public final int v;
    public final bq0 w;
    public final t8 x;
    public final zf y;
    public PopupWindow.OnDismissListener z;

    public va1(Context context, mp0 mp0Var, View view, int i, boolean z) {
        int i2 = 3;
        this.x = new t8(this, i2);
        this.y = new zf(this, i2);
        this.q = context;
        this.r = mp0Var;
        this.t = z;
        this.s = new jp0(mp0Var, LayoutInflater.from(context), z, R.layout.abc_popup_menu_item_layout);
        this.v = i;
        Resources resources = context.getResources();
        this.u = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.A = view;
        this.w = new bq0(context, null, i, 0);
        mp0Var.b(this, context);
    }

    @Override // defpackage.h91
    public final boolean a() {
        return !this.E && this.w.O.isShowing();
    }

    @Override // defpackage.dq0
    public final void b(mp0 mp0Var, boolean z) {
        if (mp0Var != this.r) {
            return;
        }
        dismiss();
        cq0 cq0Var = this.C;
        if (cq0Var != null) {
            cq0Var.b(mp0Var, z);
        }
    }

    @Override // defpackage.dq0
    public final boolean c(yb1 yb1Var) {
        boolean z;
        if (yb1Var.hasVisibleItems()) {
            zp0 zp0Var = new zp0(this.q, yb1Var, this.B, this.t, this.v, 0);
            cq0 cq0Var = this.C;
            zp0Var.h = cq0Var;
            xp0 xp0Var = zp0Var.i;
            if (xp0Var != null) {
                xp0Var.e(cq0Var);
            }
            int size = yb1Var.f.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    z = false;
                    break;
                }
                MenuItem item = yb1Var.getItem(i);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i++;
            }
            zp0Var.g = z;
            xp0 xp0Var2 = zp0Var.i;
            if (xp0Var2 != null) {
                xp0Var2.m(z);
            }
            zp0Var.j = this.z;
            this.z = null;
            this.r.c(false);
            bq0 bq0Var = this.w;
            int i2 = bq0Var.u;
            int l = bq0Var.l();
            if ((Gravity.getAbsoluteGravity(this.H, this.A.getLayoutDirection()) & 7) == 5) {
                i2 += this.A.getWidth();
            }
            if (!zp0Var.b()) {
                if (zp0Var.e != null) {
                    zp0Var.d(i2, l, true, true);
                }
            }
            cq0 cq0Var2 = this.C;
            if (cq0Var2 != null) {
                cq0Var2.k(yb1Var);
            }
            return true;
        }
        return false;
    }

    @Override // defpackage.h91
    public final void dismiss() {
        if (a()) {
            this.w.dismiss();
        }
    }

    @Override // defpackage.dq0
    public final void e(cq0 cq0Var) {
        this.C = cq0Var;
    }

    @Override // defpackage.dq0
    public final void f(boolean z) {
        this.F = false;
        jp0 jp0Var = this.s;
        if (jp0Var != null) {
            jp0Var.notifyDataSetChanged();
        }
    }

    @Override // defpackage.dq0
    public final boolean g() {
        return false;
    }

    @Override // defpackage.xp0
    public final void l(View view) {
        this.A = view;
    }

    @Override // defpackage.xp0
    public final void m(boolean z) {
        this.s.c = z;
    }

    @Override // defpackage.h91
    public final ww n() {
        return this.w.r;
    }

    @Override // defpackage.xp0
    public final void o(int i) {
        this.H = i;
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        this.E = true;
        this.r.c(true);
        ViewTreeObserver viewTreeObserver = this.D;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                this.D = this.B.getViewTreeObserver();
            }
            this.D.removeGlobalOnLayoutListener(this.x);
            this.D = null;
        }
        this.B.removeOnAttachStateChangeListener(this.y);
        PopupWindow.OnDismissListener onDismissListener = this.z;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    @Override // defpackage.xp0
    public final void p(int i) {
        this.w.u = i;
    }

    @Override // defpackage.xp0
    public final void q(PopupWindow.OnDismissListener onDismissListener) {
        this.z = onDismissListener;
    }

    @Override // defpackage.xp0
    public final void r(boolean z) {
        this.I = z;
    }

    @Override // defpackage.xp0
    public final void s(int i) {
        this.w.i(i);
    }

    @Override // defpackage.h91
    public final void show() {
        View view;
        if (a()) {
            return;
        }
        if (this.E || (view = this.A) == null) {
            t0.o("StandardMenuPopup cannot be used without an anchor");
            return;
        }
        this.B = view;
        bq0 bq0Var = this.w;
        m8 m8Var = bq0Var.O;
        m8 m8Var2 = bq0Var.O;
        m8Var.setOnDismissListener(this);
        bq0Var.E = this;
        bq0Var.N = true;
        m8Var2.setFocusable(true);
        View view2 = this.B;
        boolean z = this.D == null;
        ViewTreeObserver viewTreeObserver = view2.getViewTreeObserver();
        this.D = viewTreeObserver;
        if (z) {
            viewTreeObserver.addOnGlobalLayoutListener(this.x);
        }
        view2.addOnAttachStateChangeListener(this.y);
        bq0Var.D = view2;
        bq0Var.A = this.H;
        boolean z2 = this.F;
        Context context = this.q;
        jp0 jp0Var = this.s;
        if (!z2) {
            this.G = xp0.k(jp0Var, context, this.u);
            this.F = true;
        }
        bq0Var.q(this.G);
        m8Var2.setInputMethodMode(2);
        Rect rect = this.p;
        bq0Var.M = rect != null ? new Rect(rect) : null;
        bq0Var.show();
        ww wwVar = bq0Var.r;
        wwVar.setOnKeyListener(this);
        if (this.I) {
            mp0 mp0Var = this.r;
            if (mp0Var.m != null) {
                FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(context).inflate(R.layout.abc_popup_menu_header_item_layout, (ViewGroup) wwVar, false);
                TextView textView = (TextView) frameLayout.findViewById(android.R.id.title);
                if (textView != null) {
                    textView.setText(mp0Var.m);
                }
                frameLayout.setEnabled(false);
                wwVar.addHeaderView(frameLayout, null, false);
            }
        }
        bq0Var.m(jp0Var);
        bq0Var.show();
    }

    @Override // defpackage.xp0
    public final void j(mp0 mp0Var) {
    }
}
