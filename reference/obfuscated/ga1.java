package defpackage;

import android.content.res.ColorStateList;
import java.util.Arrays;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ga1 implements Cloneable {
    public /* synthetic */ int[] p;
    public /* synthetic */ Object[] q;
    public /* synthetic */ int r;

    public ga1() {
        int i;
        int i2 = 4;
        while (true) {
            i = 40;
            if (i2 >= 32) {
                break;
            }
            int i3 = (1 << i2) - 12;
            if (40 <= i3) {
                i = i3;
                break;
            }
            i2++;
        }
        int i4 = i / 4;
        this.p = new int[i4];
        this.q = new Object[i4];
    }

    public final void a(int i, ColorStateList colorStateList) {
        int i2 = this.r;
        if (i2 != 0 && i <= this.p[i2 - 1]) {
            b(i, colorStateList);
            return;
        }
        if (i2 >= this.p.length) {
            int i3 = (i2 + 1) * 4;
            int i4 = 4;
            while (true) {
                if (i4 >= 32) {
                    break;
                }
                int i5 = (1 << i4) - 12;
                if (i3 <= i5) {
                    i3 = i5;
                    break;
                }
                i4++;
            }
            int i6 = i3 / 4;
            this.p = Arrays.copyOf(this.p, i6);
            this.q = Arrays.copyOf(this.q, i6);
        }
        this.p[i2] = i;
        this.q[i2] = colorStateList;
        this.r = i2 + 1;
    }

    public final void b(int i, Object obj) {
        int i2 = xc.i(this.r, i, this.p);
        if (i2 >= 0) {
            this.q[i2] = obj;
            return;
        }
        int i3 = ~i2;
        int i4 = this.r;
        if (i3 < i4) {
            Object[] objArr = this.q;
            if (objArr[i3] == kr1.e) {
                this.p[i3] = i;
                objArr[i3] = obj;
                return;
            }
        }
        if (i4 >= this.p.length) {
            int i5 = (i4 + 1) * 4;
            int i6 = 4;
            while (true) {
                if (i6 >= 32) {
                    break;
                }
                int i7 = (1 << i6) - 12;
                if (i5 <= i7) {
                    i5 = i7;
                    break;
                }
                i6++;
            }
            int i8 = i5 / 4;
            this.p = Arrays.copyOf(this.p, i8);
            this.q = Arrays.copyOf(this.q, i8);
        }
        int i9 = this.r;
        if (i9 - i3 != 0) {
            int[] iArr = this.p;
            int i10 = i3 + 1;
            na.b0(i10, i3, i9, iArr, iArr);
            Object[] objArr2 = this.q;
            na.c0(i10, i3, this.r, objArr2, objArr2);
        }
        this.p[i3] = i;
        this.q[i3] = obj;
        this.r++;
    }

    public final Object c(int i) {
        Object[] objArr = this.q;
        if (i < objArr.length) {
            return objArr[i];
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public final Object clone() {
        Object clone = super.clone();
        clone.getClass();
        ga1 ga1Var = (ga1) clone;
        ga1Var.p = (int[]) this.p.clone();
        ga1Var.q = (Object[]) this.q.clone();
        return ga1Var;
    }

    public final String toString() {
        int i = this.r;
        if (i <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i * 28);
        sb.append('{');
        int i2 = this.r;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            sb.append(this.p[i3]);
            sb.append('=');
            Object c = c(i3);
            if (c != this) {
                sb.append(c);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }
}
