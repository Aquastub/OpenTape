package defpackage;

import android.view.View;
import android.widget.AdapterView;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class yk0 implements AdapterView.OnItemSelectedListener {
    public final /* synthetic */ dl0 p;

    public yk0(dl0 dl0Var) {
        this.p = dl0Var;
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
        ww wwVar;
        if (i == -1 || (wwVar = this.p.r) == null) {
            return;
        }
        wwVar.setListSelectionHidden(false);
    }

    @Override // android.widget.AdapterView.OnItemSelectedListener
    public final void onNothingSelected(AdapterView adapterView) {
    }
}
