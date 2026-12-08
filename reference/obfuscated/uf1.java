package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class uf1 extends t51 implements Runnable {
    public final long t;

    public uf1(long j, sn snVar) {
        super(snVar, snVar.getContext());
        this.t = j;
    }

    @Override // defpackage.pg0
    public final String Q() {
        return super.Q() + "(timeMillis=" + this.t + ')';
    }

    @Override // java.lang.Runnable
    public final void run() {
        ef0.j0(this.r);
        s(new tf1("Timed out waiting for " + this.t + " ms", this));
    }
}
