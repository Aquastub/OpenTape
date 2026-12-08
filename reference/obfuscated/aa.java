package defpackage;

import com.google.protobuf.DescriptorProtos;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class aa extends g0 {
    public static final Object[] s = new Object[0];
    public int p;
    public Object[] q = s;
    public int r;

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i, Object obj) {
        int i2;
        int i3 = this.r;
        if (i < 0 || i > i3) {
            t0.s(fo.j("index: ", i, i3, ", size: "));
            return;
        }
        if (i == i3) {
            addLast(obj);
            return;
        }
        if (i == 0) {
            addFirst(obj);
            return;
        }
        m();
        f(this.r + 1);
        int l = l(this.p + i);
        int i4 = this.r;
        if (i < ((i4 + 1) >> 1)) {
            if (l == 0) {
                Object[] objArr = this.q;
                objArr.getClass();
                i2 = objArr.length - 1;
            } else {
                i2 = l - 1;
            }
            int i5 = this.p;
            if (i5 == 0) {
                Object[] objArr2 = this.q;
                objArr2.getClass();
                i5 = objArr2.length;
            }
            int i6 = i5 - 1;
            int i7 = this.p;
            Object[] objArr3 = this.q;
            if (i2 >= i7) {
                objArr3[i6] = objArr3[i7];
                na.c0(i7, i7 + 1, i2 + 1, objArr3, objArr3);
            } else {
                na.c0(i7 - 1, i7, objArr3.length, objArr3, objArr3);
                Object[] objArr4 = this.q;
                objArr4[objArr4.length - 1] = objArr4[0];
                na.c0(0, 1, i2 + 1, objArr4, objArr4);
            }
            this.q[i2] = obj;
            this.p = i6;
        } else {
            int l2 = l(i4 + this.p);
            Object[] objArr5 = this.q;
            if (l < l2) {
                na.c0(l + 1, l, l2, objArr5, objArr5);
            } else {
                na.c0(1, 0, l2, objArr5, objArr5);
                Object[] objArr6 = this.q;
                objArr6[0] = objArr6[objArr6.length - 1];
                na.c0(l + 1, l, objArr6.length - 1, objArr6, objArr6);
            }
            this.q[l] = obj;
        }
        this.r++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        collection.getClass();
        int i2 = this.r;
        if (i < 0 || i > i2) {
            t0.s(fo.j("index: ", i, i2, ", size: "));
            return false;
        }
        if (collection.isEmpty()) {
            return false;
        }
        if (i == this.r) {
            return addAll(collection);
        }
        m();
        f(collection.size() + this.r);
        int l = l(this.r + this.p);
        int l2 = l(this.p + i);
        int size = collection.size();
        if (i >= ((this.r + 1) >> 1)) {
            int i3 = l2 + size;
            Object[] objArr = this.q;
            if (l2 < l) {
                int i4 = size + l;
                if (i4 <= objArr.length) {
                    na.c0(i3, l2, l, objArr, objArr);
                } else if (i3 >= objArr.length) {
                    na.c0(i3 - objArr.length, l2, l, objArr, objArr);
                } else {
                    int length = l - (i4 - objArr.length);
                    na.c0(0, length, l, objArr, objArr);
                    Object[] objArr2 = this.q;
                    na.c0(i3, l2, length, objArr2, objArr2);
                }
            } else {
                na.c0(size, 0, l, objArr, objArr);
                Object[] objArr3 = this.q;
                if (i3 >= objArr3.length) {
                    na.c0(i3 - objArr3.length, l2, objArr3.length, objArr3, objArr3);
                } else {
                    na.c0(0, objArr3.length - size, objArr3.length, objArr3, objArr3);
                    Object[] objArr4 = this.q;
                    na.c0(i3, l2, objArr4.length - size, objArr4, objArr4);
                }
            }
            e(l2, collection);
            return true;
        }
        int i5 = this.p;
        int i6 = i5 - size;
        Object[] objArr5 = this.q;
        if (l2 < i5) {
            na.c0(i6, i5, objArr5.length, objArr5, objArr5);
            Object[] objArr6 = this.q;
            if (size >= l2) {
                na.c0(objArr6.length - size, 0, l2, objArr6, objArr6);
            } else {
                na.c0(objArr6.length - size, 0, size, objArr6, objArr6);
                Object[] objArr7 = this.q;
                na.c0(0, size, l2, objArr7, objArr7);
            }
        } else if (i6 >= 0) {
            na.c0(i6, i5, l2, objArr5, objArr5);
        } else {
            i6 += objArr5.length;
            int i7 = l2 - i5;
            int length2 = objArr5.length - i6;
            if (length2 >= i7) {
                na.c0(i6, i5, l2, objArr5, objArr5);
            } else {
                na.c0(i6, i5, i5 + length2, objArr5, objArr5);
                Object[] objArr8 = this.q;
                na.c0(0, this.p + length2, l2, objArr8, objArr8);
            }
        }
        this.p = i6;
        e(h(l2 - size), collection);
        return true;
    }

    public final void addFirst(Object obj) {
        m();
        f(this.r + 1);
        int i = this.p;
        if (i == 0) {
            Object[] objArr = this.q;
            objArr.getClass();
            i = objArr.length;
        }
        int i2 = i - 1;
        this.p = i2;
        this.q[i2] = obj;
        this.r++;
    }

    public final void addLast(Object obj) {
        m();
        f(b() + 1);
        this.q[l(b() + this.p)] = obj;
        this.r = b() + 1;
    }

    @Override // defpackage.g0
    public final int b() {
        return this.r;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            m();
            k(this.p, l(b() + this.p));
        }
        this.p = 0;
        this.r = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // defpackage.g0
    public final Object d(int i) {
        int i2 = this.r;
        if (i < 0 || i >= i2) {
            t0.s(fo.j("index: ", i, i2, ", size: "));
            return null;
        }
        if (i == b() - 1) {
            return removeLast();
        }
        if (i == 0) {
            return removeFirst();
        }
        m();
        int l = l(this.p + i);
        Object[] objArr = this.q;
        Object obj = objArr[l];
        int i3 = this.r >> 1;
        int i4 = this.p;
        if (i < i3) {
            if (l >= i4) {
                na.c0(i4 + 1, i4, l, objArr, objArr);
            } else {
                na.c0(1, 0, l, objArr, objArr);
                Object[] objArr2 = this.q;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i5 = this.p;
                na.c0(i5 + 1, i5, objArr2.length - 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.q;
            int i6 = this.p;
            objArr3[i6] = null;
            this.p = g(i6);
        } else {
            int l2 = l((b() - 1) + i4);
            Object[] objArr4 = this.q;
            if (l <= l2) {
                na.c0(l, l + 1, l2 + 1, objArr4, objArr4);
            } else {
                na.c0(l, l + 1, objArr4.length, objArr4, objArr4);
                Object[] objArr5 = this.q;
                objArr5[objArr5.length - 1] = objArr5[0];
                na.c0(0, 1, l2 + 1, objArr5, objArr5);
            }
            this.q[l2] = null;
        }
        this.r--;
        return obj;
    }

    public final void e(int i, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.q.length;
        while (i < length && it.hasNext()) {
            this.q[i] = it.next();
            i++;
        }
        int i2 = this.p;
        for (int i3 = 0; i3 < i2 && it.hasNext(); i3++) {
            this.q[i3] = it.next();
        }
        this.r = collection.size() + this.r;
    }

    public final void f(int i) {
        if (i < 0) {
            t0.o("Deque is too big.");
            return;
        }
        Object[] objArr = this.q;
        if (i <= objArr.length) {
            return;
        }
        if (objArr == s) {
            if (i < 10) {
                i = 10;
            }
            this.q = new Object[i];
            return;
        }
        int length = objArr.length;
        int i2 = length + (length >> 1);
        if (i2 - i < 0) {
            i2 = i;
        }
        if (i2 - 2147483639 > 0) {
            i2 = i > 2147483639 ? DescriptorProtos.Edition.EDITION_MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i2];
        na.c0(0, this.p, objArr.length, objArr, objArr2);
        Object[] objArr3 = this.q;
        int length2 = objArr3.length;
        int i3 = this.p;
        na.c0(length2 - i3, 0, i3, objArr3, objArr2);
        this.p = 0;
        this.q = objArr2;
    }

    public final int g(int i) {
        this.q.getClass();
        if (i == r0.length - 1) {
            return 0;
        }
        return i + 1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i) {
        int b = b();
        if (i >= 0 && i < b) {
            return this.q[l(this.p + i)];
        }
        t0.s(fo.j("index: ", i, b, ", size: "));
        return null;
    }

    public final int h(int i) {
        return i < 0 ? i + this.q.length : i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i;
        int l = l(b() + this.p);
        int i2 = this.p;
        if (i2 < l) {
            while (i2 < l) {
                if (ef0.J(obj, this.q[i2])) {
                    i = this.p;
                } else {
                    i2++;
                }
            }
            return -1;
        }
        if (i2 < l) {
            return -1;
        }
        int length = this.q.length;
        while (true) {
            if (i2 >= length) {
                for (int i3 = 0; i3 < l; i3++) {
                    if (ef0.J(obj, this.q[i3])) {
                        i2 = i3 + this.q.length;
                        i = this.p;
                    }
                }
                return -1;
            }
            if (ef0.J(obj, this.q[i2])) {
                i = this.p;
                break;
            }
            i2++;
        }
        return i2 - i;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return b() == 0;
    }

    public final void k(int i, int i2) {
        Object[] objArr = this.q;
        if (i < i2) {
            na.f0(objArr, null, i, i2);
        } else {
            na.f0(objArr, null, i, objArr.length);
            na.f0(this.q, null, 0, i2);
        }
    }

    public final int l(int i) {
        Object[] objArr = this.q;
        return i >= objArr.length ? i - objArr.length : i;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i;
        int l = l(this.r + this.p);
        int i2 = this.p;
        if (i2 < l) {
            length = l - 1;
            if (i2 <= length) {
                while (!ef0.J(obj, this.q[length])) {
                    if (length != i2) {
                        length--;
                    }
                }
                i = this.p;
                return length - i;
            }
            return -1;
        }
        if (i2 > l) {
            while (true) {
                l--;
                Object[] objArr = this.q;
                if (-1 >= l) {
                    objArr.getClass();
                    length = objArr.length - 1;
                    int i3 = this.p;
                    if (i3 <= length) {
                        while (!ef0.J(obj, this.q[length])) {
                            if (length != i3) {
                                length--;
                            }
                        }
                        i = this.p;
                    }
                } else if (ef0.J(obj, objArr[l])) {
                    length = l + this.q.length;
                    i = this.p;
                    break;
                }
            }
        }
        return -1;
    }

    public final void m() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf == -1) {
            return false;
        }
        d(indexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int l;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.q.length != 0) {
            int l2 = l(b() + this.p);
            int i = this.p;
            if (i < l2) {
                l = i;
                while (true) {
                    objArr = this.q;
                    if (i >= l2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        z = true;
                    } else {
                        this.q[l] = obj;
                        l++;
                    }
                    i++;
                }
                na.f0(objArr, null, l, l2);
            } else {
                int length = this.q.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.q;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        z2 = true;
                    } else {
                        this.q[i2] = obj2;
                        i2++;
                    }
                    i++;
                }
                l = l(i2);
                for (int i3 = 0; i3 < l2; i3++) {
                    Object[] objArr3 = this.q;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        z2 = true;
                    } else {
                        this.q[l] = obj3;
                        l = g(l);
                    }
                }
                z = z2;
            }
            if (z) {
                m();
                this.r = h(l - this.p);
            }
        }
        return z;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            w31.k("ArrayDeque is empty.");
            return null;
        }
        m();
        Object[] objArr = this.q;
        int i = this.p;
        Object obj = objArr[i];
        objArr[i] = null;
        this.p = g(i);
        this.r = b() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            w31.k("ArrayDeque is empty.");
            return null;
        }
        m();
        int l = l((size() - 1) + this.p);
        Object[] objArr = this.q;
        Object obj = objArr[l];
        objArr[l] = null;
        this.r = b() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i, int i2) {
        us1.l(i, i2, this.r);
        int i3 = i2 - i;
        if (i3 == 0) {
            return;
        }
        if (i3 == this.r) {
            clear();
            return;
        }
        if (i3 == 1) {
            d(i);
            return;
        }
        m();
        int i4 = this.r - i2;
        int i5 = this.p;
        if (i < i4) {
            int l = l((i - 1) + i5);
            int l2 = l(this.p + (i2 - 1));
            while (i > 0) {
                int i6 = l + 1;
                int min = Math.min(i, Math.min(i6, l2 + 1));
                Object[] objArr = this.q;
                int i7 = l2 - min;
                int i8 = l - min;
                na.c0(i7 + 1, i8 + 1, i6, objArr, objArr);
                l = h(i8);
                l2 = h(i7);
                i -= min;
            }
            int l3 = l(this.p + i3);
            k(this.p, l3);
            this.p = l3;
        } else {
            int l4 = l(i5 + i2);
            int l5 = l(this.p + i);
            int i9 = this.r;
            while (true) {
                i9 -= i2;
                if (i9 <= 0) {
                    break;
                }
                Object[] objArr2 = this.q;
                i2 = Math.min(i9, Math.min(objArr2.length - l4, objArr2.length - l5));
                Object[] objArr3 = this.q;
                int i10 = l4 + i2;
                na.c0(l5, l4, i10, objArr3, objArr3);
                l4 = l(i10);
                l5 = l(l5 + i2);
            }
            int l6 = l(this.r + this.p);
            k(h(l6 - i3), l6);
        }
        this.r -= i3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int l;
        Object[] objArr;
        collection.getClass();
        boolean z = false;
        z = false;
        z = false;
        if (!isEmpty() && this.q.length != 0) {
            int l2 = l(b() + this.p);
            int i = this.p;
            if (i < l2) {
                l = i;
                while (true) {
                    objArr = this.q;
                    if (i >= l2) {
                        break;
                    }
                    Object obj = objArr[i];
                    if (collection.contains(obj)) {
                        this.q[l] = obj;
                        l++;
                    } else {
                        z = true;
                    }
                    i++;
                }
                na.f0(objArr, null, l, l2);
            } else {
                int length = this.q.length;
                boolean z2 = false;
                int i2 = i;
                while (i < length) {
                    Object[] objArr2 = this.q;
                    Object obj2 = objArr2[i];
                    objArr2[i] = null;
                    if (collection.contains(obj2)) {
                        this.q[i2] = obj2;
                        i2++;
                    } else {
                        z2 = true;
                    }
                    i++;
                }
                l = l(i2);
                for (int i3 = 0; i3 < l2; i3++) {
                    Object[] objArr3 = this.q;
                    Object obj3 = objArr3[i3];
                    objArr3[i3] = null;
                    if (collection.contains(obj3)) {
                        this.q[l] = obj3;
                        l = g(l);
                    } else {
                        z2 = true;
                    }
                }
                z = z2;
            }
            if (z) {
                m();
                this.r = h(l - this.p);
            }
        }
        return z;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i, Object obj) {
        int b = b();
        if (i < 0 || i >= b) {
            t0.s(fo.j("index: ", i, b, ", size: "));
            return null;
        }
        int l = l(this.p + i);
        Object[] objArr = this.q;
        Object obj2 = objArr[l];
        objArr[l] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int length = objArr.length;
        int i = this.r;
        if (length < i) {
            Object newInstance = Array.newInstance(objArr.getClass().getComponentType(), i);
            newInstance.getClass();
            objArr = (Object[]) newInstance;
        }
        int l = l(this.r + this.p);
        int i2 = this.p;
        if (i2 < l) {
            na.e0(i2, l, 2, this.q, objArr);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.q;
            na.c0(0, this.p, objArr2.length, objArr2, objArr);
            Object[] objArr3 = this.q;
            na.c0(objArr3.length - this.p, 0, l, objArr3, objArr);
        }
        int i3 = this.r;
        if (i3 < objArr.length) {
            objArr[i3] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[b()]);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        collection.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        m();
        f(collection.size() + b());
        e(l(b() + this.p), collection);
        return true;
    }
}
