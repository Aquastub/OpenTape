package defpackage;

/* loaded from: classes2.dex */
public final class s40 extends sn {
    public t40 p;
    public /* synthetic */ Object q;
    public int r;
    public final /* synthetic */ t40 s;
    public Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s40(t40 t40Var, rn rnVar) {
        super(rnVar);
        this.s = t40Var;
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        this.q = obj;
        this.r |= Integer.MIN_VALUE;
        return this.s.emit(null, this);
    }
}
