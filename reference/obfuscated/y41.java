package defpackage;

import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class y41 implements dj0, Serializable {
    public static final AtomicReferenceFieldUpdater r = AtomicReferenceFieldUpdater.newUpdater(y41.class, Object.class, "q");
    public volatile d80 p;
    public volatile Object q;

    @Override // defpackage.dj0
    public final Object getValue() {
        Object obj = this.q;
        wa waVar = wa.D;
        if (obj != waVar) {
            return obj;
        }
        d80 d80Var = this.p;
        if (d80Var != null) {
            Object invoke = d80Var.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = r;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, waVar, invoke)) {
                if (atomicReferenceFieldUpdater.get(this) != waVar) {
                }
            }
            this.p = null;
            return invoke;
        }
        return this.q;
    }

    public final String toString() {
        return this.q != wa.D ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
