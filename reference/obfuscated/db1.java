package defpackage;

import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class db1 extends s0 {
    public final AtomicReference a = new AtomicReference(null);

    @Override // defpackage.s0
    public final boolean a(r0 r0Var) {
        AtomicReference atomicReference = this.a;
        if (atomicReference.get() != null) {
            return false;
        }
        atomicReference.set(us1.y);
        return true;
    }

    @Override // defpackage.s0
    public final rn[] b(r0 r0Var) {
        this.a.set(null);
        return xc.a;
    }
}
