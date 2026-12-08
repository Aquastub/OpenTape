package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class zi0 implements Comparable {
    public static final zi0 q = new zi0();
    public final int p = 131594;

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        zi0 zi0Var = (zi0) obj;
        zi0Var.getClass();
        return this.p - zi0Var.p;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        zi0 zi0Var = obj instanceof zi0 ? (zi0) obj : null;
        return zi0Var != null && this.p == zi0Var.p;
    }

    public final int hashCode() {
        return this.p;
    }

    public final String toString() {
        return "2.2.10";
    }
}
