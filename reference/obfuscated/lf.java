package defpackage;

import java.util.concurrent.ScheduledFuture;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class lf implements mf {
    public final /* synthetic */ int p;
    public final Object q;

    public /* synthetic */ lf(Object obj, int i) {
        this.p = i;
        this.q = obj;
    }

    @Override // defpackage.mf
    public final void a(Throwable th) {
        int i = this.p;
        Object obj = this.q;
        switch (i) {
            case 0:
                ((ScheduledFuture) obj).cancel(false);
                break;
            case 1:
                ((o80) obj).invoke(th);
                break;
            default:
                ((gw) obj).e();
                break;
        }
    }

    public final String toString() {
        int i = this.p;
        Object obj = this.q;
        switch (i) {
            case 0:
                return "CancelFutureOnCancel[" + ((ScheduledFuture) obj) + ']';
            case 1:
                return "CancelHandler.UserSupplied[" + ((o80) obj).getClass().getSimpleName() + '@' + vs.J(this) + ']';
            default:
                return "DisposeOnCancel[" + ((gw) obj) + ']';
        }
    }
}
