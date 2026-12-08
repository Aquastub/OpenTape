package defpackage;

/* loaded from: classes2.dex */
public final class u40 extends sn {
    public v40 p;
    public /* synthetic */ Object q;
    public int r;
    public final /* synthetic */ v40 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u40(v40 v40Var, rn rnVar) {
        super(rnVar);
        this.s = v40Var;
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        this.q = obj;
        this.r |= Integer.MIN_VALUE;
        return this.s.emit(null, this);
    }
}
