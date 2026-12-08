package defpackage;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.widget.ActionMenuView;
import com.owner.tapee.R;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class m2 implements dq0 {
    public boolean A;
    public boolean B;
    public int C;
    public int D;
    public int E;
    public boolean F;
    public i2 H;
    public i2 I;
    public k2 J;
    public j2 K;
    public final Context p;
    public Context q;
    public mp0 r;
    public final LayoutInflater s;
    public cq0 t;
    public gq0 w;
    public l2 x;
    public Drawable y;
    public boolean z;
    public final int u = R.layout.abc_action_menu_layout;
    public final int v = R.layout.abc_action_menu_item_layout;
    public final SparseBooleanArray G = new SparseBooleanArray();
    public final io1 L = new io1(this, 4);

    public m2(Context context) {
        this.p = context;
        this.s = LayoutInflater.from(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [android.view.View] */
    /* JADX WARN: Type inference failed for: r5v4, types: [fq0] */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    public final View a(sp0 sp0Var, View view, ViewGroup viewGroup) {
        View actionView = sp0Var.getActionView();
        if (actionView == null || sp0Var.e()) {
            ActionMenuItemView actionMenuItemView = view instanceof fq0 ? (fq0) view : (fq0) this.s.inflate(this.v, viewGroup, false);
            actionMenuItemView.b(sp0Var);
            ActionMenuItemView actionMenuItemView2 = actionMenuItemView;
            actionMenuItemView2.setItemInvoker((ActionMenuView) this.w);
            if (this.K == null) {
                this.K = new j2(this);
            }
            actionMenuItemView2.setPopupCallback(this.K);
            actionView = actionMenuItemView;
        }
        actionView.setVisibility(sp0Var.C ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof o2)) {
            actionView.setLayoutParams(ActionMenuView.k(layoutParams));
        }
        return actionView;
    }

    @Override // defpackage.dq0
    public final void b(mp0 mp0Var, boolean z) {
        j();
        i2 i2Var = this.I;
        if (i2Var != null && i2Var.b()) {
            i2Var.i.dismiss();
        }
        cq0 cq0Var = this.t;
        if (cq0Var != null) {
            cq0Var.b(mp0Var, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.dq0
    public final boolean c(yb1 yb1Var) {
        boolean z;
        if (yb1Var.hasVisibleItems()) {
            yb1 yb1Var2 = yb1Var;
            while (true) {
                mp0 mp0Var = yb1Var2.z;
                if (mp0Var == this.r) {
                    break;
                }
                yb1Var2 = (yb1) mp0Var;
            }
            sp0 sp0Var = yb1Var2.A;
            ViewGroup viewGroup = (ViewGroup) this.w;
            View view = null;
            if (viewGroup != null) {
                int childCount = viewGroup.getChildCount();
                int i = 0;
                while (true) {
                    if (i >= childCount) {
                        break;
                    }
                    View childAt = viewGroup.getChildAt(i);
                    if ((childAt instanceof fq0) && ((fq0) childAt).getItemData() == sp0Var) {
                        view = childAt;
                        break;
                    }
                    i++;
                }
            }
            if (view != null) {
                int i2 = yb1Var.A.a;
                int size = yb1Var.f.size();
                int i3 = 0;
                while (true) {
                    if (i3 >= size) {
                        z = false;
                        break;
                    }
                    MenuItem item = yb1Var.getItem(i3);
                    if (item.isVisible() && item.getIcon() != null) {
                        z = true;
                        break;
                    }
                    i3++;
                }
                i2 i2Var = new i2(this, this.q, yb1Var, view);
                this.I = i2Var;
                i2Var.g = z;
                xp0 xp0Var = i2Var.i;
                if (xp0Var != null) {
                    xp0Var.m(z);
                }
                i2 i2Var2 = this.I;
                if (!i2Var2.b()) {
                    if (i2Var2.e == null) {
                        t0.o("MenuPopupHelper cannot be used without an anchor");
                        return false;
                    }
                    i2Var2.d(0, 0, false, false);
                }
                cq0 cq0Var = this.t;
                if (cq0Var != null) {
                    cq0Var.k(yb1Var);
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.dq0
    public final boolean d(sp0 sp0Var) {
        return false;
    }

    @Override // defpackage.dq0
    public final void e(cq0 cq0Var) {
        throw null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.dq0
    public final void f(boolean z) {
        int i;
        ViewGroup viewGroup = (ViewGroup) this.w;
        ArrayList arrayList = null;
        boolean z2 = false;
        if (viewGroup != null) {
            mp0 mp0Var = this.r;
            if (mp0Var != null) {
                mp0Var.i();
                ArrayList l = this.r.l();
                int size = l.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    sp0 sp0Var = (sp0) l.get(i2);
                    if ((sp0Var.x & 32) == 32) {
                        View childAt = viewGroup.getChildAt(i);
                        sp0 itemData = childAt instanceof fq0 ? ((fq0) childAt).getItemData() : null;
                        View a = a(sp0Var, childAt, viewGroup);
                        if (sp0Var != itemData) {
                            a.setPressed(false);
                            a.jumpDrawablesToCurrentState();
                        }
                        if (a != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) a.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(a);
                            }
                            ((ViewGroup) this.w).addView(a, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.x) {
                    i++;
                } else {
                    viewGroup.removeViewAt(i);
                }
            }
        }
        ((View) this.w).requestLayout();
        mp0 mp0Var2 = this.r;
        if (mp0Var2 != null) {
            mp0Var2.i();
            ArrayList arrayList2 = mp0Var2.i;
            int size2 = arrayList2.size();
            for (int i3 = 0; i3 < size2; i3++) {
                tp0 tp0Var = ((sp0) arrayList2.get(i3)).A;
            }
        }
        mp0 mp0Var3 = this.r;
        if (mp0Var3 != null) {
            mp0Var3.i();
            arrayList = mp0Var3.j;
        }
        if (this.A && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z2 = !((sp0) arrayList.get(0)).C;
            } else if (size3 > 0) {
                z2 = true;
            }
        }
        l2 l2Var = this.x;
        if (z2) {
            if (l2Var == null) {
                this.x = new l2(this, this.p);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.x.getParent();
            if (viewGroup3 != this.w) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.x);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.w;
                l2 l2Var2 = this.x;
                actionMenuView.getClass();
                o2 j = ActionMenuView.j();
                j.a = true;
                actionMenuView.addView(l2Var2, j);
            }
        } else if (l2Var != null) {
            Object parent = l2Var.getParent();
            Object obj = this.w;
            if (parent == obj) {
                ((ViewGroup) obj).removeView(this.x);
            }
        }
        ((ActionMenuView) this.w).setOverflowReserved(this.A);
    }

    @Override // defpackage.dq0
    public final boolean g() {
        int i;
        ArrayList arrayList;
        int i2;
        boolean z;
        m2 m2Var = this;
        mp0 mp0Var = m2Var.r;
        if (mp0Var != null) {
            arrayList = mp0Var.l();
            i = arrayList.size();
        } else {
            i = 0;
            arrayList = null;
        }
        int i3 = m2Var.E;
        int i4 = m2Var.D;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) m2Var.w;
        int i5 = 0;
        boolean z2 = false;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            i2 = 2;
            z = true;
            if (i5 >= i) {
                break;
            }
            sp0 sp0Var = (sp0) arrayList.get(i5);
            int i8 = sp0Var.y;
            if ((i8 & 2) == 2) {
                i6++;
            } else if ((i8 & 1) == 1) {
                i7++;
            } else {
                z2 = true;
            }
            if (m2Var.F && sp0Var.C) {
                i3 = 0;
            }
            i5++;
        }
        if (m2Var.A && (z2 || i7 + i6 > i3)) {
            i3--;
        }
        int i9 = i3 - i6;
        SparseBooleanArray sparseBooleanArray = m2Var.G;
        sparseBooleanArray.clear();
        int i10 = 0;
        int i11 = 0;
        while (i10 < i) {
            sp0 sp0Var2 = (sp0) arrayList.get(i10);
            int i12 = sp0Var2.y;
            boolean z3 = (i12 & 2) == i2 ? z : false;
            int i13 = sp0Var2.b;
            if (z3) {
                View a = m2Var.a(sp0Var2, null, viewGroup);
                a.measure(makeMeasureSpec, makeMeasureSpec);
                int measuredWidth = a.getMeasuredWidth();
                i4 -= measuredWidth;
                if (i11 == 0) {
                    i11 = measuredWidth;
                }
                if (i13 != 0) {
                    sparseBooleanArray.put(i13, z);
                }
                sp0Var2.g(z);
            } else if ((i12 & 1) == z) {
                boolean z4 = sparseBooleanArray.get(i13);
                boolean z5 = ((i9 > 0 || z4) && i4 > 0) ? z : false;
                if (z5) {
                    View a2 = m2Var.a(sp0Var2, null, viewGroup);
                    a2.measure(makeMeasureSpec, makeMeasureSpec);
                    int measuredWidth2 = a2.getMeasuredWidth();
                    i4 -= measuredWidth2;
                    if (i11 == 0) {
                        i11 = measuredWidth2;
                    }
                    z5 &= i4 + i11 > 0;
                }
                if (z5 && i13 != 0) {
                    sparseBooleanArray.put(i13, true);
                } else if (z4) {
                    sparseBooleanArray.put(i13, false);
                    for (int i14 = 0; i14 < i10; i14++) {
                        sp0 sp0Var3 = (sp0) arrayList.get(i14);
                        if (sp0Var3.b == i13) {
                            if ((sp0Var3.x & 32) == 32) {
                                i9++;
                            }
                            sp0Var3.g(false);
                        }
                    }
                }
                if (z5) {
                    i9--;
                }
                sp0Var2.g(z5);
            } else {
                sp0Var2.g(false);
                i10++;
                i2 = 2;
                m2Var = this;
                z = true;
            }
            i10++;
            i2 = 2;
            m2Var = this;
            z = true;
        }
        return z;
    }

    @Override // defpackage.dq0
    public final boolean h(sp0 sp0Var) {
        return false;
    }

    @Override // defpackage.dq0
    public final void i(Context context, mp0 mp0Var) {
        this.q = context;
        LayoutInflater.from(context);
        this.r = mp0Var;
        Resources resources = context.getResources();
        if (!this.B) {
            this.A = true;
        }
        int i = 2;
        this.C = context.getResources().getDisplayMetrics().widthPixels / 2;
        Configuration configuration = context.getResources().getConfiguration();
        int i2 = configuration.screenWidthDp;
        int i3 = configuration.screenHeightDp;
        if (configuration.smallestScreenWidthDp > 600 || i2 > 600 || ((i2 > 960 && i3 > 720) || (i2 > 720 && i3 > 960))) {
            i = 5;
        } else if (i2 >= 500 || ((i2 > 640 && i3 > 480) || (i2 > 480 && i3 > 640))) {
            i = 4;
        } else if (i2 >= 360) {
            i = 3;
        }
        this.E = i;
        int i4 = this.C;
        if (this.A) {
            if (this.x == null) {
                l2 l2Var = new l2(this, this.p);
                this.x = l2Var;
                if (this.z) {
                    l2Var.setImageDrawable(this.y);
                    this.y = null;
                    this.z = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.x.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i4 -= this.x.getMeasuredWidth();
        } else {
            this.x = null;
        }
        this.D = i4;
        float f = resources.getDisplayMetrics().density;
    }

    public final boolean j() {
        Object obj;
        k2 k2Var = this.J;
        if (k2Var != null && (obj = this.w) != null) {
            ((View) obj).removeCallbacks(k2Var);
            this.J = null;
            return true;
        }
        i2 i2Var = this.H;
        if (i2Var == null) {
            return false;
        }
        if (i2Var.b()) {
            i2Var.i.dismiss();
        }
        return true;
    }

    public final boolean k() {
        i2 i2Var = this.H;
        return i2Var != null && i2Var.b();
    }

    public final boolean l() {
        mp0 mp0Var;
        int i = 0;
        if (this.A && !k() && (mp0Var = this.r) != null && this.w != null && this.J == null) {
            mp0Var.i();
            if (!mp0Var.j.isEmpty()) {
                k2 k2Var = new k2(i, this, new i2(this, this.q, this.r, this.x));
                this.J = k2Var;
                ((View) this.w).post(k2Var);
                return true;
            }
        }
        return false;
    }
}
