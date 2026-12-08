package defpackage;

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class u91 extends e11 {
    public boolean a = false;
    public final /* synthetic */ v91 b;

    public u91(v91 v91Var) {
        this.b = v91Var;
    }

    @Override // defpackage.e11
    public final void a(RecyclerView recyclerView, int i) {
        if (i == 0 && this.a) {
            this.a = false;
            this.b.e();
        }
    }

    @Override // defpackage.e11
    public final void b(RecyclerView recyclerView, int i, int i2) {
        if (i == 0 && i2 == 0) {
            return;
        }
        this.a = true;
    }
}
