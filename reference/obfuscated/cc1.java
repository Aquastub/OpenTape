package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class cc1 extends sn {
    public /* synthetic */ Object p;
    public final /* synthetic */ dc1 q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cc1(dc1 dc1Var, rn rnVar) {
        super(rnVar);
        this.q = dc1Var;
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.r |= Integer.MIN_VALUE;
        this.q.collect(null, this);
        return vo.p;
    }
}
