package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class fg0 extends pg0 implements yj {
    public final boolean r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fg0(dg0 dg0Var) {
        super(true);
        boolean z = true;
        K(dg0Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = pg0.q;
        jh jhVar = (jh) atomicReferenceFieldUpdater.get(this);
        kh khVar = jhVar instanceof kh ? (kh) jhVar : null;
        if (khVar != null) {
            pg0 i = khVar.i();
            while (!i.E()) {
                jh jhVar2 = (jh) atomicReferenceFieldUpdater.get(i);
                kh khVar2 = jhVar2 instanceof kh ? (kh) jhVar2 : null;
                if (khVar2 != null) {
                    i = khVar2.i();
                }
            }
            this.r = z;
        }
        z = false;
        this.r = z;
    }

    @Override // defpackage.pg0
    public final boolean E() {
        return this.r;
    }

    @Override // defpackage.pg0
    public final boolean G() {
        return true;
    }
}
