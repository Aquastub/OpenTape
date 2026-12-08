package defpackage;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class r31 extends e0 implements RandomAccess {
    public final Object[] p;
    public final int q;
    public int r;
    public int s;

    public r31(int i, Object[] objArr) {
        this.p = objArr;
        if (i < 0) {
            t0.h(ev.m(i, "ring buffer filled size should not be negative but it is "));
            throw null;
        }
        if (i <= objArr.length) {
            this.q = objArr.length;
            this.s = i;
        } else {
            StringBuilder t = fo.t(i, "ring buffer filled size: ", " cannot be larger than the buffer size: ");
            t.append(objArr.length);
            throw new IllegalArgumentException(t.toString().toString());
        }
    }

    @Override // defpackage.i
    public final int b() {
        return this.s;
    }

    public final void d() {
        if (8 > this.s) {
            throw new IllegalArgumentException(("n shouldn't be greater than the buffer size: n = 8, size = " + this.s).toString());
        }
        int i = this.r;
        int i2 = this.q;
        int i3 = (i + 8) % i2;
        Object[] objArr = this.p;
        if (i > i3) {
            Arrays.fill(objArr, i, i2, (Object) null);
            Arrays.fill(objArr, 0, i3, (Object) null);
        } else {
            Arrays.fill(objArr, i, i3, (Object) null);
        }
        this.r = i3;
        this.s -= 8;
    }

    @Override // java.util.List
    public final Object get(int i) {
        int i2 = this.s;
        if (i < 0 || i >= i2) {
            t0.s(fo.j("index: ", i, i2, ", size: "));
            return null;
        }
        return this.p[(this.r + i) % this.q];
    }

    @Override // defpackage.e0, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new q31(this);
    }

    @Override // defpackage.i, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        Object[] objArr2;
        objArr.getClass();
        int length = objArr.length;
        int i = this.s;
        if (length < i) {
            objArr = Arrays.copyOf(objArr, i);
        }
        int i2 = this.s;
        int i3 = this.r;
        int i4 = 0;
        int i5 = 0;
        while (true) {
            objArr2 = this.p;
            if (i5 >= i2 || i3 >= this.q) {
                break;
            }
            objArr[i5] = objArr2[i3];
            i5++;
            i3++;
        }
        while (i5 < i2) {
            objArr[i5] = objArr2[i4];
            i5++;
            i4++;
        }
        if (i2 < objArr.length) {
            objArr[i2] = null;
        }
        return objArr;
    }

    @Override // defpackage.i, java.util.Collection
    public final Object[] toArray() {
        return toArray(new Object[b()]);
    }
}
