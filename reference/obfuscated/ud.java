package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ud implements Iterator {
    public int p = 0;
    public final int q;
    public final /* synthetic */ wd r;

    public ud(wd wdVar) {
        this.r = wdVar;
        this.q = wdVar.size();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.p < this.q;
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.p;
        if (i < this.q) {
            this.p = i + 1;
            return Byte.valueOf(this.r.h(i));
        }
        te0.p();
        return null;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}
