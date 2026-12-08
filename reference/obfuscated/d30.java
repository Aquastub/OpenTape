package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class d30 implements Iterator, mi0 {
    public final Iterator p;
    public int q = -1;
    public Object r;
    public final /* synthetic */ e30 s;

    public d30(e30 e30Var) {
        this.s = e30Var;
        this.p = e30Var.b.iterator();
    }

    public final void a() {
        Object next;
        do {
            Iterator it = this.p;
            if (!it.hasNext()) {
                this.q = 0;
                return;
            }
            next = it.next();
        } while (!((Boolean) this.s.c.invoke(next)).booleanValue());
        this.r = next;
        this.q = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.q == -1) {
            a();
        }
        return this.q == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.q == -1) {
            a();
        }
        if (this.q == 0) {
            te0.p();
            return null;
        }
        Object obj = this.r;
        this.r = null;
        this.q = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
