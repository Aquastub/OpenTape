package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class bb1 extends sn {
    public cb1 p;
    public v30 q;
    public db1 r;
    public dg0 s;
    public Object t;
    public /* synthetic */ Object u;
    public final /* synthetic */ cb1 v;
    public int w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bb1(cb1 cb1Var, rn rnVar) {
        super(rnVar);
        this.v = cb1Var;
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        this.u = obj;
        this.w |= Integer.MIN_VALUE;
        this.v.collect(null, this);
        return vo.p;
    }
}
