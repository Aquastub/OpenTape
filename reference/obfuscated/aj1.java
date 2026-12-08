package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class aj1 implements Comparable {
    public final byte p;

    public /* synthetic */ aj1(byte b) {
        this.p = b;
    }

    @Override // java.lang.Comparable
    public final /* synthetic */ int compareTo(Object obj) {
        return ef0.X(this.p & 255, ((aj1) obj).p & 255);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof aj1) {
            return this.p == ((aj1) obj).p;
        }
        return false;
    }

    public final int hashCode() {
        return Byte.hashCode(this.p);
    }

    public final String toString() {
        return String.valueOf(this.p & 255);
    }
}
