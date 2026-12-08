package defpackage;

import com.google.protobuf.DescriptorProtos;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Collection;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class sn0 implements Map, Serializable, mi0 {
    public static final sn0 C;
    public tn0 A;
    public boolean B;
    public Object[] p;
    public Object[] q;
    public int[] r;
    public int[] s;
    public int t;
    public int u;
    public int v;
    public int w;
    public int x;
    public tn0 y;
    public un0 z;

    static {
        sn0 sn0Var = new sn0(0);
        sn0Var.B = true;
        C = sn0Var;
    }

    public sn0(int i) {
        if (i < 0) {
            t0.k("capacity must be non-negative.");
            throw null;
        }
        Object[] objArr = new Object[i];
        int[] iArr = new int[i];
        int highestOneBit = Integer.highestOneBit((i < 1 ? 1 : i) * 3);
        this.p = objArr;
        this.q = null;
        this.r = iArr;
        this.s = new int[highestOneBit];
        this.t = 2;
        this.u = 0;
        this.v = Integer.numberOfLeadingZeros(highestOneBit) + 1;
    }

    public final int a(Object obj) {
        c();
        while (true) {
            int i = i(obj);
            int i2 = this.t * 2;
            int length = this.s.length / 2;
            if (i2 > length) {
                i2 = length;
            }
            int i3 = 0;
            while (true) {
                int[] iArr = this.s;
                int i4 = iArr[i];
                if (i4 <= 0) {
                    int i5 = this.u;
                    Object[] objArr = this.p;
                    if (i5 < objArr.length) {
                        int i6 = i5 + 1;
                        this.u = i6;
                        objArr[i5] = obj;
                        this.r[i5] = i;
                        iArr[i] = i6;
                        this.x++;
                        this.w++;
                        if (i3 > this.t) {
                            this.t = i3;
                        }
                        return i5;
                    }
                    f(1);
                } else {
                    if (ef0.J(this.p[i4 - 1], obj)) {
                        return -i4;
                    }
                    i3++;
                    if (i3 > i2) {
                        j(this.s.length * 2);
                        break;
                    }
                    i = i == 0 ? this.s.length - 1 : i - 1;
                }
            }
        }
    }

    public final sn0 b() {
        c();
        this.B = true;
        if (this.x > 0) {
            return this;
        }
        sn0 sn0Var = C;
        sn0Var.getClass();
        return sn0Var;
    }

    public final void c() {
        if (this.B) {
            te0.u();
        }
    }

    @Override // java.util.Map
    public final void clear() {
        c();
        int i = this.u - 1;
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                int[] iArr = this.r;
                int i3 = iArr[i2];
                if (i3 >= 0) {
                    this.s[i3] = 0;
                    iArr[i2] = -1;
                }
                if (i2 == i) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        sc.U(this.p, 0, this.u);
        Object[] objArr = this.q;
        if (objArr != null) {
            sc.U(objArr, 0, this.u);
        }
        this.x = 0;
        this.u = 0;
        this.w++;
    }

    @Override // java.util.Map
    public final boolean containsKey(Object obj) {
        return g(obj) >= 0;
    }

    @Override // java.util.Map
    public final boolean containsValue(Object obj) {
        return h(obj) >= 0;
    }

    public final void d(boolean z) {
        int i;
        Object[] objArr = this.q;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = this.u;
            if (i2 >= i) {
                break;
            }
            int[] iArr = this.r;
            int i4 = iArr[i2];
            if (i4 >= 0) {
                Object[] objArr2 = this.p;
                objArr2[i3] = objArr2[i2];
                if (objArr != null) {
                    objArr[i3] = objArr[i2];
                }
                if (z) {
                    iArr[i3] = i4;
                    this.s[i4] = i3 + 1;
                }
                i3++;
            }
            i2++;
        }
        sc.U(this.p, i3, i);
        if (objArr != null) {
            sc.U(objArr, i3, this.u);
        }
        this.u = i3;
    }

    public final boolean e(Collection collection) {
        boolean J;
        collection.getClass();
        for (Object obj : collection) {
            if (obj != null) {
                try {
                    Map.Entry entry = (Map.Entry) obj;
                    int g = g(entry.getKey());
                    if (g < 0) {
                        J = false;
                    } else {
                        Object[] objArr = this.q;
                        objArr.getClass();
                        J = ef0.J(objArr[g], entry.getValue());
                    }
                    if (!J) {
                    }
                } catch (ClassCastException unused) {
                }
            }
            return false;
        }
        return true;
    }

    @Override // java.util.Map
    public final Set entrySet() {
        tn0 tn0Var = this.A;
        if (tn0Var != null) {
            return tn0Var;
        }
        tn0 tn0Var2 = new tn0(this, 0);
        this.A = tn0Var2;
        return tn0Var2;
    }

    @Override // java.util.Map
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Map)) {
            return false;
        }
        Map map = (Map) obj;
        return this.x == map.size() && e(map.entrySet());
    }

    public final void f(int i) {
        Object[] objArr = this.p;
        int length = objArr.length;
        int i2 = this.u;
        int i3 = length - i2;
        int i4 = i2 - this.x;
        if (i3 < i && i3 + i4 >= i && i4 >= objArr.length / 4) {
            d(true);
            return;
        }
        int i5 = i2 + i;
        if (i5 < 0) {
            throw new OutOfMemoryError();
        }
        if (i5 > objArr.length) {
            int length2 = objArr.length;
            int i6 = length2 + (length2 >> 1);
            if (i6 - i5 < 0) {
                i6 = i5;
            }
            if (i6 - 2147483639 > 0) {
                i6 = i5 > 2147483639 ? DescriptorProtos.Edition.EDITION_MAX_VALUE : 2147483639;
            }
            this.p = Arrays.copyOf(objArr, i6);
            Object[] objArr2 = this.q;
            this.q = objArr2 != null ? Arrays.copyOf(objArr2, i6) : null;
            this.r = Arrays.copyOf(this.r, i6);
            int highestOneBit = Integer.highestOneBit((i6 >= 1 ? i6 : 1) * 3);
            if (highestOneBit > this.s.length) {
                j(highestOneBit);
            }
        }
    }

    public final int g(Object obj) {
        int i = i(obj);
        int i2 = this.t;
        while (true) {
            int i3 = this.s[i];
            if (i3 == 0) {
                return -1;
            }
            if (i3 > 0) {
                int i4 = i3 - 1;
                if (ef0.J(this.p[i4], obj)) {
                    return i4;
                }
            }
            i2--;
            if (i2 < 0) {
                return -1;
            }
            i = i == 0 ? this.s.length - 1 : i - 1;
        }
    }

    @Override // java.util.Map
    public final Object get(Object obj) {
        int g = g(obj);
        if (g < 0) {
            return null;
        }
        Object[] objArr = this.q;
        objArr.getClass();
        return objArr[g];
    }

    public final int h(Object obj) {
        int i = this.u;
        while (true) {
            i--;
            if (i < 0) {
                return -1;
            }
            if (this.r[i] >= 0) {
                Object[] objArr = this.q;
                objArr.getClass();
                if (ef0.J(objArr[i], obj)) {
                    return i;
                }
            }
        }
    }

    @Override // java.util.Map
    public final int hashCode() {
        pn0 pn0Var = new pn0(this, 0);
        int i = 0;
        while (pn0Var.hasNext()) {
            int i2 = pn0Var.p;
            sn0 sn0Var = (sn0) pn0Var.s;
            if (i2 >= sn0Var.u) {
                te0.p();
                return 0;
            }
            pn0Var.p = i2 + 1;
            pn0Var.q = i2;
            Object obj = sn0Var.p[i2];
            int hashCode = obj != null ? obj.hashCode() : 0;
            Object[] objArr = sn0Var.q;
            objArr.getClass();
            Object obj2 = objArr[pn0Var.q];
            int hashCode2 = obj2 != null ? obj2.hashCode() : 0;
            pn0Var.e();
            i += hashCode ^ hashCode2;
        }
        return i;
    }

    public final int i(Object obj) {
        return ((obj != null ? obj.hashCode() : 0) * (-1640531527)) >>> this.v;
    }

    @Override // java.util.Map
    public final boolean isEmpty() {
        return this.x == 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0032, code lost:
    
        r3[r0] = r6;
        r5.r[r2] = r0;
        r2 = r6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void j(int r6) {
        /*
            r5 = this;
            int r0 = r5.w
            int r0 = r0 + 1
            r5.w = r0
            int r0 = r5.u
            int r1 = r5.x
            r2 = 0
            if (r0 <= r1) goto L10
            r5.d(r2)
        L10:
            int[] r0 = new int[r6]
            r5.s = r0
            int r6 = java.lang.Integer.numberOfLeadingZeros(r6)
            int r6 = r6 + 1
            r5.v = r6
        L1c:
            int r6 = r5.u
            if (r2 >= r6) goto L4d
            int r6 = r2 + 1
            java.lang.Object[] r0 = r5.p
            r0 = r0[r2]
            int r0 = r5.i(r0)
            int r1 = r5.t
        L2c:
            int[] r3 = r5.s
            r4 = r3[r0]
            if (r4 != 0) goto L3a
            r3[r0] = r6
            int[] r1 = r5.r
            r1[r2] = r0
            r2 = r6
            goto L1c
        L3a:
            int r1 = r1 + (-1)
            if (r1 < 0) goto L48
            int r4 = r0 + (-1)
            if (r0 != 0) goto L46
            int r0 = r3.length
            int r0 = r0 + (-1)
            goto L2c
        L46:
            r0 = r4
            goto L2c
        L48:
            java.lang.String r5 = "This cannot happen with fixed magic multiplier and grow-only hash array. Have object hashCodes changed?"
            defpackage.t0.o(r5)
        L4d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sn0.j(int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:25:? A[LOOP:0: B:8:0x0022->B:25:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void k(int r12) {
        /*
            r11 = this;
            java.lang.Object[] r0 = r11.p
            r0.getClass()
            r1 = 0
            r0[r12] = r1
            java.lang.Object[] r0 = r11.q
            if (r0 == 0) goto Le
            r0[r12] = r1
        Le:
            int[] r0 = r11.r
            r0 = r0[r12]
            int r1 = r11.t
            int r1 = r1 * 2
            int[] r2 = r11.s
            int r2 = r2.length
            int r2 = r2 / 2
            if (r1 <= r2) goto L1e
            r1 = r2
        L1e:
            r2 = 0
            r3 = r1
            r4 = r2
            r1 = r0
        L22:
            int r5 = r0 + (-1)
            if (r0 != 0) goto L2c
            int[] r0 = r11.s
            int r0 = r0.length
            int r0 = r0 + (-1)
            goto L2d
        L2c:
            r0 = r5
        L2d:
            int r4 = r4 + 1
            int r5 = r11.t
            int[] r6 = r11.s
            r7 = -1
            if (r4 <= r5) goto L39
            r6[r1] = r2
            goto L68
        L39:
            r5 = r6[r0]
            if (r5 != 0) goto L40
            r6[r1] = r2
            goto L68
        L40:
            if (r5 >= 0) goto L47
            r6[r1] = r7
        L44:
            r1 = r0
            r4 = r2
            goto L61
        L47:
            java.lang.Object[] r6 = r11.p
            int r8 = r5 + (-1)
            r6 = r6[r8]
            int r6 = r11.i(r6)
            int r6 = r6 - r0
            int[] r9 = r11.s
            int r10 = r9.length
            int r10 = r10 + (-1)
            r6 = r6 & r10
            if (r6 < r4) goto L61
            r9[r1] = r5
            int[] r4 = r11.r
            r4[r8] = r1
            goto L44
        L61:
            int r3 = r3 + r7
            if (r3 >= 0) goto L22
            int[] r0 = r11.s
            r0[r1] = r7
        L68:
            int[] r0 = r11.r
            r0[r12] = r7
            int r12 = r11.x
            int r12 = r12 + r7
            r11.x = r12
            int r12 = r11.w
            int r12 = r12 + 1
            r11.w = r12
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.sn0.k(int):void");
    }

    @Override // java.util.Map
    public final Set keySet() {
        tn0 tn0Var = this.y;
        if (tn0Var != null) {
            return tn0Var;
        }
        tn0 tn0Var2 = new tn0(this, 1);
        this.y = tn0Var2;
        return tn0Var2;
    }

    @Override // java.util.Map
    public final Object put(Object obj, Object obj2) {
        c();
        int a = a(obj);
        Object[] objArr = this.q;
        if (objArr == null) {
            int length = this.p.length;
            if (length < 0) {
                t0.k("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            this.q = objArr;
        }
        if (a >= 0) {
            objArr[a] = obj2;
            return null;
        }
        int i = (-a) - 1;
        Object obj3 = objArr[i];
        objArr[i] = obj2;
        return obj3;
    }

    @Override // java.util.Map
    public final void putAll(Map map) {
        map.getClass();
        c();
        Set<Map.Entry> entrySet = map.entrySet();
        if (entrySet.isEmpty()) {
            return;
        }
        f(entrySet.size());
        for (Map.Entry entry : entrySet) {
            int a = a(entry.getKey());
            Object[] objArr = this.q;
            if (objArr == null) {
                int length = this.p.length;
                if (length < 0) {
                    t0.k("capacity must be non-negative.");
                    return;
                } else {
                    objArr = new Object[length];
                    this.q = objArr;
                }
            }
            if (a >= 0) {
                objArr[a] = entry.getValue();
            } else {
                int i = (-a) - 1;
                if (!ef0.J(entry.getValue(), objArr[i])) {
                    objArr[i] = entry.getValue();
                }
            }
        }
    }

    @Override // java.util.Map
    public final Object remove(Object obj) {
        c();
        int g = g(obj);
        if (g < 0) {
            return null;
        }
        Object[] objArr = this.q;
        objArr.getClass();
        Object obj2 = objArr[g];
        k(g);
        return obj2;
    }

    @Override // java.util.Map
    public final int size() {
        return this.x;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.x * 3) + 2);
        sb.append("{");
        int i = 0;
        pn0 pn0Var = new pn0(this, 0);
        while (pn0Var.hasNext()) {
            if (i > 0) {
                sb.append(", ");
            }
            int i2 = pn0Var.p;
            sn0 sn0Var = (sn0) pn0Var.s;
            if (i2 >= sn0Var.u) {
                te0.p();
                return null;
            }
            pn0Var.p = i2 + 1;
            pn0Var.q = i2;
            Object obj = sn0Var.p[i2];
            if (obj == sn0Var) {
                sb.append("(this Map)");
            } else {
                sb.append(obj);
            }
            sb.append('=');
            Object[] objArr = sn0Var.q;
            objArr.getClass();
            Object obj2 = objArr[pn0Var.q];
            if (obj2 == sn0Var) {
                sb.append("(this Map)");
            } else {
                sb.append(obj2);
            }
            pn0Var.e();
            i++;
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // java.util.Map
    public final Collection values() {
        un0 un0Var = this.z;
        if (un0Var != null) {
            return un0Var;
        }
        un0 un0Var2 = new un0(this);
        this.z = un0Var2;
        return un0Var2;
    }

    public sn0() {
        this(8);
    }
}
