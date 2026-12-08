package defpackage;

import android.view.ViewGroup;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ig extends nh1 {
    public boolean a = false;
    public final ViewGroup b;

    public ig(ViewGroup viewGroup) {
        this.b = viewGroup;
    }

    @Override // defpackage.nh1, defpackage.lh1
    public final void b() {
        xc.e0(this.b, false);
    }

    @Override // defpackage.lh1
    public final void c(mh1 mh1Var) {
        if (!this.a) {
            xc.e0(this.b, false);
        }
        mh1Var.z(this);
    }

    @Override // defpackage.nh1, defpackage.lh1
    public final void d() {
        xc.e0(this.b, true);
    }

    @Override // defpackage.nh1, defpackage.lh1
    public final void e(mh1 mh1Var) {
        xc.e0(this.b, false);
        this.a = true;
    }
}
