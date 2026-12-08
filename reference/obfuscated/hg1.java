package defpackage;

import android.content.Context;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.appcompat.widget.Toolbar;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class hg1 implements dq0 {
    public mp0 p;
    public sp0 q;
    public final /* synthetic */ Toolbar r;

    public hg1(Toolbar toolbar) {
        this.r = toolbar;
    }

    @Override // defpackage.dq0
    public final boolean c(yb1 yb1Var) {
        return false;
    }

    @Override // defpackage.dq0
    public final boolean d(sp0 sp0Var) {
        Toolbar toolbar = this.r;
        KeyEvent.Callback callback = toolbar.x;
        if (callback instanceof dj) {
            ((up0) ((dj) callback)).p.onActionViewCollapsed();
        }
        toolbar.removeView(toolbar.x);
        toolbar.removeView(toolbar.w);
        toolbar.x = null;
        ArrayList arrayList = toolbar.T;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            toolbar.addView((View) arrayList.get(size));
        }
        arrayList.clear();
        this.q = null;
        toolbar.requestLayout();
        sp0Var.C = false;
        sp0Var.n.p(false);
        toolbar.w();
        return true;
    }

    @Override // defpackage.dq0
    public final void f(boolean z) {
        if (this.q != null) {
            mp0 mp0Var = this.p;
            if (mp0Var != null) {
                int size = mp0Var.f.size();
                for (int i = 0; i < size; i++) {
                    if (this.p.getItem(i) == this.q) {
                        return;
                    }
                }
            }
            d(this.q);
        }
    }

    @Override // defpackage.dq0
    public final boolean g() {
        return false;
    }

    @Override // defpackage.dq0
    public final boolean h(sp0 sp0Var) {
        Toolbar toolbar = this.r;
        toolbar.c();
        ViewParent parent = toolbar.w.getParent();
        if (parent != toolbar) {
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(toolbar.w);
            }
            toolbar.addView(toolbar.w);
        }
        View actionView = sp0Var.getActionView();
        toolbar.x = actionView;
        this.q = sp0Var;
        ViewParent parent2 = actionView.getParent();
        if (parent2 != toolbar) {
            if (parent2 instanceof ViewGroup) {
                ((ViewGroup) parent2).removeView(toolbar.x);
            }
            ig1 h = Toolbar.h();
            h.a = (toolbar.C & 112) | 8388611;
            h.b = 2;
            toolbar.x.setLayoutParams(h);
            toolbar.addView(toolbar.x);
        }
        for (int childCount = toolbar.getChildCount() - 1; childCount >= 0; childCount--) {
            View childAt = toolbar.getChildAt(childCount);
            if (((ig1) childAt.getLayoutParams()).b != 2 && childAt != toolbar.p) {
                toolbar.removeViewAt(childCount);
                toolbar.T.add(childAt);
            }
        }
        toolbar.requestLayout();
        sp0Var.C = true;
        sp0Var.n.p(false);
        KeyEvent.Callback callback = toolbar.x;
        if (callback instanceof dj) {
            ((up0) ((dj) callback)).p.onActionViewExpanded();
        }
        toolbar.w();
        return true;
    }

    @Override // defpackage.dq0
    public final void i(Context context, mp0 mp0Var) {
        sp0 sp0Var;
        mp0 mp0Var2 = this.p;
        if (mp0Var2 != null && (sp0Var = this.q) != null) {
            mp0Var2.d(sp0Var);
        }
        this.p = mp0Var;
    }

    @Override // defpackage.dq0
    public final void b(mp0 mp0Var, boolean z) {
    }
}
