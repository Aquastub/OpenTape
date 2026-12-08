package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class jr extends sn {
    public rr p;
    public za1 q;
    public boolean r;
    public /* synthetic */ Object s;
    public final /* synthetic */ rr t;
    public int u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jr(rr rrVar, rn rnVar) {
        super(rnVar);
        this.t = rrVar;
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        this.s = obj;
        this.u |= Integer.MIN_VALUE;
        return rr.e(this.t, false, this);
    }
}
