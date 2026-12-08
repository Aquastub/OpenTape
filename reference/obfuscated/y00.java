package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class y00 implements Map.Entry, mi0 {
    public final Object p;
    public final wj0 q;
    public y00 r;
    public y00 s;
    public boolean t;

    public y00(tj0 tj0Var, wj0 wj0Var) {
        this.p = tj0Var;
        this.q = wj0Var;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof y00) {
            y00 y00Var = (y00) obj;
            return ef0.J(this.p, y00Var.p) && this.q == y00Var.q;
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.p;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        return this.q;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object obj = this.p;
        return this.q.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final String toString() {
        return "Entry(key=" + this.p + ", value=" + this.q + ")";
    }
}
