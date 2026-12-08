package defpackage;

import android.content.DialogInterface;
import android.view.View;
import android.widget.AdapterView;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class d5 implements AdapterView.OnItemClickListener {
    public final /* synthetic */ h5 p;
    public final /* synthetic */ e5 q;

    public d5(e5 e5Var, h5 h5Var) {
        this.q = e5Var;
        this.p = h5Var;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        e5 e5Var = this.q;
        DialogInterface.OnClickListener onClickListener = e5Var.q;
        h5 h5Var = this.p;
        onClickListener.onClick(h5Var.b, i);
        if (e5Var.s) {
            return;
        }
        h5Var.b.dismiss();
    }
}
