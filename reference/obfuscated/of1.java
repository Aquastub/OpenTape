package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class of1 implements nf1, Comparable {
    public final long p;

    public /* synthetic */ of1(long j) {
        this.p = j;
    }

    public static long e(long j) {
        return (1 | (j - 1)) == Long.MAX_VALUE ? cx.o(xc.E(j)) : xc.b0(xq0.a(), j);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long E;
        of1 of1Var = (of1) obj;
        of1Var.getClass();
        long j = of1Var.p;
        int i = xq0.q;
        long j2 = (j - 1) | 1;
        long j3 = this.p;
        if (j2 != Long.MAX_VALUE) {
            E = ((j3 - 1) | 1) == Long.MAX_VALUE ? xc.E(j3) : xc.b0(j3, j);
        } else if (j3 == j) {
            int i2 = cx.s;
            E = 0;
        } else {
            E = cx.o(xc.E(j));
        }
        return cx.g(E, 0L);
    }

    @Override // defpackage.nf1
    public final long d() {
        return e(this.p);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof of1) {
            return this.p == ((of1) obj).p;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.p);
    }

    public final String toString() {
        return "ValueTimeMark(reading=" + this.p + ')';
    }
}
