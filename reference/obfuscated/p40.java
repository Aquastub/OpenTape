package defpackage;

/* loaded from: classes2.dex */
public final class p40 extends sn {
    public /* synthetic */ Object p;
    public int q;
    public final /* synthetic */ l40 r;
    public Object s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p40(l40 l40Var, rn rnVar) {
        super(rnVar);
        this.r = l40Var;
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.q |= Integer.MIN_VALUE;
        return this.r.collect(null, this);
    }
}
