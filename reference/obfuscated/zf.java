package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class zf implements View.OnAttachStateChangeListener {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;

    public /* synthetic */ zf(Object obj, int i) {
        this.p = i;
        this.q = obj;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        int i = this.p;
        Object obj = this.q;
        switch (i) {
            case 1:
                View view2 = (View) obj;
                view2.removeOnAttachStateChangeListener(this);
                WeakHashMap weakHashMap = pm1.a;
                view2.requestApplyInsets();
                break;
            case 2:
                Runnable[] runnableArr = (Runnable[]) obj;
                view.removeCallbacks(runnableArr[0]);
                view.postDelayed(runnableArr[0], 1000L);
                break;
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        int i = this.p;
        Object obj = this.q;
        switch (i) {
            case 0:
                cg cgVar = (cg) obj;
                ViewTreeObserver viewTreeObserver = cgVar.M;
                if (viewTreeObserver != null) {
                    if (!viewTreeObserver.isAlive()) {
                        cgVar.M = view.getViewTreeObserver();
                    }
                    cgVar.M.removeGlobalOnLayoutListener(cgVar.x);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
            case 1:
                break;
            case 2:
                view.removeCallbacks(((Runnable[]) obj)[0]);
                break;
            default:
                va1 va1Var = (va1) obj;
                ViewTreeObserver viewTreeObserver2 = va1Var.D;
                if (viewTreeObserver2 != null) {
                    if (!viewTreeObserver2.isAlive()) {
                        va1Var.D = view.getViewTreeObserver();
                    }
                    va1Var.D.removeGlobalOnLayoutListener(va1Var.x);
                }
                view.removeOnAttachStateChangeListener(this);
                break;
        }
    }

    private final void a(View view) {
    }

    private final void b(View view) {
    }

    private final void c(View view) {
    }
}
