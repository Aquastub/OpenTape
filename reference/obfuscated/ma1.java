package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ma1 implements rn, wo {
    public final rn p;
    public final jo q;

    public ma1(rn rnVar, jo joVar) {
        this.p = rnVar;
        this.q = joVar;
    }

    @Override // defpackage.wo
    public final wo getCallerFrame() {
        rn rnVar = this.p;
        if (rnVar instanceof wo) {
            return (wo) rnVar;
        }
        return null;
    }

    @Override // defpackage.rn
    public final jo getContext() {
        return this.q;
    }

    @Override // defpackage.rn
    public final void resumeWith(Object obj) {
        this.p.resumeWith(obj);
    }
}
