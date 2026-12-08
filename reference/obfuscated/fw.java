package defpackage;

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class fw implements gw {
    public final ScheduledFuture p;

    public fw(ScheduledFuture scheduledFuture) {
        this.p = scheduledFuture;
    }

    @Override // defpackage.gw
    public final void e() {
        this.p.cancel(false);
    }

    public final String toString() {
        return "DisposableFutureHandle[" + this.p + ']';
    }
}
