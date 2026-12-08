package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class v91 extends d11 {
    public RecyclerView a;
    public final u91 b = new u91(this);

    public abstract int[] a(e eVar, View view);

    public abstract jk0 b(e eVar);

    public abstract View c(e eVar);

    public abstract int d(e eVar, int i, int i2);

    public final void e() {
        e layoutManager;
        View c;
        RecyclerView recyclerView = this.a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (c = c(layoutManager)) == null) {
            return;
        }
        int[] a = a(layoutManager, c);
        int i = a[0];
        if (i == 0 && a[1] == 0) {
            return;
        }
        this.a.i0(i, a[1], false);
    }
}
