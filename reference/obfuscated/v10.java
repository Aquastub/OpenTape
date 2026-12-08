package defpackage;

import java.io.FileOutputStream;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class v10 extends sn {
    public FileOutputStream p;
    public FileOutputStream q;
    public /* synthetic */ Object r;
    public final /* synthetic */ w10 s;
    public int t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v10(w10 w10Var, sn snVar) {
        super(snVar);
        this.s = w10Var;
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        this.r = obj;
        this.t |= Integer.MIN_VALUE;
        return this.s.b(null, this);
    }
}
