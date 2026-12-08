package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class v41 extends w41 implements Iterator {
    public u41 p;
    public boolean q = true;
    public final /* synthetic */ x41 r;

    public v41(x41 x41Var) {
        this.r = x41Var;
    }

    @Override // defpackage.w41
    public final void a(u41 u41Var) {
        u41 u41Var2 = this.p;
        if (u41Var == u41Var2) {
            u41 u41Var3 = u41Var2.s;
            this.p = u41Var3;
            this.q = u41Var3 == null;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.q) {
            return this.r.p != null;
        }
        u41 u41Var = this.p;
        return (u41Var == null || u41Var.r == null) ? false : true;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.q) {
            this.q = false;
            this.p = this.r.p;
        } else {
            u41 u41Var = this.p;
            this.p = u41Var != null ? u41Var.r : null;
        }
        return this.p;
    }
}
