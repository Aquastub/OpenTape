package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class k10 extends sn {
    public m10 p;
    public g10 q;
    public boolean r;
    public /* synthetic */ Object s;
    public final /* synthetic */ m10 t;
    public int u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k10(m10 m10Var, sn snVar) {
        super(snVar);
        this.t = m10Var;
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        this.s = obj;
        this.u |= Integer.MIN_VALUE;
        return this.t.a(null, this);
    }
}
