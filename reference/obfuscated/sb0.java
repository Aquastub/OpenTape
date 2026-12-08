package defpackage;

import java.io.IOException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class sb0 implements ca1 {
    public final d60 p;
    public boolean q;
    public final /* synthetic */ yb0 r;

    public sb0(yb0 yb0Var) {
        this.r = yb0Var;
        this.p = new d60(yb0Var.c.o());
    }

    public final void g() {
        yb0 yb0Var = this.r;
        int i = yb0Var.e;
        if (i == 6) {
            return;
        }
        if (i != 5) {
            throw new IllegalStateException("state: " + yb0Var.e);
        }
        d60 d60Var = this.p;
        sf1 sf1Var = d60Var.e;
        d60Var.e = sf1.d;
        sf1Var.a();
        sf1Var.b();
        yb0Var.e = 6;
    }

    @Override // defpackage.ca1, defpackage.p91
    public final sf1 o() {
        return this.p;
    }

    @Override // defpackage.ca1
    public long s0(long j, bd bdVar) {
        yb0 yb0Var = this.r;
        bdVar.getClass();
        try {
            return yb0Var.c.s0(j, bdVar);
        } catch (IOException e) {
            yb0Var.b.k();
            this.g();
            throw e;
        }
    }
}
