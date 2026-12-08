package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class wj1 extends lo {
    public static final /* synthetic */ int q = 0;

    static {
        new wj1();
    }

    @Override // defpackage.lo
    public final void G(jo joVar, Runnable runnable) {
        is1 is1Var = (is1) joVar.get(is1.q);
        if (is1Var != null) {
            is1Var.p = true;
        } else {
            b20.h("Dispatchers.Unconfined.dispatch function can only be used by the yield function. If you wrap Unconfined dispatcher in your code, make sure you properly delegate isDispatchNeeded and dispatch calls.");
        }
    }

    @Override // defpackage.lo
    public final String toString() {
        return "Dispatchers.Unconfined";
    }
}
