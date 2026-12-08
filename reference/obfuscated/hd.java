package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class hd extends sn {
    public /* synthetic */ Object p;
    public final /* synthetic */ jd q;
    public int r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd(jd jdVar, sn snVar) {
        super(snVar);
        this.q = jdVar;
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.r |= Integer.MIN_VALUE;
        Object C = jd.C(this.q, this);
        return C == vo.p ? C : new zg(C);
    }
}
