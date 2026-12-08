package defpackage;

import java.util.AbstractList;
import java.util.ListIterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class pk0 implements ListIterator, mi0 {
    public int q;
    public int s;
    public final g0 t;
    public final /* synthetic */ int p = 0;
    public int r = -1;

    public pk0(rk0 rk0Var, int i) {
        int i2;
        this.t = rk0Var;
        this.q = i;
        i2 = ((AbstractList) rk0Var).modCount;
        this.s = i2;
    }

    public void a() {
        int i;
        i = ((AbstractList) ((qk0) this.t).t).modCount;
        if (i == this.s) {
            return;
        }
        t0.f();
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        int i;
        int i2;
        int i3 = this.p;
        g0 g0Var = this.t;
        switch (i3) {
            case 0:
                a();
                qk0 qk0Var = (qk0) g0Var;
                int i4 = this.q;
                this.q = i4 + 1;
                qk0Var.add(i4, obj);
                this.r = -1;
                i = ((AbstractList) qk0Var).modCount;
                this.s = i;
                break;
            default:
                b();
                rk0 rk0Var = (rk0) g0Var;
                int i5 = this.q;
                this.q = i5 + 1;
                rk0Var.add(i5, obj);
                this.r = -1;
                i2 = ((AbstractList) rk0Var).modCount;
                this.s = i2;
                break;
        }
    }

    public void b() {
        int i;
        i = ((AbstractList) ((rk0) this.t)).modCount;
        if (i == this.s) {
            return;
        }
        t0.f();
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        int i = this.p;
        g0 g0Var = this.t;
        switch (i) {
            case 0:
                if (this.q < ((qk0) g0Var).r) {
                    break;
                }
                break;
            default:
                if (this.q < ((rk0) g0Var).q) {
                    break;
                }
                break;
        }
        return true;
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.p) {
            case 0:
                if (this.q > 0) {
                }
                break;
            default:
                if (this.q > 0) {
                }
                break;
        }
        return false;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i = this.p;
        g0 g0Var = this.t;
        switch (i) {
            case 0:
                a();
                int i2 = this.q;
                qk0 qk0Var = (qk0) g0Var;
                if (i2 >= qk0Var.r) {
                    te0.p();
                    break;
                } else {
                    this.q = i2 + 1;
                    this.r = i2;
                    break;
                }
            default:
                b();
                int i3 = this.q;
                rk0 rk0Var = (rk0) g0Var;
                if (i3 >= rk0Var.q) {
                    te0.p();
                    break;
                } else {
                    this.q = i3 + 1;
                    this.r = i3;
                    break;
                }
        }
        return null;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.p) {
        }
        return this.q;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        int i = this.p;
        g0 g0Var = this.t;
        switch (i) {
            case 0:
                a();
                int i2 = this.q;
                if (i2 <= 0) {
                    te0.p();
                    break;
                } else {
                    int i3 = i2 - 1;
                    this.q = i3;
                    this.r = i3;
                    qk0 qk0Var = (qk0) g0Var;
                    break;
                }
            default:
                b();
                int i4 = this.q;
                if (i4 <= 0) {
                    te0.p();
                    break;
                } else {
                    int i5 = i4 - 1;
                    this.q = i5;
                    this.r = i5;
                    break;
                }
        }
        return null;
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        int i;
        switch (this.p) {
            case 0:
                i = this.q;
                break;
            default:
                i = this.q;
                break;
        }
        return i - 1;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i;
        int i2;
        int i3 = this.p;
        g0 g0Var = this.t;
        switch (i3) {
            case 0:
                qk0 qk0Var = (qk0) g0Var;
                a();
                int i4 = this.r;
                if (i4 == -1) {
                    t0.o("Call next() or previous() before removing element from the iterator.");
                    break;
                } else {
                    qk0Var.d(i4);
                    this.q = this.r;
                    this.r = -1;
                    i = ((AbstractList) qk0Var).modCount;
                    this.s = i;
                    break;
                }
            default:
                rk0 rk0Var = (rk0) g0Var;
                b();
                int i5 = this.r;
                if (i5 == -1) {
                    t0.o("Call next() or previous() before removing element from the iterator.");
                    break;
                } else {
                    rk0Var.d(i5);
                    this.q = this.r;
                    this.r = -1;
                    i2 = ((AbstractList) rk0Var).modCount;
                    this.s = i2;
                    break;
                }
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        int i = this.p;
        g0 g0Var = this.t;
        switch (i) {
            case 0:
                a();
                int i2 = this.r;
                if (i2 == -1) {
                    t0.o("Call next() or previous() before replacing element from the iterator.");
                    break;
                } else {
                    ((qk0) g0Var).set(i2, obj);
                    break;
                }
            default:
                b();
                int i3 = this.r;
                if (i3 == -1) {
                    t0.o("Call next() or previous() before replacing element from the iterator.");
                    break;
                } else {
                    ((rk0) g0Var).set(i3, obj);
                    break;
                }
        }
    }

    public pk0(qk0 qk0Var, int i) {
        int i2;
        this.t = qk0Var;
        this.q = i;
        i2 = ((AbstractList) qk0Var).modCount;
        this.s = i2;
    }
}
