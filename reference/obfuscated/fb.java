package defpackage;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class fb extends ig0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater w = AtomicReferenceFieldUpdater.newUpdater(fb.class, Object.class, "_disposer$volatile");
    private volatile /* synthetic */ Object _disposer$volatile;
    public final tf t;
    public gw u;
    public final /* synthetic */ hb v;

    public fb(hb hbVar, tf tfVar) {
        this.v = hbVar;
        this.t = tfVar;
    }

    @Override // defpackage.ig0
    public final boolean j() {
        return false;
    }

    @Override // defpackage.ig0
    public final void k(Throwable th) {
        tf tfVar = this.t;
        if (th != null) {
            my D = tfVar.D(new bk(th, false), null);
            if (D != null) {
                tfVar.f(D);
                gb gbVar = (gb) w.get(this);
                if (gbVar != null) {
                    gbVar.b();
                    return;
                }
                return;
            }
            return;
        }
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = hb.b;
        hb hbVar = this.v;
        if (atomicIntegerFieldUpdater.decrementAndGet(hbVar) == 0) {
            ju[] juVarArr = hbVar.a;
            ArrayList arrayList = new ArrayList(juVarArr.length);
            for (ju juVar : juVarArr) {
                arrayList.add(juVar.i());
            }
            tfVar.resumeWith(arrayList);
        }
    }
}
