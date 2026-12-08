package defpackage;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class t91 implements Iterator {
    public int p = -1;
    public boolean q;
    public Iterator r;
    public final /* synthetic */ r91 s;

    public t91(r91 r91Var) {
        this.s = r91Var;
    }

    public final Iterator a() {
        if (this.r == null) {
            this.r = this.s.q.entrySet().iterator();
        }
        return this.r;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i = this.p + 1;
        r91 r91Var = this.s;
        return i < r91Var.p.size() || (!r91Var.q.isEmpty() && a().hasNext());
    }

    @Override // java.util.Iterator
    public final Object next() {
        this.q = true;
        int i = this.p + 1;
        this.p = i;
        r91 r91Var = this.s;
        return i < r91Var.p.size() ? (Map.Entry) r91Var.p.get(this.p) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.q) {
            t0.o("remove() was called before next()");
            return;
        }
        this.q = false;
        int i = r91.u;
        r91 r91Var = this.s;
        r91Var.b();
        if (this.p >= r91Var.p.size()) {
            a().remove();
            return;
        }
        int i2 = this.p;
        this.p = i2 - 1;
        r91Var.h(i2);
    }
}
