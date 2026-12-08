package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class m extends sn {
    public p41 p;
    public /* synthetic */ Object q;
    public final /* synthetic */ er r;
    public int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(er erVar, rn rnVar) {
        super(rnVar);
        this.r = erVar;
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        this.q = obj;
        this.s |= Integer.MIN_VALUE;
        return this.r.collect(null, this);
    }
}
