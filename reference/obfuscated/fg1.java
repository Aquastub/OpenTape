package defpackage;

import androidx.appcompat.widget.Toolbar;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class fg1 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ Toolbar q;

    public /* synthetic */ fg1(Toolbar toolbar, int i) {
        this.p = i;
        this.q = toolbar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        Toolbar toolbar = this.q;
        switch (i) {
            case 0:
                hg1 hg1Var = toolbar.e0;
                sp0 sp0Var = hg1Var == null ? null : hg1Var.q;
                if (sp0Var != null) {
                    sp0Var.collapseActionView();
                    break;
                }
                break;
            default:
                toolbar.n();
                break;
        }
    }
}
