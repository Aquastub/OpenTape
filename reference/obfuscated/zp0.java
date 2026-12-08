package defpackage;

import android.content.Context;
import android.graphics.Point;
import android.graphics.Rect;
import android.view.Display;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.PopupWindow;
import com.owner.tapee.R;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class zp0 {
    public final Context a;
    public final mp0 b;
    public final boolean c;
    public final int d;
    public View e;
    public boolean g;
    public cq0 h;
    public xp0 i;
    public PopupWindow.OnDismissListener j;
    public int f = 8388611;
    public final yp0 k = new yp0(this);

    public zp0(Context context, mp0 mp0Var, View view, boolean z, int i, int i2) {
        this.a = context;
        this.b = mp0Var;
        this.e = view;
        this.c = z;
        this.d = i;
    }

    public final xp0 a() {
        xp0 va1Var;
        if (this.i == null) {
            Context context = this.a;
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            Point point = new Point();
            defaultDisplay.getRealSize(point);
            int min = Math.min(point.x, point.y);
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.abc_cascading_menus_min_smallest_width);
            Context context2 = this.a;
            if (min >= dimensionPixelSize) {
                va1Var = new cg(context2, this.e, this.d, this.c);
            } else {
                va1Var = new va1(context2, this.b, this.e, this.d, this.c);
            }
            va1Var.j(this.b);
            va1Var.q(this.k);
            va1Var.l(this.e);
            va1Var.e(this.h);
            va1Var.m(this.g);
            va1Var.o(this.f);
            this.i = va1Var;
        }
        return this.i;
    }

    public final boolean b() {
        xp0 xp0Var = this.i;
        return xp0Var != null && xp0Var.a();
    }

    public void c() {
        this.i = null;
        PopupWindow.OnDismissListener onDismissListener = this.j;
        if (onDismissListener != null) {
            onDismissListener.onDismiss();
        }
    }

    public final void d(int i, int i2, boolean z, boolean z2) {
        xp0 a = a();
        a.r(z2);
        if (z) {
            if ((Gravity.getAbsoluteGravity(this.f, this.e.getLayoutDirection()) & 7) == 5) {
                i -= this.e.getWidth();
            }
            a.p(i);
            a.s(i2);
            int i3 = (int) ((this.a.getResources().getDisplayMetrics().density * 48.0f) / 2.0f);
            a.p = new Rect(i - i3, i2 - i3, i + i3, i2 + i3);
        }
        a.show();
    }
}
