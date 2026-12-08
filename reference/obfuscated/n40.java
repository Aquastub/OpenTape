package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class n40 extends sn {
    public jw p;
    public Object q;
    public /* synthetic */ Object r;
    public final /* synthetic */ jw s;
    public int t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n40(jw jwVar, rn rnVar) {
        super(rnVar);
        this.s = jwVar;
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        this.r = obj;
        this.t |= Integer.MIN_VALUE;
        return this.s.emit(null, this);
    }
}
