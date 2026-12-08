package defpackage;

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class gi0 extends sn {
    public ct p;
    public e q;
    public LinkedHashMap r;
    public String s;
    public /* synthetic */ Object t;
    public final /* synthetic */ e u;
    public int v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gi0(e eVar, nb nbVar) {
        super(nbVar);
        this.u = eVar;
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        this.t = obj;
        this.v |= Integer.MIN_VALUE;
        return e.a(this.u, null, this);
    }
}
