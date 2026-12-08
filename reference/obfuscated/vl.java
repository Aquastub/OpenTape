package defpackage;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class vl implements u61 {
    public final AtomicReference a;

    public vl(u61 u61Var) {
        this.a = new AtomicReference(u61Var);
    }

    @Override // defpackage.u61
    public final Iterator iterator() {
        u61 u61Var = (u61) this.a.getAndSet(null);
        if (u61Var != null) {
            return u61Var.iterator();
        }
        t0.o("This sequence can be consumed only once.");
        return null;
    }
}
