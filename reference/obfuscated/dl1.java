package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class dl1 implements Comparable, Serializable {
    public static final dl1 r = new dl1(0, 0);
    public final long p;
    public final long q;

    public dl1(long j, long j2) {
        this.p = j;
        this.q = j2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        dl1 dl1Var = (dl1) obj;
        dl1Var.getClass();
        long j = dl1Var.p;
        long j2 = this.p;
        if (j2 != j) {
            return Long.compare(j2 ^ Long.MIN_VALUE, j ^ Long.MIN_VALUE);
        }
        return Long.compare(this.q ^ Long.MIN_VALUE, dl1Var.q ^ Long.MIN_VALUE);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dl1)) {
            return false;
        }
        dl1 dl1Var = (dl1) obj;
        return this.p == dl1Var.p && this.q == dl1Var.q;
    }

    public final int hashCode() {
        return Long.hashCode(this.p ^ this.q);
    }

    public final String toString() {
        byte[] bArr = new byte[36];
        fu1.q(this.p, bArr, 0, 0, 4);
        bArr[8] = 45;
        fu1.q(this.p, bArr, 9, 4, 6);
        bArr[13] = 45;
        fu1.q(this.p, bArr, 14, 6, 8);
        bArr[18] = 45;
        fu1.q(this.q, bArr, 19, 0, 2);
        bArr[23] = 45;
        fu1.q(this.q, bArr, 24, 2, 8);
        return vb1.l0(bArr);
    }
}
