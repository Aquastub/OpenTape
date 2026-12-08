package defpackage;

/* loaded from: classes2.dex */
public final class e50 extends sn {
    public /* synthetic */ Object p;
    public int q;
    public final /* synthetic */ dr r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e50(dr drVar, rn rnVar) {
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
