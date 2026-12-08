package defpackage;

import java.util.ConcurrentModificationException;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class qn0 implements Map.Entry, mi0 {
    public final sn0 p;
    public final int q;
    public final int r;

    public qn0(sn0 sn0Var, int i) {
        sn0Var.getClass();
        this.p = sn0Var;
        this.q = i;
        this.r = sn0Var.w;
    }

    public final void a() {
        if (this.p.w != this.r) {
            throw new ConcurrentModificationException("The backing map has been modified after this entry was obtained.");
        }
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!(obj instanceof Map.Entry)) {
            return false;
        }
        Map.Entry entry = (Map.Entry) obj;
        return ef0.J(entry.getKey(), getKey()) && ef0.J(entry.getValue(), getValue());
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        a();
        return this.p.p[this.q];
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        a();
        Object[] objArr = this.p.q;
        objArr.getClass();
        return objArr[this.q];
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        Object key = getKey();
        int hashCode = key != null ? key.hashCode() : 0;
        Object value = getValue();
        return hashCode ^ (value != null ? value.hashCode() : 0);
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        a();
        sn0 sn0Var = this.p;
        sn0Var.c();
        Object[] objArr = sn0Var.q;
        if (objArr == null) {
            int length = sn0Var.p.length;
            if (length < 0) {
                t0.k("capacity must be non-negative.");
                return null;
            }
            objArr = new Object[length];
            sn0Var.q = objArr;
        }
        int i = this.q;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        return obj2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getKey());
        sb.append('=');
        sb.append(getValue());
        return sb.toString();
    }
}
