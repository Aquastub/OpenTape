package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class hl0 extends kl0 {
    public final oq a = oq.c;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || hl0.class != obj.getClass()) {
            return false;
        }
        return this.a.equals(((hl0) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode() + (hl0.class.getName().hashCode() * 31);
    }

    public final String toString() {
        return "Failure {mOutputData=" + this.a + '}';
    }
}
