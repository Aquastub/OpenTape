package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class t81 extends sn {
    public u81 p;
    public /* synthetic */ Object q;
    public final /* synthetic */ u81 r;
    public int s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t81(u81 u81Var, sn snVar) {
        super(snVar);
        this.r = u81Var;
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        this.q = obj;
        this.s |= Integer.MIN_VALUE;
        return this.r.shouldMigrate(null, this);
    }
}
