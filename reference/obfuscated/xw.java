package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class xw implements Iterator, mi0 {
    public final /* synthetic */ int p = 1;
    public final Iterator q;
    public int r;

    public xw(yw ywVar, byte b) {
        this.r = ywVar.c;
        this.q = ywVar.b.iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.p;
        Iterator it = this.q;
        switch (i) {
            case 0:
                break;
            case 1:
                return it.hasNext();
            default:
                return this.r > 0 && it.hasNext();
        }
        while (this.r > 0 && it.hasNext()) {
            it.next();
            this.r--;
        }
        return it.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.p;
        Iterator it = this.q;
        switch (i) {
            case 0:
                break;
            case 1:
                int i2 = this.r;
                this.r = i2 + 1;
                if (i2 >= 0) {
                    return new vd0(i2, it.next());
                }
                gj.u0();
                throw null;
            default:
                int i3 = this.r;
                if (i3 != 0) {
                    this.r = i3 - 1;
                    return it.next();
                }
                te0.p();
                return null;
        }
        while (this.r > 0 && it.hasNext()) {
            it.next();
            this.r--;
        }
        return it.next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.p) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public xw(Iterator it) {
        it.getClass();
        this.q = it;
    }

    public xw(yw ywVar) {
        this.q = ywVar.b.iterator();
        this.r = ywVar.c;
    }
}
