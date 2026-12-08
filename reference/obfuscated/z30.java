package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class z30 extends hd1 implements o80 {
    public final /* synthetic */ long p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z30(long j, rn rnVar) {
        super(1, rnVar);
        this.p = j;
    }

    @Override // defpackage.nb
    public final rn create(rn rnVar) {
        return new z30(this.p, rnVar);
    }

    @Override // defpackage.o80
    public final Object invoke(Object obj) {
        ((z30) create((rn) obj)).invokeSuspend(ak1.a);
        throw null;
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        kr1.K(obj);
        throw new tf1("Timed out waiting for " + ((Object) cx.n(this.p)), null);
    }
}
