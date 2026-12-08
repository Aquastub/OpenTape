package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class xv0 implements Serializable {
    public final Object p;
    public final Object q;

    public xv0(Object obj, Object obj2) {
        this.p = obj;
        this.q = obj2;
    }

    public final Object a() {
        return this.p;
    }

    public final Object b() {
        return this.q;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xv0)) {
            return false;
        }
        xv0 xv0Var = (xv0) obj;
        return ef0.J(this.p, xv0Var.p) && ef0.J(this.q, xv0Var.q);
    }

    public final int hashCode() {
        Object obj = this.p;
        int hashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.q;
        return hashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.p + ", " + this.q + ')';
    }
}
