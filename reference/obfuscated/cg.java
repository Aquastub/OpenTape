package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.os.Handler;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import com.owner.tapee.R;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class cg extends xp0 implements View.OnKeyListener, PopupWindow.OnDismissListener {
    public View C;
    public View D;
    public int E;
    public boolean F;
    public boolean G;
    public int H;
    public int I;
    public boolean K;
    public cq0 L;
    public ViewTreeObserver M;
    public PopupWindow.OnDismissListener N;
    public boolean O;
    public final Context q;
    public final int r;
    public final int s;
    public final boolean t;
    public final Handler u;
    public final ArrayList v = new ArrayList();
    public final ArrayList w = new ArrayList();
    public final t8 x = new t8(this, 2);
    public final zf y = new zf(this, 0);
    public final io1 z = new io1(this, 14);
    public int A = 0;
    public int B = 0;
    public boolean J = false;

    public cg(Context context, View view, int i, boolean z) {
        this.q = context;
        this.C = view;
        this.s = i;
        this.t = z;
        this.E = view.getLayoutDirection() != 1 ? 1 : 0;
        Resources resources = context.getResources();
        this.r = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.u = new Handler();
    }

    @Override // defpackage.h91
    public final boolean a() {
        ArrayList arrayList = this.w;
        return arrayList.size() > 0 && ((bg) arrayList.get(0)).a.O.isShowing();
    }

    @Override // defpackage.dq0
    public final void b(mp0 mp0Var, boolean z) {
        ArrayList arrayList = this.w;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (mp0Var == ((bg) arrayList.get(i)).b) {
                break;
            } else {
                i++;
            }
        }
        if (i < 0) {
            return;
        }
        int i2 = i + 1;
        if (i2 < arrayList.size()) {
            ((bg) arrayList.get(i2)).b.c(false);
        }
        bg bgVar = (bg) arrayList.remove(i);
        mp0 mp0Var2 = bgVar.b;
        bq0 bq0Var = bgVar.a;
        m8 m8Var = bq0Var.O;
        mp0Var2.r(this);
        if (this.O) {
            m8Var.setExitTransition(null);
            m8Var.setAnimationStyle(0);
        }
        bq0Var.dismiss();
        int size2 = arrayList.size();
        if (size2 > 0) {
            this.E = ((bg) arrayList.get(size2 - 1)).c;
        } else {
            this.E = this.C.getLayoutDirection() == 1 ? 0 : 1;
        }
        if (size2 != 0) {
            if (z) {
                ((bg) arrayList.get(0)).b.c(false);
                return;
            }
            return;
        }
        dismiss();
        cq0 cq0Var = this.L;
        if (cq0Var != null) {
            cq0Var.b(mp0Var, true);
        }
        ViewTreeObserver viewTreeObserver = this.M;
        if (viewTreeObserver != null) {
            if (viewTreeObserver.isAlive()) {
                this.M.removeGlobalOnLayoutListener(this.x);
            }
            this.M = null;
        }
        this.D.removeOnAttachStateChangeListener(this.y);
        this.N.onDismiss();
    }

    @Override // defpackage.dq0
    public final boolean c(yb1 yb1Var) {
        ArrayList arrayList = this.w;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            bg bgVar = (bg) obj;
            if (yb1Var == bgVar.b) {
                bgVar.a.r.requestFocus();
                return true;
            }
        }
        if (!yb1Var.hasVisibleItems()) {
            return false;
        }
        j(yb1Var);
        cq0 cq0Var = this.L;
        if (cq0Var != null) {
            cq0Var.k(yb1Var);
        }
        return true;
    }

    @Override // defpackage.h91
    public final void dismiss() {
        ArrayList arrayList = this.w;
        int size = arrayList.size();
        if (size > 0) {
            bg[] bgVarArr = (bg[]) arrayList.toArray(new bg[size]);
            for (int i = size - 1; i >= 0; i--) {
                bg bgVar = bgVarArr[i];
                if (bgVar.a.O.isShowing()) {
                    bgVar.a.dismiss();
                }
            }
        }
    }

    @Override // defpackage.dq0
    public final void e(cq0 cq0Var) {
        this.L = cq0Var;
    }

    @Override // defpackage.dq0
    public final void f(boolean z) {
        ArrayList arrayList = this.w;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ListAdapter adapter = ((bg) obj).a.r.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((jp0) adapter).notifyDataSetChanged();
        }
    }

    @Override // defpackage.dq0
    public final boolean g() {
        return false;
    }

    @Override // defpackage.xp0
    public final void j(mp0 mp0Var) {
        mp0Var.b(this, this.q);
        if (a()) {
            t(mp0Var);
        } else {
            this.v.add(mp0Var);
        }
    }

    @Override // defpackage.xp0
    public final void l(View view) {
        if (this.C != view) {
            this.C = view;
            this.B = Gravity.getAbsoluteGravity(this.A, view.getLayoutDirection());
        }
    }

    @Override // defpackage.xp0
    public final void m(boolean z) {
        this.J = z;
    }

    @Override // defpackage.h91
    public final ww n() {
        ArrayList arrayList = this.w;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((bg) fo.g(1, arrayList)).a.r;
    }

    @Override // defpackage.xp0
    public final void o(int i) {
        if (this.A != i) {
            this.A = i;
            this.B = Gravity.getAbsoluteGravity(i, this.C.getLayoutDirection());
        }
    }

    @Override // android.widget.PopupWindow.OnDismissListener
    public final void onDismiss() {
        bg bgVar;
        ArrayList arrayList = this.w;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                bgVar = null;
                break;
            }
            bgVar = (bg) arrayList.get(i);
            if (!bgVar.a.O.isShowing()) {
                break;
            } else {
                i++;
            }
        }
        if (bgVar != null) {
            bgVar.b.c(false);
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
        this.F = true;
        this.H = i;
    }

    @Override // defpackage.xp0
    public final void q(PopupWindow.OnDismissListener onDismissListener) {
        this.N = onDismissListener;
    }

    @Override // defpackage.xp0
    public final void r(boolean z) {
        this.K = z;
    }

    @Override // defpackage.xp0
    public final void s(int i) {
        this.G = true;
        this.I = i;
    }

    @Override // defpackage.h91
    public final void show() {
        if (a()) {
            return;
        }
        ArrayList arrayList = this.v;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            t((mp0) obj);
        }
        arrayList.clear();
        View view = this.C;
        this.D = view;
        if (view != null) {
            boolean z = this.M == null;
            ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
            this.M = viewTreeObserver;
            if (z) {
                viewTreeObserver.addOnGlobalLayoutListener(this.x);
            }
            this.D.addOnAttachStateChangeListener(this.y);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x015e, code lost:
    
        if (((r2.getWidth() + r9[r16]) + r5) > r7.right) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0160, code lost:
    
        r2 = r16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x0164, code lost:
    
        r2 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0169, code lost:
    
        if ((r9[r16] - r5) < 0) goto L70;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void t(defpackage.mp0 r19) {
        /*
            Method dump skipped, instructions count: 565
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cg.t(mp0):void");
    }
}
