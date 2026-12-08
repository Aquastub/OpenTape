package defpackage;

import androidx.recyclerview.widget.RecyclerView;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class z00 extends e11 {
    public final /* synthetic */ c10 a;

    public z00(c10 c10Var) {
        this.a = c10Var;
    }

    @Override // defpackage.e11
    public final void b(RecyclerView recyclerView, int i, int i2) {
        int computeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
        int computeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
        c10 c10Var = this.a;
        int i3 = c10Var.a;
        int computeVerticalScrollRange = c10Var.s.computeVerticalScrollRange();
        int i4 = c10Var.r;
        c10Var.t = computeVerticalScrollRange - i4 > 0 && i4 >= i3;
        int computeHorizontalScrollRange = c10Var.s.computeHorizontalScrollRange();
        int i5 = c10Var.q;
        boolean z = computeHorizontalScrollRange - i5 > 0 && i5 >= i3;
        c10Var.u = z;
        boolean z2 = c10Var.t;
        if (!z2 && !z) {
            if (c10Var.v != 0) {
                c10Var.g(0);
                return;
            }
            return;
        }
        if (z2) {
            float f = i4;
            c10Var.l = (int) ((((f / 2.0f) + computeVerticalScrollOffset) * f) / computeVerticalScrollRange);
            c10Var.k = Math.min(i4, (i4 * i4) / computeVerticalScrollRange);
        }
        if (c10Var.u) {
            float f2 = computeHorizontalScrollOffset;
            float f3 = i5;
            c10Var.o = (int) ((((f3 / 2.0f) + f2) * f3) / computeHorizontalScrollRange);
            c10Var.n = Math.min(i5, (i5 * i5) / computeHorizontalScrollRange);
        }
        int i6 = c10Var.v;
        if (i6 == 0 || i6 == 1) {
            c10Var.g(1);
        }
    }
}
