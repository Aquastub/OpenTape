package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class ve0 implements Iterable, mi0 {
    public final int p;
    public final int q;
    public final int r;

    public ve0(int i, int i2, int i3) {
        if (i3 == 0) {
            t0.k("Step must be non-zero.");
            throw null;
        }
        if (i3 == Integer.MIN_VALUE) {
            t0.k("Step must be greater than Int.MIN_VALUE to avoid overflow on negation.");
            throw null;
        }
        this.p = i;
        this.q = xc.B(i, i2, i3);
        this.r = i3;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ve0)) {
            return false;
        }
        if (isEmpty() && ((ve0) obj).isEmpty()) {
            return true;
        }
        ve0 ve0Var = (ve0) obj;
        return this.p == ve0Var.p && this.q == ve0Var.q && this.r == ve0Var.r;
    }

    public int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (((this.p * 31) + this.q) * 31) + this.r;
    }

    public boolean isEmpty() {
        int i = this.q;
        int i2 = this.r;
        int i3 = this.p;
        return i2 > 0 ? i3 > i : i3 < i;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new we0(this.p, this.q, this.r);
    }

    public String toString() {
        StringBuilder sb;
        int i = this.q;
        int i2 = this.r;
        int i3 = this.p;
        if (i2 > 0) {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append("..");
            sb.append(i);
            sb.append(" step ");
            sb.append(i2);
        } else {
            sb = new StringBuilder();
            sb.append(i3);
            sb.append(" downTo ");
            sb.append(i);
            sb.append(" step ");
            sb.append(-i2);
        }
        return sb.toString();
    }
}
