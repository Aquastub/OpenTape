package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class fj1 implements Comparable {
    public final int p;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return ef0.X(this.p ^ Integer.MIN_VALUE, ((fj1) obj).p ^ Integer.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof fj1) {
            return this.p == ((fj1) obj).p;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.p);
    }

    public final String toString() {
        return String.valueOf(this.p & 4294967295L);
    }
}
