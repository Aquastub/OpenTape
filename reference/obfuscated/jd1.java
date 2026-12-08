package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class jd1 implements dj0, Serializable {
    public d80 p;
    public volatile Object q;
    public final Object r;

    public jd1(d80 d80Var) {
        d80Var.getClass();
        this.p = d80Var;
        this.q = wa.D;
        this.r = this;
    }

    public final boolean a() {
        return this.q != wa.D;
    }

    @Override // defpackage.dj0
    public final Object getValue() {
        Object obj;
        Object obj2 = this.q;
        wa waVar = wa.D;
        if (obj2 != waVar) {
            return obj2;
        }
        synchronized (this.r) {
            obj = this.q;
            if (obj == waVar) {
                d80 d80Var = this.p;
                d80Var.getClass();
                obj = d80Var.invoke();
                this.q = obj;
                this.p = null;
            }
        }
        return obj;
    }

    public final String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
