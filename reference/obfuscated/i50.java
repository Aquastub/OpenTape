package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class i50 implements t30 {
    public final /* synthetic */ t30 p;
    public final /* synthetic */ cb1 q;
    public final /* synthetic */ t80 r;

    public i50(t30 t30Var, cb1 cb1Var, t80 t80Var) {
        this.p = t30Var;
        this.q = cb1Var;
        this.r = t80Var;
    }

    @Override // defpackage.t30
    public final Object collect(v30 v30Var, rn rnVar) {
        tj tjVar = new tj(new t30[]{this.p, this.q}, j50.p, new w40(this.r, null, 1), v30Var, null);
        w30 w30Var = new w30(rnVar, rnVar.getContext());
        Object h0 = zu0.h0(w30Var, true, w30Var, tjVar);
        ak1 ak1Var = ak1.a;
        vo voVar = vo.p;
        if (h0 != voVar) {
            h0 = ak1Var;
        }
        return h0 == voVar ? h0 : ak1Var;
    }
}
