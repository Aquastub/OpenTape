package defpackage;

import java.util.concurrent.atomic.AtomicReferenceArray;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class r61 extends g61 {
    public final /* synthetic */ AtomicReferenceArray t;

    public r61(long j, r61 r61Var, int i) {
        super(j, r61Var, i);
        this.t = new AtomicReferenceArray(q61.f);
    }

    @Override // defpackage.g61
    public final int g() {
        return q61.f;
    }

    @Override // defpackage.g61
    public final void h(int i, jo joVar) {
        this.t.set(i, q61.e);
        i();
    }

    public final String toString() {
        return "SemaphoreSegment[id=" + this.r + ", hashCode=" + hashCode() + ']';
    }
}
