package defpackage;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import java.util.ArrayList;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class i11 extends v01 {
    public final /* synthetic */ RecyclerView a;

    public i11(RecyclerView recyclerView) {
        this.a = recyclerView;
    }

    @Override // defpackage.v01
    public final void a() {
        RecyclerView recyclerView = this.a;
        recyclerView.k(null);
        recyclerView.v0.f = true;
        recyclerView.Y(true);
        if (recyclerView.t.k()) {
            return;
        }
        recyclerView.requestLayout();
    }

    @Override // defpackage.v01
    public final void b(int i, int i2, Object obj) {
        RecyclerView recyclerView = this.a;
        recyclerView.k(null);
        f4 f4Var = recyclerView.t;
        ArrayList arrayList = (ArrayList) f4Var.c;
        if (i2 < 1) {
            return;
        }
        arrayList.add(f4Var.m(obj, 4, i, i2));
        f4Var.a |= 4;
        if (arrayList.size() == 1) {
            g();
        }
    }

    @Override // defpackage.v01
    public final void c(int i, int i2) {
        RecyclerView recyclerView = this.a;
        recyclerView.k(null);
        f4 f4Var = recyclerView.t;
        ArrayList arrayList = (ArrayList) f4Var.c;
        if (i2 < 1) {
            return;
        }
        arrayList.add(f4Var.m(null, 1, i, i2));
        f4Var.a |= 1;
        if (arrayList.size() == 1) {
            g();
        }
    }

    @Override // defpackage.v01
    public final void d(int i, int i2) {
        RecyclerView recyclerView = this.a;
        recyclerView.k(null);
        f4 f4Var = recyclerView.t;
        ArrayList arrayList = (ArrayList) f4Var.c;
        if (i == i2) {
            return;
        }
        arrayList.add(f4Var.m(null, 8, i, i2));
        f4Var.a |= 8;
        if (arrayList.size() == 1) {
            g();
        }
    }

    @Override // defpackage.v01
    public final void e(int i, int i2) {
        RecyclerView recyclerView = this.a;
        recyclerView.k(null);
        f4 f4Var = recyclerView.t;
        ArrayList arrayList = (ArrayList) f4Var.c;
        if (i2 < 1) {
            return;
        }
        arrayList.add(f4Var.m(null, 2, i, i2));
        f4Var.a |= 2;
        if (arrayList.size() == 1) {
            g();
        }
    }

    @Override // defpackage.v01
    public final void f() {
        c cVar;
        RecyclerView recyclerView = this.a;
        if (recyclerView.s == null || (cVar = recyclerView.B) == null || !cVar.canRestoreState()) {
            return;
        }
        recyclerView.requestLayout();
    }

    public final void g() {
        RecyclerView recyclerView = this.a;
        if (!recyclerView.I || !recyclerView.H) {
            recyclerView.P = true;
            recyclerView.requestLayout();
        } else {
            q01 q01Var = recyclerView.x;
            WeakHashMap weakHashMap = pm1.a;
            recyclerView.postOnAnimation(q01Var);
        }
    }
}
