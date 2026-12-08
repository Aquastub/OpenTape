package defpackage;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ha implements Iterator, Map.Entry {
    public int p;
    public int q = -1;
    public boolean r;
    public final /* synthetic */ ja s;

    public ha(ja jaVar) {
        this.s = jaVar;
        this.p = jaVar.r - 1;
    }

    @Override // java.util.Map.Entry
    public final boolean equals(Object obj) {
        if (!this.r) {
            t0.o("This container does not support retaining Map.Entry objects");
            return false;
        }
        if (obj instanceof Map.Entry) {
            Map.Entry entry = (Map.Entry) obj;
            Object key = entry.getKey();
            int i = this.q;
            ja jaVar = this.s;
            if (ef0.J(key, jaVar.f(i)) && ef0.J(entry.getValue(), jaVar.i(this.q))) {
                return true;
            }
        }
        return false;
    }

    @Override // java.util.Map.Entry
    public final Object getKey() {
        if (this.r) {
            return this.s.f(this.q);
        }
        t0.o("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        if (this.r) {
            return this.s.i(this.q);
        }
        t0.o("This container does not support retaining Map.Entry objects");
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.q < this.p;
    }

    @Override // java.util.Map.Entry
    public final int hashCode() {
        if (!this.r) {
            t0.o("This container does not support retaining Map.Entry objects");
            return 0;
        }
        int i = this.q;
        ja jaVar = this.s;
        Object f = jaVar.f(i);
        Object i2 = jaVar.i(this.q);
        return (f == null ? 0 : f.hashCode()) ^ (i2 != null ? i2.hashCode() : 0);
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            te0.p();
            return null;
        }
        this.q++;
        this.r = true;
        return this;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.r) {
            w31.d();
            return;
        }
        this.s.g(this.q);
        this.q--;
        this.p--;
        this.r = false;
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (this.r) {
            return this.s.h(this.q, obj);
        }
        t0.o("This container does not support retaining Map.Entry objects");
        return null;
    }

    public final String toString() {
        return getKey() + "=" + getValue();
    }
}
