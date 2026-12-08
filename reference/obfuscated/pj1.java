package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class pj1 implements Comparable {
    public final short p;

    public /* synthetic */ pj1(short s) {
        this.p = s;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return ef0.X(this.p & 65535, ((pj1) obj).p & 65535);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof pj1) {
            return this.p == ((pj1) obj).p;
        }
        return false;
    }

    public final int hashCode() {
        return Short.hashCode(this.p);
    }

    public final String toString() {
        return String.valueOf(this.p & 65535);
    }
}
