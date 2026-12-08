package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class lk1 implements dj0, Serializable {
    public d80 p;
    public Object q;

    @Override // defpackage.dj0
    public final Object getValue() {
        if (this.q == wa.D) {
            d80 d80Var = this.p;
            d80Var.getClass();
            this.q = d80Var.invoke();
            this.p = null;
        }
        return this.q;
    }

    public final String toString() {
        return this.q != wa.D ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
