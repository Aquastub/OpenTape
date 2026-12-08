package defpackage;

import java.io.FileInputStream;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class f10 extends sn {
    public Object p;
    public FileInputStream q;
    public /* synthetic */ Object r;
    public final /* synthetic */ g10 s;
    public int t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f10(g10 g10Var, sn snVar) {
        super(snVar);
        this.s = g10Var;
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        this.r = obj;
        this.t |= Integer.MIN_VALUE;
        return g10.a(this.s, this);
    }
}
