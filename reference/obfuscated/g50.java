package defpackage;

/* loaded from: classes2.dex */
public final class g50 extends sn {
    public /* synthetic */ Object p;
    public int q;
    public final /* synthetic */ h40 r;
    public h40 s;
    public v30 t;
    public w11 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g50(h40 h40Var, rn rnVar) {
        super(rnVar);
        this.r = h40Var;
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.q |= Integer.MIN_VALUE;
        return this.r.collect(null, this);
    }
}
