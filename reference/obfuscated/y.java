package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class y implements Iterator, mi0 {
    public int p;
    public Object q;

    public abstract void a();

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.p;
        if (i == 0) {
            this.p = 3;
            a();
            return this.p == 1;
        }
        if (i == 1) {
            return true;
        }
        if (i == 2) {
            return false;
        }
        t0.k("hasNext called when the iterator is in the FAILED state.");
        return false;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.p;
        if (i == 1) {
            this.p = 0;
            return this.q;
        }
        if (i != 2) {
            this.p = 3;
            a();
            if (this.p == 1) {
                this.p = 0;
                return this.q;
            }
        }
        te0.p();
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
