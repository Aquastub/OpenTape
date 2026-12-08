package defpackage;

import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class qk0 extends g0 implements RandomAccess, Serializable {
    public Object[] p;
    public final int q;
    public int r;
    public final qk0 s;
    public final rk0 t;

    public qk0(Object[] objArr, int i, int i2, qk0 qk0Var, rk0 rk0Var) {
        int i3;
        objArr.getClass();
        rk0Var.getClass();
        this.p = objArr;
        this.q = i;
        this.r = i2;
        this.s = qk0Var;
        this.t = rk0Var;
        i3 = ((AbstractList) rk0Var).modCount;
        ((AbstractList) this).modCount = i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        k();
        h();
        int i2 = this.r;
        if (i < 0 || i > i2) {
            t0.s(fo.j("index: ", i, i2, ", size: "));
        } else {
            g(this.q + i, obj);
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        k();
        h();
        int i2 = this.r;
        if (i < 0 || i > i2) {
            t0.s(fo.j("index: ", i, i2, ", size: "));
            return false;
        }
        int size = collection.size();
        f(this.q + i, collection, size);
        return size > 0;
    }

    @Override // defpackage.g0
    public final int b() {
        h();
        return this.r;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        k();
        h();
        m(this.q, this.r);
    }

    @Override // defpackage.g0
    public final Object d(int i) {
        k();
        h();
        int i2 = this.r;
        if (i >= 0 && i < i2) {
            return l(this.q + i);
        }
        t0.s(fo.j("index: ", i, i2, ", size: "));
        return null;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        h();
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.p;
            int i = this.r;
            if (i == list.size()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (ef0.J(objArr[this.q + i2], list.get(i2))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        rk0 rk0Var = this.t;
        qk0 qk0Var = this.s;
        if (qk0Var != null) {
            qk0Var.f(i, collection, i2);
        } else {
            rk0 rk0Var2 = rk0.s;
            rk0Var.f(i, collection, i2);
        }
        this.p = rk0Var.p;
        this.r += i2;
    }

    public final void g(int i, Object obj) {
        ((AbstractList) this).modCount++;
        rk0 rk0Var = this.t;
        qk0 qk0Var = this.s;
        if (qk0Var != null) {
            qk0Var.g(i, obj);
        } else {
            rk0 rk0Var2 = rk0.s;
            rk0Var.g(i, obj);
        }
        this.p = rk0Var.p;
        this.r++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        h();
        int i2 = this.r;
        if (i >= 0 && i < i2) {
            return this.p[this.q + i];
        }
        t0.s(fo.j("index: ", i, i2, ", size: "));
        return null;
    }

    public final void h() {
        int i;
        i = ((AbstractList) this.t).modCount;
        if (i == ((AbstractList) this).modCount) {
            return;
        }
        t0.f();
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        h();
        Object[] objArr = this.p;
        int i = this.r;
        int i2 = 1;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[this.q + i3];
            i2 = (i2 * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        h();
        for (int i = 0; i < this.r; i++) {
            if (ef0.J(this.p[this.q + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        h();
        return this.r == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void k() {
        if (this.t.r) {
            te0.u();
        }
    }

    public final Object l(int i) {
        Object l;
        ((AbstractList) this).modCount++;
        qk0 qk0Var = this.s;
        if (qk0Var != null) {
            l = qk0Var.l(i);
        } else {
            rk0 rk0Var = rk0.s;
            l = this.t.l(i);
        }
        this.r--;
        return l;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        h();
        for (int i = this.r - 1; i >= 0; i--) {
            if (ef0.J(this.p[this.q + i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        h();
        int i2 = this.r;
        if (i >= 0 && i <= i2) {
            return new pk0(this, i);
        }
        t0.s(fo.j("index: ", i, i2, ", size: "));
        return null;
    }

    public final void m(int i, int i2) {
        if (i2 > 0) {
            ((AbstractList) this).modCount++;
        }
        qk0 qk0Var = this.s;
        if (qk0Var != null) {
            qk0Var.m(i, i2);
        } else {
            rk0 rk0Var = rk0.s;
            this.t.m(i, i2);
        }
        this.r -= i2;
    }

    public final int o(int i, int i2, Collection collection, boolean z) {
        int o;
        qk0 qk0Var = this.s;
        if (qk0Var != null) {
            o = qk0Var.o(i, i2, collection, z);
        } else {
            rk0 rk0Var = rk0.s;
            o = this.t.o(i, i2, collection, z);
        }
        if (o > 0) {
            ((AbstractList) this).modCount++;
        }
        this.r -= o;
        return o;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        k();
        h();
        int indexOf = indexOf(obj);
        if (indexOf >= 0) {
            d(indexOf);
        }
        return indexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        k();
        h();
        return o(this.q, this.r, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        k();
        h();
        return o(this.q, this.r, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        k();
        h();
        int i2 = this.r;
        if (i < 0 || i >= i2) {
            t0.s(fo.j("index: ", i, i2, ", size: "));
            return null;
        }
        Object[] objArr = this.p;
        int i3 = this.q;
        Object obj2 = objArr[i3 + i];
        objArr[i3 + i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        us1.l(i, i2, this.r);
        return new qk0(this.p, this.q + i, i2 - i, this, this.t);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        h();
        int length = objArr.length;
        int i = this.r;
        Object[] objArr2 = this.p;
        int i2 = this.q;
        if (length < i) {
            Object[] copyOfRange = Arrays.copyOfRange(objArr2, i2, i + i2, objArr.getClass());
            copyOfRange.getClass();
            return copyOfRange;
        }
        na.c0(0, i2, i + i2, objArr2, objArr);
        int i3 = this.r;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        h();
        return sc.c(this.p, this.q, this.r, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        k();
        h();
        g(this.q + this.r, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        h();
        Object[] objArr = this.p;
        int i = this.r;
        int i2 = this.q;
        int i3 = i + i2;
        objArr.getClass();
        oi1.r(i3, objArr.length);
        Object[] copyOfRange = Arrays.copyOfRange(objArr, i2, i3);
        copyOfRange.getClass();
        return copyOfRange;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        k();
        h();
        int size = collection.size();
        f(this.q + this.r, collection, size);
        return size > 0;
    }
}
