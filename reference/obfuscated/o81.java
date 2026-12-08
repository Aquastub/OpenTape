package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class o81 implements gw {
    public final q81 p;
    public final long q;
    public final Object r;
    public final tf s;

    public o81(q81 q81Var, long j, Object obj, tf tfVar) {
        this.p = q81Var;
        this.q = j;
        this.r = obj;
        this.s = tfVar;
    }

    @Override // defpackage.gw
    public final void e() {
        q81 q81Var = this.p;
        synchronized (q81Var) {
            if (this.q < q81Var.m()) {
                return;
            }
            Object[] objArr = q81Var.v;
            objArr.getClass();
            long j = this.q;
            if (objArr[((int) j) & (objArr.length - 1)] != this) {
                return;
            }
            oi1.c(objArr, j, oi1.d);
            q81Var.h();
        }
    }
}
