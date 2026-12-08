package defpackage;

import android.view.ActionProvider;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class tp0 implements ActionProvider.VisibilityListener {
    public u70 a;
    public final ActionProvider b;

    public tp0(wp0 wp0Var, ActionProvider actionProvider) {
        this.b = actionProvider;
    }

    @Override // android.view.ActionProvider.VisibilityListener
    public final void onActionProviderVisibilityChanged(boolean z) {
        u70 u70Var = this.a;
        if (u70Var != null) {
            mp0 mp0Var = ((sp0) u70Var.q).n;
            mp0Var.h = true;
            mp0Var.p(true);
        }
    }
}
