package defpackage;

import android.widget.AbsListView;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class bl0 implements AbsListView.OnScrollListener {
    public final /* synthetic */ dl0 a;

    public bl0(dl0 dl0Var) {
        this.a = dl0Var;
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScrollStateChanged(AbsListView absListView, int i) {
        dl0 dl0Var = this.a;
        zk0 zk0Var = dl0Var.G;
        m8 m8Var = dl0Var.O;
        if (i != 1 || m8Var.getInputMethodMode() == 2 || m8Var.getContentView() == null) {
            return;
        }
        dl0Var.K.removeCallbacks(zk0Var);
        zk0Var.run();
    }

    @Override // android.widget.AbsListView.OnScrollListener
    public final void onScroll(AbsListView absListView, int i, int i2, int i3) {
    }
}
