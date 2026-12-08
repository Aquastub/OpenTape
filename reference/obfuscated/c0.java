package defpackage;

import java.util.ListIterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class c0 extends b0 implements ListIterator {
    public final /* synthetic */ e0 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0(e0 e0Var, int i) {
        super(e0Var, 0);
        this.s = e0Var;
        int b = e0Var.b();
        if (i < 0 || i > b) {
            t0.s(fo.j("index: ", i, b, ", size: "));
            throw null;
        }
        this.q = i;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.q > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.q;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            te0.p();
            return null;
        }
        int i = this.q - 1;
        this.q = i;
        return this.s.get(i);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.q - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
