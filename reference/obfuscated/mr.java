package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class mr extends sn {
    public Object p;
    public Object q;
    public Serializable r;
    public w11 s;
    public boolean t;
    public int u;
    public /* synthetic */ Object v;
    public final /* synthetic */ rr w;
    public int x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mr(rr rrVar, sn snVar) {
        super(snVar);
        this.w = rrVar;
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        this.v = obj;
        this.x |= Integer.MIN_VALUE;
        return rr.f(this.w, false, this);
    }
}
