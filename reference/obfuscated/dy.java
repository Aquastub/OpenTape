package defpackage;

import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class dy extends qd {
    public final /* synthetic */ qd p;
    public final /* synthetic */ ThreadPoolExecutor q;

    public dy(qd qdVar, ThreadPoolExecutor threadPoolExecutor) {
        this.p = qdVar;
        this.q = threadPoolExecutor;
    }

    @Override // defpackage.qd
    public final void x(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.q;
        try {
            this.p.x(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // defpackage.qd
    public final void y(y4 y4Var) {
        ThreadPoolExecutor threadPoolExecutor = this.q;
        try {
            this.p.y(y4Var);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
