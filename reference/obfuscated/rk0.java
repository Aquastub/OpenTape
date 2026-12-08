package defpackage;

import com.google.protobuf.DescriptorProtos;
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
public final class rk0 extends g0 implements RandomAccess, Serializable {
    public static final rk0 s;
    public Object[] p;
    public int q;
    public boolean r;

    static {
        rk0 rk0Var = new rk0(0);
        rk0Var.r = true;
        s = rk0Var;
    }

    public rk0(int i) {
        if (i >= 0) {
            this.p = new Object[i];
        } else {
            t0.k("capacity must be non-negative.");
            throw null;
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        h();
        int i2 = this.q;
        if (i < 0 || i > i2) {
            t0.s(fo.j("index: ", i, i2, ", size: "));
            return;
        }
        ((AbstractList) this).modCount++;
        k(i, 1);
        this.p[i] = obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        h();
        int i2 = this.q;
        if (i < 0 || i > i2) {
            t0.s(fo.j("index: ", i, i2, ", size: "));
            return false;
        }
        int size = collection.size();
        f(i, collection, size);
        return size > 0;
    }

    @Override // defpackage.g0
    public final int b() {
        return this.q;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        h();
        m(0, this.q);
    }

    @Override // defpackage.g0
    public final Object d(int i) {
        h();
        int i2 = this.q;
        if (i >= 0 && i < i2) {
            return l(i);
        }
        t0.s(fo.j("index: ", i, i2, ", size: "));
        return null;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof List) {
            List list = (List) obj;
            Object[] objArr = this.p;
            int i = this.q;
            if (i == list.size()) {
                for (int i2 = 0; i2 < i; i2++) {
                    if (ef0.J(objArr[i2], list.get(i2))) {
                    }
                }
                return true;
            }
        }
        return false;
    }

    public final void f(int i, Collection collection, int i2) {
        ((AbstractList) this).modCount++;
        k(i, i2);
        Iterator it = collection.iterator();
        for (int i3 = 0; i3 < i2; i3++) {
            this.p[i + i3] = it.next();
        }
    }

    public final void g(int i, Object obj) {
        ((AbstractList) this).modCount++;
        k(i, 1);
        this.p[i] = obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int i2 = this.q;
        if (i >= 0 && i < i2) {
            return this.p[i];
        }
        t0.s(fo.j("index: ", i, i2, ", size: "));
        return null;
    }

    public final void h() {
        if (this.r) {
            te0.u();
        }
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        Object[] objArr = this.p;
        int i = this.q;
        int i2 = 1;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            i2 = (i2 * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return i2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        for (int i = 0; i < this.q; i++) {
            if (ef0.J(this.p[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return this.q == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final void k(int i, int i2) {
        int i3 = this.q + i2;
        if (i3 < 0) {
            throw new OutOfMemoryError();
        }
        Object[] objArr = this.p;
        if (i3 > objArr.length) {
            int length = objArr.length;
            int i4 = length + (length >> 1);
            if (i4 - i3 < 0) {
                i4 = i3;
            }
            if (i4 - 2147483639 > 0) {
                i4 = i3 > 2147483639 ? DescriptorProtos.Edition.EDITION_MAX_VALUE : 2147483639;
            }
            this.p = Arrays.copyOf(objArr, i4);
        }
        Object[] objArr2 = this.p;
        na.c0(i + i2, i, this.q, objArr2, objArr2);
        this.q += i2;
    }

    public final Object l(int i) {
        ((AbstractList) this).modCount++;
        Object[] objArr = this.p;
        Object obj = objArr[i];
        na.c0(i, i + 1, this.q, objArr, objArr);
        Object[] objArr2 = this.p;
        int i2 = this.q - 1;
        objArr2.getClass();
        objArr2[i2] = null;
        this.q--;
        return obj;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        for (int i = this.q - 1; i >= 0; i--) {
            if (ef0.J(this.p[i], obj)) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        int i2 = this.q;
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
        Object[] objArr = this.p;
        na.c0(i, i + i2, this.q, objArr, objArr);
        Object[] objArr2 = this.p;
        int i3 = this.q;
        sc.U(objArr2, i3 - i2, i3);
        this.q -= i2;
    }

    public final int o(int i, int i2, Collection collection, boolean z) {
        Object[] objArr;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            objArr = this.p;
            if (i3 >= i2) {
                break;
            }
            int i5 = i + i3;
            if (collection.contains(objArr[i5]) == z) {
                Object[] objArr2 = this.p;
                i3++;
                objArr2[i4 + i] = objArr2[i5];
                i4++;
            } else {
                i3++;
            }
        }
        int i6 = i2 - i4;
        na.c0(i + i4, i2 + i, this.q, objArr, objArr);
        Object[] objArr3 = this.p;
        int i7 = this.q;
        sc.U(objArr3, i7 - i6, i7);
        if (i6 > 0) {
            ((AbstractList) this).modCount++;
        }
        this.q -= i6;
        return i6;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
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
        h();
        return o(0, this.q, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        h();
        return o(0, this.q, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        h();
        int i2 = this.q;
        if (i < 0 || i >= i2) {
            t0.s(fo.j("index: ", i, i2, ", size: "));
            return null;
        }
        Object[] objArr = this.p;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i, int i2) {
        us1.l(i, i2, this.q);
        return new qk0(this.p, i, i2 - i, null, this);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        int i = this.q;
        Object[] objArr2 = this.p;
        if (length < i) {
            Object[] copyOfRange = Arrays.copyOfRange(objArr2, 0, i, objArr.getClass());
            copyOfRange.getClass();
            return copyOfRange;
        }
        na.c0(0, 0, i, objArr2, objArr);
        int i2 = this.q;
        if (i2 < objArr.length) {
            objArr[i2] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        return sc.c(this.p, 0, this.q, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        h();
        int i = this.q;
        ((AbstractList) this).modCount++;
        k(i, 1);
        this.p[i] = obj;
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        Object[] objArr = this.p;
        int i = this.q;
        objArr.getClass();
        oi1.r(i, objArr.length);
        Object[] copyOfRange = Arrays.copyOfRange(objArr, 0, i);
        copyOfRange.getClass();
        return copyOfRange;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        h();
        int size = collection.size();
        f(this.q, collection, size);
        return size > 0;
    }
}
