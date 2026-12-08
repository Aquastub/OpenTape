package defpackage;

import android.view.View;
import android.widget.AdapterView;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class w8 implements AdapterView.OnItemClickListener {
    public final /* synthetic */ y8 p;

    public w8(y8 y8Var) {
        this.p = y8Var;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        y8 y8Var = this.p;
        b9 b9Var = y8Var.V;
        b9Var.setSelection(i);
        if (b9Var.getOnItemClickListener() != null) {
            b9Var.performItemClick(view, i, y8Var.S.getItemId(i));
        }
        y8Var.dismiss();
    }
}
