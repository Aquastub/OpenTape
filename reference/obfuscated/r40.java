package defpackage;

/* loaded from: classes2.dex */
public final class r40 extends sn {
    public /* synthetic */ Object p;
    public int q;
    public final /* synthetic */ f40 r;
    public t40 s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r40(f40 f40Var, rn rnVar) {
        super(rnVar);
        this.r = f40Var;
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.q |= Integer.MIN_VALUE;
        return this.r.collect(null, this);
    }
}
