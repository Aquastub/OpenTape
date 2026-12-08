package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class t41 extends w41 implements Iterator {
    public u41 p;
    public u41 q;

    @Override // defpackage.w41
    public final void a(u41 u41Var) {
        u41 u41Var2 = null;
        if (this.p == u41Var && u41Var == this.q) {
            this.q = null;
            this.p = null;
        }
        u41 u41Var3 = this.p;
        if (u41Var3 == u41Var) {
            this.p = u41Var3.s;
        }
        u41 u41Var4 = this.q;
        if (u41Var4 == u41Var) {
            u41 u41Var5 = this.p;
            if (u41Var4 != u41Var5 && u41Var5 != null) {
                u41Var2 = u41Var4.r;
            }
            this.q = u41Var2;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.q != null;
    }

    @Override // java.util.Iterator
    public final Object next() {
        u41 u41Var = this.q;
        u41 u41Var2 = this.p;
        this.q = (u41Var == u41Var2 || u41Var2 == null) ? null : u41Var.r;
        return u41Var;
    }
}
