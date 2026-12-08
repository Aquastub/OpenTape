package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ls1 implements Comparable, Serializable {
    public final sl0 p;
    public final ks1 q;
    public final ks1 r;

    public ls1(long j, ks1 ks1Var, ks1 ks1Var2) {
        this.p = sl0.A0(j, 0, ks1Var);
        this.q = ks1Var;
        this.r = ks1Var2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ls1 ls1Var = (ls1) obj;
        ks1 ks1Var = this.q;
        return qe0.z0(this.p.u0(ks1Var), r5.x.z).compareTo(qe0.z0(ls1Var.p.u0(ls1Var.q), r0.x.z));
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ls1) {
            ls1 ls1Var = (ls1) obj;
            if (this.p.equals(ls1Var.p) && this.q.equals(ls1Var.q) && this.r.equals(ls1Var.r)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Integer.rotateLeft(this.r.q, 16) ^ (this.p.hashCode() ^ this.q.q);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Transition[");
        ks1 ks1Var = this.r;
        int i = ks1Var.q;
        ks1 ks1Var2 = this.q;
        sb.append(i > ks1Var2.q ? "Gap" : "Overlap");
        sb.append(" at ");
        sb.append(this.p);
        sb.append(ks1Var2);
        sb.append(" to ");
        sb.append(ks1Var);
        sb.append(']');
        return sb.toString();
    }

    public ls1(sl0 sl0Var, ks1 ks1Var, ks1 ks1Var2) {
        this.p = sl0Var;
        this.q = ks1Var;
        this.r = ks1Var2;
    }
}
