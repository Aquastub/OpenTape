package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class tb0 implements p91 {
    public final d60 p;
    public boolean q;
    public final /* synthetic */ yb0 r;

    public tb0(yb0 yb0Var) {
        this.r = yb0Var;
        this.p = new d60(yb0Var.d.o());
    }

    @Override // defpackage.p91
    public final void P(long j, bd bdVar) {
        md mdVar = this.r.d;
        if (this.q) {
            t0.o("closed");
        } else {
            if (j == 0) {
                return;
            }
            mdVar.u0(j);
            mdVar.F("\r\n");
            mdVar.P(j, bdVar);
            mdVar.F("\r\n");
        }
    }

    @Override // defpackage.p91, java.lang.AutoCloseable, java.nio.channels.Channel
    public final synchronized void close() {
        if (this.q) {
            return;
        }
        this.q = true;
        this.r.d.F("0\r\n\r\n");
        d60 d60Var = this.p;
        sf1 sf1Var = d60Var.e;
        d60Var.e = sf1.d;
        sf1Var.a();
        sf1Var.b();
        this.r.e = 3;
    }

    @Override // defpackage.p91, java.io.Flushable
    public final synchronized void flush() {
        if (this.q) {
            return;
        }
        this.r.d.flush();
    }

    @Override // defpackage.p91
    public final sf1 o() {
        return this.p;
    }
}
