package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ik1 extends lo {
    public static final ik1 q = new ik1();

    @Override // defpackage.lo
    public final void G(jo joVar, Runnable runnable) {
        au.r.q.i(runnable, true, false);
    }

    @Override // defpackage.lo
    public final void L(jo joVar, Runnable runnable) {
        au.r.q.i(runnable, true, true);
    }

    @Override // defpackage.lo
    public final lo T(int i) {
        fu1.f(i);
        return i >= me1.d ? this : super.T(i);
    }

    @Override // defpackage.lo
    public final String toString() {
        return "Dispatchers.IO";
    }
}
