package defpackage;

import android.util.SparseArray;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class pq0 {
    public final SparseArray a;
    public wi1 b;

    public pq0(int i) {
        this.a = new SparseArray(i);
    }

    public final void a(wi1 wi1Var, int i, int i2) {
        int a = wi1Var.a(i);
        SparseArray sparseArray = this.a;
        pq0 pq0Var = sparseArray == null ? null : (pq0) sparseArray.get(a);
        if (pq0Var == null) {
            pq0Var = new pq0(1);
            sparseArray.put(wi1Var.a(i), pq0Var);
        }
        if (i2 > i) {
            pq0Var.a(wi1Var, i + 1, i2);
        } else {
            pq0Var.b = wi1Var;
        }
    }
}
