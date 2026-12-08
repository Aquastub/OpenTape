package defpackage;

import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class j91 {
    public int[] p;
    public Object[] q;
    public int r;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j91(j91 j91Var) {
        this(0);
        int i = j91Var.r;
        b(this.r + i);
        if (this.r != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                put(j91Var.f(i2), j91Var.i(i2));
            }
        } else if (i > 0) {
            na.b0(0, 0, i, j91Var.p, this.p);
            na.c0(0, 0, i << 1, j91Var.q, this.q);
            this.r = i;
        }
    }

    public final int a(Object obj) {
        int i = this.r * 2;
        Object[] objArr = this.q;
        if (obj == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (obj.equals(objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    public final void b(int i) {
        int i2 = this.r;
        int[] iArr = this.p;
        if (iArr.length < i) {
            this.p = Arrays.copyOf(iArr, i);
            this.q = Arrays.copyOf(this.q, i * 2);
        }
        if (this.r == i2) {
            return;
        }
        t0.f();
    }

    public final int c(int i, Object obj) {
        int i2 = this.r;
        if (i2 == 0) {
            return -1;
        }
        int i3 = xc.i(i2, i, this.p);
        if (i3 < 0 || ef0.J(obj, this.q[i3 << 1])) {
            return i3;
        }
        int i4 = i3 + 1;
        while (i4 < i2 && this.p[i4] == i) {
            if (ef0.J(obj, this.q[i4 << 1])) {
                return i4;
            }
            i4++;
        }
        for (int i5 = i3 - 1; i5 >= 0 && this.p[i5] == i; i5--) {
            if (ef0.J(obj, this.q[i5 << 1])) {
                return i5;
            }
        }
        return ~i4;
    }

    public final void clear() {
        if (this.r > 0) {
            this.p = xc.b;
            this.q = xc.c;
            this.r = 0;
        }
        if (this.r <= 0) {
            return;
        }
        t0.f();
    }

    public boolean containsKey(Object obj) {
        return d(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return a(obj) >= 0;
    }

    public final int d(Object obj) {
        return obj == null ? e() : c(obj.hashCode(), obj);
    }

    public final int e() {
        int i = this.r;
        if (i == 0) {
            return -1;
        }
        int i2 = xc.i(i, 0, this.p);
        if (i2 < 0 || this.q[i2 << 1] == null) {
            return i2;
        }
        int i3 = i2 + 1;
        while (i3 < i && this.p[i3] == 0) {
            if (this.q[i3 << 1] == null) {
                return i3;
            }
            i3++;
        }
        for (int i4 = i2 - 1; i4 >= 0 && this.p[i4] == 0; i4--) {
            if (this.q[i4 << 1] == null) {
                return i4;
            }
        }
        return ~i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof j91) {
                int i = this.r;
                if (i != ((j91) obj).r) {
                    return false;
                }
                j91 j91Var = (j91) obj;
                for (int i2 = 0; i2 < i; i2++) {
                    Object f = f(i2);
                    Object i3 = i(i2);
                    Object obj2 = j91Var.get(f);
                    if (i3 == null) {
                        if (obj2 != null || !j91Var.containsKey(f)) {
                            return false;
                        }
                    } else if (!i3.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.r != ((Map) obj).size()) {
                return false;
            }
            int i4 = this.r;
            for (int i5 = 0; i5 < i4; i5++) {
                Object f2 = f(i5);
                Object i6 = i(i5);
                Object obj3 = ((Map) obj).get(f2);
                if (i6 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(f2)) {
                        return false;
                    }
                } else if (!i6.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final Object f(int i) {
        boolean z = false;
        if (i >= 0 && i < this.r) {
            z = true;
        }
        if (z) {
            return this.q[i << 1];
        }
        t0.k(ev.m(i, "Expected index to be within 0..size()-1, but was "));
        return null;
    }

    public final Object g(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.r)) {
            t0.k(ev.m(i, "Expected index to be within 0..size()-1, but was "));
            return null;
        }
        Object[] objArr = this.q;
        int i3 = i << 1;
        Object obj = objArr[i3 + 1];
        if (i2 <= 1) {
            clear();
            return obj;
        }
        int i4 = i2 - 1;
        int[] iArr = this.p;
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            if (i < i4) {
                int i5 = i + 1;
                na.b0(i, i5, i2, iArr, iArr);
                Object[] objArr2 = this.q;
                na.c0(i3, i5 << 1, i2 << 1, objArr2, objArr2);
            }
            Object[] objArr3 = this.q;
            int i6 = i4 << 1;
            objArr3[i6] = null;
            objArr3[i6 + 1] = null;
        } else {
            int i7 = i2 > 8 ? i2 + (i2 >> 1) : 8;
            this.p = Arrays.copyOf(iArr, i7);
            this.q = Arrays.copyOf(this.q, i7 << 1);
            if (i2 != this.r) {
                t0.f();
                return null;
            }
            if (i > 0) {
                na.b0(0, 0, i, iArr, this.p);
                na.c0(0, 0, i3, objArr, this.q);
            }
            if (i < i4) {
                int i8 = i + 1;
                na.b0(i, i8, i2, iArr, this.p);
                na.c0(i3, i8 << 1, i2 << 1, objArr, this.q);
            }
        }
        if (i2 == this.r) {
            this.r = i4;
            return obj;
        }
        t0.f();
        return null;
    }

    public Object get(Object obj) {
        int d = d(obj);
        if (d >= 0) {
            return this.q[(d << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int d = d(obj);
        return d >= 0 ? this.q[(d << 1) + 1] : obj2;
    }

    public final Object h(int i, Object obj) {
        boolean z = false;
        if (i >= 0 && i < this.r) {
            z = true;
        }
        if (!z) {
            t0.k(ev.m(i, "Expected index to be within 0..size()-1, but was "));
            return null;
        }
        int i2 = (i << 1) + 1;
        Object[] objArr = this.q;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    public final int hashCode() {
        int[] iArr = this.p;
        Object[] objArr = this.q;
        int i = this.r;
        int i2 = 1;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            i4 += (obj != null ? obj.hashCode() : 0) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return i4;
    }

    public final Object i(int i) {
        boolean z = false;
        if (i >= 0 && i < this.r) {
            z = true;
        }
        if (z) {
            return this.q[(i << 1) + 1];
        }
        t0.k(ev.m(i, "Expected index to be within 0..size()-1, but was "));
        return null;
    }

    public final boolean isEmpty() {
        return this.r <= 0;
    }

    public final Object put(Object obj, Object obj2) {
        int i = this.r;
        int hashCode = obj != null ? obj.hashCode() : 0;
        int c = obj != null ? c(hashCode, obj) : e();
        if (c >= 0) {
            int i2 = (c << 1) + 1;
            Object[] objArr = this.q;
            Object obj3 = objArr[i2];
            objArr[i2] = obj2;
            return obj3;
        }
        int i3 = ~c;
        int[] iArr = this.p;
        if (i >= iArr.length) {
            int i4 = 8;
            if (i >= 8) {
                i4 = (i >> 1) + i;
            } else if (i < 4) {
                i4 = 4;
            }
            this.p = Arrays.copyOf(iArr, i4);
            this.q = Arrays.copyOf(this.q, i4 << 1);
            if (i != this.r) {
                t0.f();
                return null;
            }
        }
        if (i3 < i) {
            int[] iArr2 = this.p;
            int i5 = i3 + 1;
            na.b0(i5, i3, i, iArr2, iArr2);
            Object[] objArr2 = this.q;
            na.c0(i5 << 1, i3 << 1, this.r << 1, objArr2, objArr2);
        }
        int i6 = this.r;
        if (i == i6) {
            int[] iArr3 = this.p;
            if (i3 < iArr3.length) {
                iArr3[i3] = hashCode;
                Object[] objArr3 = this.q;
                int i7 = i3 << 1;
                objArr3[i7] = obj;
                objArr3[i7 + 1] = obj2;
                this.r = i6 + 1;
                return null;
            }
        }
        t0.f();
        return null;
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public final boolean remove(Object obj, Object obj2) {
        int d = d(obj);
        if (d < 0 || !ef0.J(obj2, i(d))) {
            return false;
        }
        g(d);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int d = d(obj);
        if (d < 0 || !ef0.J(obj2, i(d))) {
            return false;
        }
        h(d, obj3);
        return true;
    }

    public final int size() {
        return this.r;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.r * 28);
        sb.append('{');
        int i = this.r;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object f = f(i2);
            if (f != sb) {
                sb.append(f);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object i3 = i(i2);
            if (i3 != sb) {
                sb.append(i3);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public Object remove(Object obj) {
        int d = d(obj);
        if (d >= 0) {
            return g(d);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int d = d(obj);
        if (d >= 0) {
            return h(d, obj2);
        }
        return null;
    }

    public j91(int i) {
        int[] iArr;
        Object[] objArr;
        if (i == 0) {
            iArr = xc.b;
        } else {
            iArr = new int[i];
        }
        this.p = iArr;
        if (i == 0) {
            objArr = xc.c;
        } else {
            objArr = new Object[i << 1];
        }
        this.q = objArr;
    }
}
