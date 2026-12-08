package defpackage;

import android.view.View;
import android.view.ViewGroup;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class p60 implements View.OnAttachStateChangeListener {
    public final /* synthetic */ k70 p;
    public final /* synthetic */ q60 q;

    public p60(q60 q60Var, k70 k70Var) {
        this.q = q60Var;
        this.p = k70Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View view) {
        k70 k70Var = this.p;
        h60 h60Var = k70Var.c;
        k70Var.k();
        fu.f((ViewGroup) h60Var.W.getParent(), this.q.p.E()).e();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View view) {
    }
}
