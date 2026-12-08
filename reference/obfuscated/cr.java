package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class cr extends sn {
    public /* synthetic */ Object p;
    public int q;
    public final /* synthetic */ dr r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cr(dr drVar, rn rnVar) {
        super(rnVar);
        this.r = drVar;
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.q |= Integer.MIN_VALUE;
        return this.r.emit(null, this);
    }
}
