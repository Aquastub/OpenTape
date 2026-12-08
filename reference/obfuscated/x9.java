package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class x9 implements Executor {
    public final /* synthetic */ int p;

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        switch (this.p) {
            case 0:
                y9.M().g.h.execute(runnable);
                break;
            default:
                runnable.run();
                break;
        }
    }
}
