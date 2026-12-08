package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class fa implements Iterator, mi0 {
    public int p;
    public int q;
    public boolean r;
    public final /* synthetic */ int s;
    public final /* synthetic */ Object t;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public fa(ja jaVar, int i) {
        this(jaVar.r);
        this.s = i;
        switch (i) {
            case 1:
                this.t = jaVar;
                this(jaVar.r);
                break;
            default:
                this.t = jaVar;
                break;
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.q < this.p;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object f;
        if (!hasNext()) {
            te0.p();
            return null;
        }
        int i = this.q;
        int i2 = this.s;
        Object obj = this.t;
        switch (i2) {
            case 0:
                f = ((ja) obj).f(i);
                break;
            case 1:
                f = ((ja) obj).i(i);
                break;
            default:
                f = ((ma) obj).q[i];
                break;
        }
        this.q++;
        this.r = true;
        return f;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.r) {
            t0.o("Call next() before removing an element.");
            return;
        }
        int i = this.q - 1;
        this.q = i;
        int i2 = this.s;
        Object obj = this.t;
        switch (i2) {
            case 0:
                ((ja) obj).g(i);
                break;
            case 1:
                ((ja) obj).g(i);
                break;
            default:
                ((ma) obj).b(i);
                break;
        }
        this.p--;
        this.r = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public fa(ma maVar) {
        this(maVar.r);
        this.s = 2;
        this.t = maVar;
    }

    public fa(int i) {
        this.p = i;
    }
}
