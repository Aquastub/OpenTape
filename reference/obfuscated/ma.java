package defpackage;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ma implements Collection, Set, mi0 {
    public int[] p;
    public Object[] q;
    public int r;

    public ma(int i) {
        this.p = xc.b;
        this.q = xc.c;
        if (i > 0) {
            this.p = new int[i];
            this.q = new Object[i];
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i;
        int T;
        int i2 = this.r;
        if (obj == null) {
            T = zu0.T(this, null, 0);
            i = 0;
        } else {
            int hashCode = obj.hashCode();
            i = hashCode;
            T = zu0.T(this, obj, hashCode);
        }
        if (T >= 0) {
            return false;
        }
        int i3 = ~T;
        int[] iArr = this.p;
        if (i2 >= iArr.length) {
            int i4 = 8;
            if (i2 >= 8) {
                i4 = (i2 >> 1) + i2;
            } else if (i2 < 4) {
                i4 = 4;
            }
            Object[] objArr = this.q;
            int[] iArr2 = new int[i4];
            this.p = iArr2;
            this.q = new Object[i4];
            if (i2 != this.r) {
                t0.f();
                return false;
            }
            if (iArr2.length != 0) {
                na.b0(0, 0, iArr.length, iArr, iArr2);
                na.e0(0, objArr.length, 6, objArr, this.q);
            }
        }
        if (i3 < i2) {
            int[] iArr3 = this.p;
            int i5 = i3 + 1;
            na.b0(i5, i3, i2, iArr3, iArr3);
            Object[] objArr2 = this.q;
            na.c0(i5, i3, i2, objArr2, objArr2);
        }
        int i6 = this.r;
        if (i2 == i6) {
            int[] iArr4 = this.p;
            if (i3 < iArr4.length) {
                iArr4[i3] = i;
                this.q[i3] = obj;
                this.r = i6 + 1;
                return true;
            }
        }
        t0.f();
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        collection.getClass();
        int size = collection.size() + this.r;
        int i = this.r;
        int[] iArr = this.p;
        boolean z = false;
        if (iArr.length < size) {
            Object[] objArr = this.q;
            int[] iArr2 = new int[size];
            this.p = iArr2;
            this.q = new Object[size];
            if (i > 0) {
                na.b0(0, 0, i, iArr, iArr2);
                na.e0(0, this.r, 6, objArr, this.q);
            }
        }
        if (this.r != i) {
            t0.f();
            return false;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            z |= add(it.next());
        }
        return z;
    }

    public final Object b(int i) {
        int i2 = this.r;
        Object[] objArr = this.q;
        Object obj = objArr[i];
        if (i2 <= 1) {
            clear();
            return obj;
        }
        int i3 = i2 - 1;
        int[] iArr = this.p;
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            if (i < i3) {
                int i4 = i + 1;
                na.b0(i, i4, i2, iArr, iArr);
                Object[] objArr2 = this.q;
                na.c0(i, i4, i2, objArr2, objArr2);
            }
            this.q[i3] = null;
        } else {
            int i5 = i2 > 8 ? i2 + (i2 >> 1) : 8;
            int[] iArr2 = new int[i5];
            this.p = iArr2;
            this.q = new Object[i5];
            if (i > 0) {
                na.b0(0, 0, i, iArr, iArr2);
                na.e0(0, i, 6, objArr, this.q);
            }
            if (i < i3) {
                int i6 = i + 1;
                na.b0(i, i6, i2, iArr, this.p);
                na.c0(i, i6, i2, objArr, this.q);
            }
        }
        if (i2 == this.r) {
            this.r = i3;
            return obj;
        }
        t0.f();
        return null;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.r != 0) {
            this.p = xc.b;
            this.q = xc.c;
            this.r = 0;
        }
        if (this.r == 0) {
            return;
        }
        t0.f();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? zu0.T(this, null, 0) : zu0.T(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Set) || this.r != ((Set) obj).size()) {
            return false;
        }
        try {
            int i = this.r;
            for (int i2 = 0; i2 < i; i2++) {
                if (!((Set) obj).contains(this.q[i2])) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
            return false;
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.p;
        int i = this.r;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.r <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new fa(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int T = obj == null ? zu0.T(this, null, 0) : zu0.T(this, obj, obj.hashCode());
        if (T < 0) {
            return false;
        }
        b(T);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        collection.getClass();
        Iterator it = collection.iterator();
        boolean z = false;
        while (it.hasNext()) {
            z |= remove(it.next());
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        collection.getClass();
        boolean z = false;
        for (int i = this.r - 1; -1 < i; i--) {
            if (!collection.contains(this.q[i])) {
                b(i);
                z = true;
            }
        }
        return z;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.r;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        objArr.getClass();
        int i = this.r;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        } else if (objArr.length > i) {
            objArr[i] = null;
        }
        na.c0(0, 0, this.r, this.q, objArr);
        return objArr;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.r * 14);
        sb.append('{');
        int i = this.r;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object obj = this.q[i2];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        Object[] objArr = this.q;
        int i = this.r;
        objArr.getClass();
        oi1.r(i, objArr.length);
        Object[] copyOfRange = Arrays.copyOfRange(objArr, 0, i);
        copyOfRange.getClass();
        return copyOfRange;
    }
}
