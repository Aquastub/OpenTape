package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class xe0 extends ve0 {
    public static final xe0 s = new xe0(1, 0, 1);

    public final boolean b(int i) {
        return this.p <= i && i <= this.q;
    }

    @Override // defpackage.ve0
    public final boolean equals(Object obj) {
        if (!(obj instanceof xe0)) {
            return false;
        }
        if (isEmpty() && ((xe0) obj).isEmpty()) {
            return true;
        }
        xe0 xe0Var = (xe0) obj;
        return this.p == xe0Var.p && this.q == xe0Var.q;
    }

    @Override // defpackage.ve0
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return (this.p * 31) + this.q;
    }

    @Override // defpackage.ve0
    public final boolean isEmpty() {
        return this.p > this.q;
    }

    @Override // defpackage.ve0
    public final String toString() {
        return this.p + ".." + this.q;
    }
}
