package defpackage;

import android.view.View;
import android.view.ViewTreeObserver;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class xu0 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    public final View p;
    public ViewTreeObserver q;
    public final Runnable r;

    public xu0(View view, Runnable runnable) {
        this.p = view;
        this.q = view.getViewTreeObserver();
        this.r = runnable;
    }

    public static void a(View view, Runnable runnable) {
        if (view == null) {
            al1.g("view == null");
            return;
        }
        xu0 xu0Var = new xu0(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(xu0Var);
        view.addOnAttachStateChangeListener(xu0Var);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        boolean isAlive = this.q.isAlive();
        View view = this.p;
        if (isAlive) {
            this.q.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
        this.r.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        this.q = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
        boolean isAlive = this.q.isAlive();
        View view2 = this.p;
        if (isAlive) {
            this.q.removeOnPreDrawListener(this);
        } else {
            view2.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view2.removeOnAttachStateChangeListener(this);
    }
}
