package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class yg1 extends sn {
    public zg1 p;
    public /* synthetic */ Object q;
    public final /* synthetic */ zg1 r;
    public int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yg1(zg1 zg1Var, rn rnVar) {
        super(rnVar);
        this.r = zg1Var;
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        this.q = obj;
        this.s |= Integer.MIN_VALUE;
        return zg1.d(this.r, null, this);
    }
}
