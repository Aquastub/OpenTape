package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class oh1 extends nh1 {
    public final /* synthetic */ ja a;
    public final /* synthetic */ ph1 b;

    public oh1(ph1 ph1Var, ja jaVar) {
        this.b = ph1Var;
        this.a = jaVar;
    }

    @Override // defpackage.lh1
    public final void c(mh1 mh1Var) {
        ((ArrayList) this.a.get(this.b.q)).remove(mh1Var);
        mh1Var.z(this);
    }
}
