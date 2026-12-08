package defpackage;

import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class fl0 implements o80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;

    public /* synthetic */ fl0(Object obj, int i) {
        this.p = i;
        this.q = obj;
    }

    @Override // defpackage.o80
    public final Object invoke(Object obj) {
        int i = this.p;
        ak1 ak1Var = ak1.a;
        Object obj2 = this.q;
        switch (i) {
            case 0:
                ((ListenableFuture) obj2).cancel(false);
                break;
            default:
                ((tf) obj2).resumeWith(ak1Var);
                break;
        }
        return ak1Var;
    }
}
