package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class fr extends sn {
    public rr p;
    public xr0 q;
    public /* synthetic */ Object r;
    public final /* synthetic */ rr s;
    public int t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fr(rr rrVar, sn snVar) {
        super(snVar);
        this.s = rrVar;
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        this.r = obj;
        this.t |= Integer.MIN_VALUE;
        return rr.b(this.s, this);
    }
}
