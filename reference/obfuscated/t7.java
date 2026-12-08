package defpackage;

import android.content.Context;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.SearchEvent;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class t7 implements Window.Callback {
    public final Window.Callback p;
    public lg1 q;
    public boolean r;
    public boolean s;
    public boolean t;
    public final /* synthetic */ z7 u;

    public t7(z7 z7Var, Window.Callback callback) {
        this.u = z7Var;
        if (callback != null) {
            this.p = callback;
        } else {
            t0.k("Window callback may not be null");
            throw null;
        }
    }

    public final void a(Window.Callback callback) {
        try {
            this.r = true;
            callback.onContentChanged();
        } finally {
            this.r = false;
        }
    }

    public final boolean b(int i, Menu menu) {
        return this.p.onMenuOpened(i, menu);
    }

    public final void c(int i, Menu menu) {
        this.p.onPanelClosed(i, menu);
    }

    public final void d(List list, Menu menu, int i) {
        this.p.onProvideKeyboardShortcuts(list, menu, i);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        return this.p.dispatchGenericMotionEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        boolean z = this.s;
        Window.Callback callback = this.p;
        return z ? callback.dispatchKeyEvent(keyEvent) : this.u.v(keyEvent) || callback.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        if (!this.p.dispatchKeyShortcutEvent(keyEvent)) {
            int keyCode = keyEvent.getKeyCode();
            z7 z7Var = this.u;
            z7Var.B();
            w1 w1Var = z7Var.D;
            if (w1Var == null || !w1Var.j(keyCode, keyEvent)) {
                y7 y7Var = z7Var.a0;
                if (y7Var == null || !z7Var.G(y7Var, keyEvent.getKeyCode(), keyEvent)) {
                    if (z7Var.a0 == null) {
                        y7 A = z7Var.A(0);
                        z7Var.H(A, keyEvent);
                        boolean G = z7Var.G(A, keyEvent.getKeyCode(), keyEvent);
                        A.k = false;
                        if (G) {
                        }
                    }
                    return false;
                }
                y7 y7Var2 = z7Var.a0;
                if (y7Var2 != null) {
                    y7Var2.l = true;
                    return true;
                }
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return this.p.dispatchPopulateAccessibilityEvent(accessibilityEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        return this.p.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        return this.p.dispatchTrackballEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        this.p.onActionModeFinished(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        this.p.onActionModeStarted(actionMode);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        this.p.onAttachedToWindow();
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        if (this.r) {
            this.p.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        if (i != 0 || (menu instanceof mp0)) {
            return this.p.onCreatePanelMenu(i, menu);
        }
        return false;
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i) {
        lg1 lg1Var = this.q;
        if (lg1Var != null) {
            View view = i == 0 ? new View(lg1Var.p.a.a.getContext()) : null;
            if (view != null) {
                return view;
            }
        }
        return this.p.onCreatePanelView(i);
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        this.p.onDetachedFromWindow();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        return this.p.onMenuItemSelected(i, menuItem);
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i, Menu menu) {
        b(i, menu);
        if (i == 108) {
            z7 z7Var = this.u;
            z7Var.B();
            w1 w1Var = z7Var.D;
            if (w1Var != null) {
                w1Var.c(true);
            }
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        if (this.t) {
            this.p.onPanelClosed(i, menu);
            return;
        }
        c(i, menu);
        z7 z7Var = this.u;
        if (i == 108) {
            z7Var.B();
            w1 w1Var = z7Var.D;
            if (w1Var != null) {
                w1Var.c(false);
                return;
            }
            return;
        }
        if (i == 0) {
            y7 A = z7Var.A(i);
            if (A.m) {
                z7Var.t(A, false);
            }
        }
    }

    @Override // android.view.Window.Callback
    public final void onPointerCaptureChanged(boolean z) {
        u6.g(this.p, z);
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        mp0 mp0Var = menu instanceof mp0 ? (mp0) menu : null;
        if (i == 0 && mp0Var == null) {
            return false;
        }
        if (mp0Var != null) {
            mp0Var.x = true;
        }
        lg1 lg1Var = this.q;
        if (lg1Var != null && i == 0) {
            mg1 mg1Var = lg1Var.p;
            if (!mg1Var.d) {
                mg1Var.a.l = true;
                mg1Var.d = true;
            }
        }
        boolean onPreparePanel = this.p.onPreparePanel(i, view, menu);
        if (mp0Var != null) {
            mp0Var.x = false;
        }
        return onPreparePanel;
    }

    @Override // android.view.Window.Callback
    public final void onProvideKeyboardShortcuts(List list, Menu menu, int i) {
        mp0 mp0Var = this.u.A(0).h;
        if (mp0Var != null) {
            d(list, mp0Var, i);
        } else {
            d(list, menu, i);
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        return this.p.onSearchRequested(searchEvent);
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        this.p.onWindowAttributesChanged(layoutParams);
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        this.p.onWindowFocusChanged(z);
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        if (i != 0) {
            return this.p.onWindowStartingActionMode(callback, i);
        }
        z7 z7Var = this.u;
        Context context = z7Var.z;
        y4 y4Var = new y4();
        y4Var.q = context;
        y4Var.p = callback;
        y4Var.r = new ArrayList();
        y4Var.s = new j91(0);
        r2 n = z7Var.n(y4Var);
        if (n != null) {
            return y4Var.p(n);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        return this.p.onSearchRequested();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        return null;
    }
}
