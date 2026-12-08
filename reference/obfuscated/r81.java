package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class r81 extends s0 {
    public long a;
    public tf b;

    @Override // defpackage.s0
    public final boolean a(r0 r0Var) {
        q81 q81Var = (q81) r0Var;
        if (this.a >= 0) {
            return false;
        }
        long j = q81Var.w;
        if (j < q81Var.x) {
            q81Var.x = j;
        }
        this.a = j;
        return true;
    }

    @Override // defpackage.s0
    public final rn[] b(r0 r0Var) {
        long j = this.a;
        this.a = -1L;
        this.b = null;
        return ((q81) r0Var).s(j);
    }
}
