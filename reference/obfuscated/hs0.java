package defpackage;

import android.view.View;
import androidx.recyclerview.widget.g;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class hs0 implements ue1 {
    public int p;
    public int q;

    public hs0(int i, ss ssVar) {
        us1.Q(ssVar, "dayOfWeek");
        this.p = i;
        this.q = ssVar.g();
    }

    public void a(g gVar) {
        View view = gVar.itemView;
        this.p = view.getLeft();
        this.q = view.getTop();
        view.getRight();
        view.getBottom();
    }

    @Override // defpackage.ue1
    public se1 e(se1 se1Var) {
        int i = this.q;
        int l = se1Var.l(vh.DAY_OF_WEEK);
        int i2 = this.p;
        if (i2 < 2 && l == i) {
            return se1Var;
        }
        if ((i2 & 1) == 0) {
            return se1Var.s(l - i >= 0 ? 7 - r1 : -r1, yh.DAYS);
        }
        return se1Var.d(i - l >= 0 ? 7 - r0 : -r0, yh.DAYS);
    }
}
