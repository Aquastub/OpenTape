package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class im0 implements Cloneable {
    public /* synthetic */ boolean p;
    public /* synthetic */ long[] q;
    public /* synthetic */ Object[] r;
    public /* synthetic */ int s;

    public im0() {
        int i;
        int i2 = 4;
        while (true) {
            i = 80;
            if (i2 >= 32) {
                break;
            }
            int i3 = (1 << i2) - 12;
            if (80 <= i3) {
                i = i3;
                break;
            }
            i2++;
        }
        int i4 = i / 8;
        this.q = new long[i4];
        this.r = new Object[i4];
    }

    public final void a() {
        int i = this.s;
        Object[] objArr = this.r;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.s = 0;
        this.p = false;
    }

    public final Object b(long j) {
        Object obj;
        int j2 = xc.j(this.q, this.s, j);
        if (j2 < 0 || (obj = this.r[j2]) == qd.h) {
            return null;
        }
        return obj;
    }

    public final long c(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.s)) {
            t0.k(ev.m(i, "Expected index to be within 0..size()-1, but was "));
            return 0L;
        }
        if (this.p) {
            long[] jArr = this.q;
            Object[] objArr = this.r;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != qd.h) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.p = false;
            this.s = i3;
        }
        return this.q[i];
    }

    public final Object clone() {
        Object clone = super.clone();
        clone.getClass();
        im0 im0Var = (im0) clone;
        im0Var.q = (long[]) this.q.clone();
        im0Var.r = (Object[]) this.r.clone();
        return im0Var;
    }

    public final void d(long j, Object obj) {
        Object obj2 = qd.h;
        int j2 = xc.j(this.q, this.s, j);
        if (j2 >= 0) {
            this.r[j2] = obj;
            return;
        }
        int i = ~j2;
        int i2 = this.s;
        if (i < i2) {
            Object[] objArr = this.r;
            if (objArr[i] == obj2) {
                this.q[i] = j;
                objArr[i] = obj;
                return;
            }
        }
        if (this.p) {
            long[] jArr = this.q;
            if (i2 >= jArr.length) {
                Object[] objArr2 = this.r;
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    Object obj3 = objArr2[i4];
                    if (obj3 != obj2) {
                        if (i4 != i3) {
                            jArr[i3] = jArr[i4];
                            objArr2[i3] = obj3;
                            objArr2[i4] = null;
                        }
                        i3++;
                    }
                }
                this.p = false;
                this.s = i3;
                i = ~xc.j(this.q, i3, j);
            }
        }
        int i5 = this.s;
        if (i5 >= this.q.length) {
            int i6 = (i5 + 1) * 8;
            int i7 = 4;
            while (true) {
                if (i7 >= 32) {
                    break;
                }
                int i8 = (1 << i7) - 12;
                if (i6 <= i8) {
                    i6 = i8;
                    break;
                }
                i7++;
            }
            int i9 = i6 / 8;
            this.q = Arrays.copyOf(this.q, i9);
            this.r = Arrays.copyOf(this.r, i9);
        }
        int i10 = this.s - i;
        if (i10 != 0) {
            long[] jArr2 = this.q;
            int i11 = i + 1;
            jArr2.getClass();
            System.arraycopy(jArr2, i, jArr2, i11, i10);
            Object[] objArr3 = this.r;
            na.c0(i11, i, this.s, objArr3, objArr3);
        }
        this.q[i] = j;
        this.r[i] = obj;
        this.s++;
    }

    public final int e() {
        if (this.p) {
            int i = this.s;
            long[] jArr = this.q;
            Object[] objArr = this.r;
            int i2 = 0;
            for (int i3 = 0; i3 < i; i3++) {
                Object obj = objArr[i3];
                if (obj != qd.h) {
                    if (i3 != i2) {
                        jArr[i2] = jArr[i3];
                        objArr[i2] = obj;
                        objArr[i3] = null;
                    }
                    i2++;
                }
            }
            this.p = false;
            this.s = i2;
        }
        return this.s;
    }

    public final Object f(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.s)) {
            t0.k(ev.m(i, "Expected index to be within 0..size()-1, but was "));
            return null;
        }
        if (this.p) {
            long[] jArr = this.q;
            Object[] objArr = this.r;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != qd.h) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.p = false;
            this.s = i3;
        }
        return this.r[i];
    }

    public final String toString() {
        if (e() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.s * 28);
        sb.append('{');
        int i = this.s;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            sb.append(c(i2));
            sb.append('=');
            Object f = f(i2);
            if (f != sb) {
                sb.append(f);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
