package defpackage;

import android.app.Dialog;
import android.view.View;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class nv extends vs {
    public final /* synthetic */ f60 w;
    public final /* synthetic */ ov x;

    public nv(ov ovVar, f60 f60Var) {
        this.x = ovVar;
        this.w = f60Var;
    }

    @Override // defpackage.vs
    public final View Y(int i) {
        f60 f60Var = this.w;
        if (f60Var.Z()) {
            return f60Var.Y(i);
        }
        Dialog dialog = this.x.w0;
        if (dialog != null) {
            return dialog.findViewById(i);
        }
        return null;
    }

    @Override // defpackage.vs
    public final boolean Z() {
        return this.w.Z() || this.x.A0;
    }
}
