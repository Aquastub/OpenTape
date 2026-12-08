package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class we0 implements Iterator, mi0 {
    public final int p;
    public final int q;
    public boolean r;
    public int s;

    public we0(int i, int i2, int i3) {
        this.p = i3;
        this.q = i2;
        boolean z = false;
        if (i3 <= 0 ? i >= i2 : i <= i2) {
            z = true;
        }
        this.r = z;
        this.s = z ? i : i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.r;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(nextInt());
    }

    public final int nextInt() {
        int i = this.s;
        if (i != this.q) {
            this.s = this.p + i;
            return i;
        }
        if (this.r) {
            this.r = false;
            return i;
        }
        te0.p();
        return 0;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
