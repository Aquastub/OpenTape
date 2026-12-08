package defpackage;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class v61 implements Iterator, rn, mi0 {
    public int p;
    public Object q;
    public Iterator r;
    public rn s;

    public final RuntimeException b() {
        int i = this.p;
        if (i == 4) {
            return new NoSuchElementException();
        }
        if (i == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.p);
    }

    public final void d(Object obj, k31 k31Var) {
        this.q = obj;
        this.p = 3;
        this.s = k31Var;
    }

    @Override // defpackage.rn
    public final jo getContext() {
        return vy.p;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        while (true) {
            int i = this.p;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2 || i == 3) {
                        return true;
                    }
                    if (i == 4) {
                        return false;
                    }
                    throw b();
                }
                Iterator it = this.r;
                it.getClass();
                if (it.hasNext()) {
                    this.p = 2;
                    return true;
                }
                this.r = null;
            }
            this.p = 5;
            rn rnVar = this.s;
            rnVar.getClass();
            this.s = null;
            rnVar.resumeWith(ak1.a);
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i = this.p;
        if (i == 0 || i == 1) {
            if (hasNext()) {
                return next();
            }
            te0.p();
            return null;
        }
        if (i == 2) {
            this.p = 1;
            Iterator it = this.r;
            it.getClass();
            return it.next();
        }
        if (i != 3) {
            throw b();
        }
        this.p = 0;
        Object obj = this.q;
        this.q = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // defpackage.rn
    public final void resumeWith(Object obj) {
        kr1.K(obj);
        this.p = 4;
    }
}
