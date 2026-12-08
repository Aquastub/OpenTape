package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class id extends sn {
    public /* synthetic */ Object p;
    public final /* synthetic */ jd q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public id(jd jdVar, sn snVar) {
        super(snVar);
        this.q = jdVar;
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.r |= Integer.MIN_VALUE;
        Object D = this.q.D(null, 0, 0L, this);
        return D == vo.p ? D : new zg(D);
    }
}
