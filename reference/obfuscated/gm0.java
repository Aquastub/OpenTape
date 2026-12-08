package defpackage;

import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class gm0 implements Iterable, mi0 {
    public final long p;
    public final long q;
    public final long r;

    public gm0(long j, long j2) {
        this.p = j;
        if (j < j2) {
            long j3 = j2 % 1;
            long j4 = j % 1;
            long j5 = ((j3 < 0 ? j3 + 1 : j3) - (j4 < 0 ? j4 + 1 : j4)) % 1;
            j2 -= j5 < 0 ? j5 + 1 : j5;
        }
        this.q = j2;
        this.r = 1L;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof gm0)) {
            return false;
        }
        if (isEmpty() && ((gm0) obj).isEmpty()) {
            return true;
        }
        gm0 gm0Var = (gm0) obj;
        return this.p == gm0Var.p && this.q == gm0Var.q;
    }

    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        long j = this.p;
        long j2 = 31 * (j ^ (j >>> 32));
        long j3 = this.q;
        return (int) (j2 + (j3 ^ (j3 >>> 32)));
    }

    public final boolean isEmpty() {
        return this.p > this.q;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new fm0(this.p, this.q, this.r);
    }

    public final String toString() {
        return this.p + ".." + this.q;
    }
}
