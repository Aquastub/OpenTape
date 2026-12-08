package defpackage;

/* loaded from: classes2.dex */
public final class c40 extends sn {
    public /* synthetic */ Object p;
    public int q;
    public final /* synthetic */ d40 r;
    public Object s;
    public v30 t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c40(d40 d40Var, rn rnVar) {
        super(rnVar);
        this.r = d40Var;
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        this.p = obj;
        this.q |= Integer.MIN_VALUE;
        return this.r.collect(null, this);
    }
}
