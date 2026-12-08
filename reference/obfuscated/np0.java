package defpackage;

import android.content.DialogInterface;
import android.view.KeyEvent;
import android.view.View;
import android.view.Window;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class np0 implements DialogInterface.OnKeyListener, DialogInterface.OnClickListener, DialogInterface.OnDismissListener, cq0 {
    public yb1 p;
    public j5 q;
    public xk0 r;

    @Override // defpackage.cq0
    public final void b(mp0 mp0Var, boolean z) {
        j5 j5Var;
        if ((z || mp0Var == this.p) && (j5Var = this.q) != null) {
            j5Var.dismiss();
        }
    }

    @Override // defpackage.cq0
    public final boolean k(mp0 mp0Var) {
        return false;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        yb1 yb1Var = this.p;
        xk0 xk0Var = this.r;
        if (xk0Var.u == null) {
            xk0Var.u = new wk0(xk0Var);
        }
        yb1Var.q(xk0Var.u.getItem(i), null, 0);
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        this.r.b(this.p, true);
    }

    @Override // android.content.DialogInterface.OnKeyListener
    public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        Window window;
        View decorView;
        KeyEvent.DispatcherState keyDispatcherState;
        View decorView2;
        KeyEvent.DispatcherState keyDispatcherState2;
        yb1 yb1Var = this.p;
        if (i == 82 || i == 4) {
            if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                Window window2 = this.q.getWindow();
                if (window2 != null && (decorView2 = window2.getDecorView()) != null && (keyDispatcherState2 = decorView2.getKeyDispatcherState()) != null) {
                    keyDispatcherState2.startTracking(keyEvent, this);
                    return true;
                }
            } else if (keyEvent.getAction() == 1 && !keyEvent.isCanceled() && (window = this.q.getWindow()) != null && (decorView = window.getDecorView()) != null && (keyDispatcherState = decorView.getKeyDispatcherState()) != null && keyDispatcherState.isTracking(keyEvent)) {
                yb1Var.c(true);
                dialogInterface.dismiss();
                return true;
            }
        }
        return yb1Var.performShortcut(i, keyEvent, 0);
    }
}
