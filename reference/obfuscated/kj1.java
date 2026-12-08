package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class kj1 implements Comparable {
    public final long p;

    public /* synthetic */ kj1(long j) {
        this.p = j;
    }

    public static String d(long j) {
        if (j >= 0) {
            oi1.p(10);
            String l = Long.toString(j, 10);
            l.getClass();
            return l;
        }
        long j2 = ((j >>> 1) / 10) << 1;
        long j3 = j - (j2 * 10);
        if (j3 >= 10) {
            j3 -= 10;
            j2++;
        }
        oi1.p(10);
        String l2 = Long.toString(j2, 10);
        l2.getClass();
        oi1.p(10);
        String l3 = Long.toString(j3, 10);
        l3.getClass();
        return l2.concat(l3);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j = ((kj1) obj).p;
        long j2 = this.p ^ Long.MIN_VALUE;
        long j3 = j ^ Long.MIN_VALUE;
        if (j2 < j3) {
            return -1;
        }
        return j2 == j3 ? 0 : 1;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof kj1) {
            return this.p == ((kj1) obj).p;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.p);
    }

    public final String toString() {
        return d(this.p);
    }
}
