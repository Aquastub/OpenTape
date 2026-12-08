package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class k61 extends sn {
    public l61 p;
    public /* synthetic */ Object q;
    public final /* synthetic */ l61 r;
    public int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k61(l61 l61Var, sn snVar) {
        super(snVar);
        this.r = l61Var;
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        this.q = obj;
        this.s |= Integer.MIN_VALUE;
        return this.r.d(this);
    }
}
