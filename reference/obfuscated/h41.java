package defpackage;

import kotlinx.coroutines.sync.Mutex;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class h41 extends sn {
    public y4 p;
    public Mutex q;
    public /* synthetic */ Object r;
    public final /* synthetic */ y4 s;
    public int t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h41(y4 y4Var, sn snVar) {
        super(snVar);
        this.s = y4Var;
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        this.r = obj;
        this.t |= Integer.MIN_VALUE;
        return this.s.B(this);
    }
}
