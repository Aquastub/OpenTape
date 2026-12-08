package defpackage;

import android.content.Context;
import java.util.UUID;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ar1 implements Runnable {
    public final /* synthetic */ f81 p;
    public final /* synthetic */ UUID q;
    public final /* synthetic */ a60 r;
    public final /* synthetic */ Context s;
    public final /* synthetic */ br1 t;

    public ar1(br1 br1Var, f81 f81Var, UUID uuid, a60 a60Var, Context context) {
        this.t = br1Var;
        this.p = f81Var;
        this.q = uuid;
        this.r = a60Var;
        this.s = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            if (!(this.p.p instanceof n)) {
                String uuid = this.q.toString();
                ur1 k = ((wr1) this.t.c).k(uuid);
                if (k == null || tg1.a(k.b)) {
                    throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                }
                this.t.b.g(uuid, this.r);
                this.s.startService(nd1.b(this.s, qd.n(k), this.r));
            }
            this.p.h(null);
        } catch (Throwable th) {
            this.p.i(th);
        }
    }
}
