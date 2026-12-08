package defpackage;

import android.os.Build;
import android.window.OnBackInvokedCallback;
import android.window.OnBackInvokedDispatcher;
import java.util.Iterator;
import java.util.ListIterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ju0 {
    public final Runnable a;
    public final aa b = new aa();
    public cu0 c;
    public final OnBackInvokedCallback d;
    public OnBackInvokedDispatcher e;
    public boolean f;
    public boolean g;

    public ju0(Runnable runnable) {
        this.a = runnable;
        int i = Build.VERSION.SDK_INT;
        if (i >= 33) {
            this.d = i >= 34 ? vs.G(new du0(this, 0), new du0(this, 1), new eu0(this, 0), new eu0(this, 1)) : new s7(new eu0(this, 2), 3);
        }
    }

    public final void a(uj0 uj0Var, cu0 cu0Var) {
        cu0Var.getClass();
        nj0 lifecycle = uj0Var.getLifecycle();
        if (((xj0) lifecycle).i == mj0.p) {
            return;
        }
        cu0Var.addCancellable(new gu0(this, lifecycle, cu0Var));
        e();
        cu0Var.setEnabledChangedCallback$activity_release(new iu0(0, this, ju0.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    public final void b() {
        cu0 cu0Var;
        cu0 cu0Var2 = this.c;
        if (cu0Var2 == null) {
            aa aaVar = this.b;
            ListIterator listIterator = aaVar.listIterator(aaVar.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    cu0Var = 0;
                    break;
                } else {
                    cu0Var = listIterator.previous();
                    if (((cu0) cu0Var).isEnabled()) {
                        break;
                    }
                }
            }
            cu0Var2 = cu0Var;
        }
        this.c = null;
        if (cu0Var2 != null) {
            cu0Var2.handleOnBackCancelled();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.lang.Object] */
    public final void c() {
        cu0 cu0Var;
        cu0 cu0Var2 = this.c;
        if (cu0Var2 == null) {
            aa aaVar = this.b;
            ListIterator listIterator = aaVar.listIterator(aaVar.b());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    cu0Var = 0;
                    break;
                } else {
                    cu0Var = listIterator.previous();
                    if (((cu0) cu0Var).isEnabled()) {
                        break;
                    }
                }
            }
            cu0Var2 = cu0Var;
        }
        this.c = null;
        if (cu0Var2 != null) {
            cu0Var2.handleOnBackPressed();
        } else {
            this.a.run();
        }
    }

    public final void d(boolean z) {
        OnBackInvokedCallback onBackInvokedCallback;
        OnBackInvokedDispatcher onBackInvokedDispatcher = this.e;
        if (onBackInvokedDispatcher == null || (onBackInvokedCallback = this.d) == null) {
            return;
        }
        if (z && !this.f) {
            h1.k(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f = true;
        } else {
            if (z || !this.f) {
                return;
            }
            h1.o(onBackInvokedDispatcher, onBackInvokedCallback);
            this.f = false;
        }
    }

    public final void e() {
        boolean z = this.g;
        boolean z2 = false;
        aa aaVar = this.b;
        if (aaVar == null || !aaVar.isEmpty()) {
            Iterator<E> it = aaVar.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                } else if (((cu0) it.next()).isEnabled()) {
                    z2 = true;
                    break;
                }
            }
        }
        this.g = z2;
        if (z2 == z || Build.VERSION.SDK_INT < 33) {
            return;
        }
        d(z2);
    }
}
