package defpackage;

import java.net.SocketTimeoutException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class pc0 extends ta {
    public final /* synthetic */ qc0 m;

    public pc0(qc0 qc0Var) {
        this.m = qc0Var;
    }

    @Override // defpackage.ta
    public final void j() {
        this.m.e(9);
        jc0 jc0Var = this.m.b;
        synchronized (jc0Var) {
            long j = jc0Var.C;
            long j2 = jc0Var.B;
            if (j < j2) {
                return;
            }
            jc0Var.B = j2 + 1;
            jc0Var.D = System.nanoTime() + 1000000000;
            jc0Var.w.c(new hc0(fo.s(new StringBuilder(), jc0Var.r, " ping"), 0, jc0Var), 0L);
        }
    }

    public final void k() {
        if (i()) {
            throw new SocketTimeoutException("timeout");
        }
    }
}
