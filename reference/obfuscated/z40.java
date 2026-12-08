package defpackage;

/* loaded from: classes2.dex */
public final class z40 extends sn {
    public k40 p;
    public /* synthetic */ Object q;
    public int r;
    public final /* synthetic */ k40 s;
    public Object t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z40(k40 k40Var, rn rnVar) {
        super(rnVar);
        this.s = k40Var;
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        this.q = obj;
        this.r |= Integer.MIN_VALUE;
        return this.s.emit(null, this);
    }
}
