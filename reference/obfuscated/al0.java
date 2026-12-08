package defpackage;

import android.database.DataSetObserver;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class al0 extends DataSetObserver {
    public final /* synthetic */ dl0 a;

    public al0(dl0 dl0Var) {
        this.a = dl0Var;
    }

    @Override // android.database.DataSetObserver
    public final void onChanged() {
        dl0 dl0Var = this.a;
        if (dl0Var.O.isShowing()) {
            dl0Var.show();
        }
    }

    @Override // android.database.DataSetObserver
    public final void onInvalidated() {
        this.a.dismiss();
    }
}
