package defpackage;

/* loaded from: classes2.dex */
public final class f50 extends sn {
    public /* synthetic */ Object p;
    public int q;
    public final /* synthetic */ t40 r;
    public Object s;
    public v30 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f50(t40 t40Var, rn rnVar) {
        super(rnVar);
        this.r = t40Var;
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.q |= Integer.MIN_VALUE;
        return this.r.emit(null, this);
    }
}
