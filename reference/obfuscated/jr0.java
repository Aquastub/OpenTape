package defpackage;

import java.io.FileInputStream;
import java.nio.channels.FileLock;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class jr0 extends sn {
    public xr0 p;
    public FileInputStream q;
    public FileLock r;
    public boolean s;
    public /* synthetic */ Object t;
    public final /* synthetic */ kr0 u;
    public int v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jr0(kr0 kr0Var, sn snVar) {
        super(snVar);
        this.u = kr0Var;
    }

    @Override // defpackage.nb
    public final Object invokeSuspend(Object obj) {
        this.t = obj;
        this.v |= Integer.MIN_VALUE;
        return this.u.c(null, this);
    }
}
