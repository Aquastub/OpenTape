package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class fm0 implements Iterator, mi0 {
    public final long p;
    public final long q;
    public boolean r;
    public long s;

    public fm0(long j, long j2, long j3) {
        this.p = j3;
        this.q = j2;
        boolean z = false;
        if (j3 <= 0 ? j >= j2 : j <= j2) {
            z = true;
        }
        this.r = z;
        this.s = z ? j : j2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.r;
    }

    @Override // java.util.Iterator
    public final Object next() {
        long j = this.s;
        if (j != this.q) {
            this.s = this.p + j;
        } else {
            if (!this.r) {
                te0.p();
                return null;
            }
            this.r = false;
        }
        return Long.valueOf(j);
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
