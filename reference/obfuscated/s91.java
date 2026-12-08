package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class s91 implements Map.Entry, Comparable {
    public final Comparable p;
    public Object q;
    public final /* synthetic */ r91 r;

    public s91(r91 r91Var, Comparable comparable, Object obj) {
        this.r = r91Var;
        this.p = comparable;
        this.q = obj;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return this.p.compareTo(((s91) obj).p);
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (obj != this) {
            if (obj instanceof Map.Entry) {
                Map.Entry entry = (Map.Entry) obj;
                Object key = entry.getKey();
                Comparable comparable = this.p;
                if (comparable == null ? key == null : comparable.equals(key)) {
                    Object obj2 = this.q;
                    Object value = entry.getValue();
                    if (obj2 == null ? value == null : obj2.equals(value)) {
                    }
                }
            }
            return false;
        }
        return true;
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
        Comparable comparable = this.p;
        int hashCode = comparable == null ? 0 : comparable.hashCode();
        Object obj = this.q;
        return hashCode ^ (obj != null ? obj.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        this.r.b();
        Object obj2 = this.q;
        this.q = obj;
        return obj2;
    }

    public final String toString() {
        return this.p + "=" + this.q;
    }
}
