package defpackage;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import android.view.MenuItem;
import android.widget.PopupWindow;
import java.lang.reflect.Method;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class bq0 extends dl0 implements rp0 {
    public static final Method S;
    public io1 R;

    static {
        try {
            if (Build.VERSION.SDK_INT <= 28) {
                S = PopupWindow.class.getDeclaredMethod("setTouchModal", Boolean.TYPE);
            }
        } catch (NoSuchMethodException unused) {
            Log.i("MenuPopupWindow", "Could not find method setTouchModal() on PopupWindow. Oh well.");
        }
    }

    @Override // defpackage.rp0
    public final void c(mp0 mp0Var, MenuItem menuItem) {
        io1 io1Var = this.R;
        if (io1Var != null) {
            io1Var.c(mp0Var, menuItem);
        }
    }

    @Override // defpackage.rp0
    public final void h(mp0 mp0Var, sp0 sp0Var) {
        io1 io1Var = this.R;
        if (io1Var != null) {
            io1Var.h(mp0Var, sp0Var);
        }
    }

    @Override // defpackage.dl0
    public final ww p(Context context, boolean z) {
        aq0 aq0Var = new aq0(context, z);
        aq0Var.setHoverListener(this);
        return aq0Var;
    }
}
