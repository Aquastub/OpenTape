package defpackage;

import android.view.View;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class f60 extends vs {
    public final /* synthetic */ h60 w;

    public f60(h60 h60Var) {
        this.w = h60Var;
    }

    @Override // defpackage.vs
    public final View Y(int i) {
        h60 h60Var = this.w;
        View view = h60Var.W;
        if (view != null) {
            return view.findViewById(i);
        }
        t0.o(ev.n("Fragment ", h60Var, " does not have a view"));
        return null;
    }

    @Override // defpackage.vs
    public final boolean Z() {
        return this.w.W != null;
    }
}
