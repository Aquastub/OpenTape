package defpackage;

import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.SystemAlarmService;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class kd1 implements Runnable {
    public final /* synthetic */ int p;
    public final ld1 q;

    public /* synthetic */ kd1(ld1 ld1Var, int i) {
        this.p = i;
        this.q = ld1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        v21 v21Var;
        kd1 kd1Var;
        boolean isEmpty;
        boolean isEmpty2;
        switch (this.p) {
            case 0:
                synchronized (this.q.v) {
                    ld1 ld1Var = this.q;
                    ld1Var.w = (Intent) ld1Var.v.get(0);
                }
                Intent intent = this.q.w;
                if (intent != null) {
                    String action = intent.getAction();
                    int intExtra = this.q.w.getIntExtra("KEY_START_ID", 0);
                    cm0 e = cm0.e();
                    String str = ld1.z;
                    e.a(str, "Processing command " + this.q.w + ", " + intExtra);
                    PowerManager.WakeLock a = fo1.a(this.q.p, action + " (" + intExtra + ")");
                    int i = 1;
                    try {
                        cm0.e().a(str, "Acquiring operation wake lock (" + action + ") " + a);
                        a.acquire();
                        ld1 ld1Var2 = this.q;
                        ld1Var2.u.b(ld1Var2.w, intExtra, ld1Var2);
                        cm0.e().a(str, "Releasing operation wake lock (" + action + ") " + a);
                        a.release();
                        ld1 ld1Var3 = this.q;
                        v21Var = ((lr1) ld1Var3.q).d;
                        kd1Var = new kd1(ld1Var3, i);
                    } catch (Throwable th) {
                        try {
                            cm0 e2 = cm0.e();
                            String str2 = ld1.z;
                            e2.c(str2, "Unexpected error in onHandleIntent", th);
                            cm0.e().a(str2, "Releasing operation wake lock (" + action + ") " + a);
                            a.release();
                            ld1 ld1Var4 = this.q;
                            v21Var = ((lr1) ld1Var4.q).d;
                            kd1Var = new kd1(ld1Var4, i);
                        } catch (Throwable th2) {
                            cm0.e().a(ld1.z, "Releasing operation wake lock (" + action + ") " + a);
                            a.release();
                            ld1 ld1Var5 = this.q;
                            ((lr1) ld1Var5.q).d.execute(new kd1(ld1Var5, i));
                            throw th2;
                        }
                    }
                    v21Var.execute(kd1Var);
                    return;
                }
                return;
            default:
                ld1 ld1Var6 = this.q;
                cm0 e3 = cm0.e();
                String str3 = ld1.z;
                e3.a(str3, "Checking if commands are complete.");
                ld1.c();
                synchronized (ld1Var6.v) {
                    try {
                        if (ld1Var6.w != null) {
                            cm0.e().a(str3, "Removing command " + ld1Var6.w);
                            if (!((Intent) ld1Var6.v.remove(0)).equals(ld1Var6.w)) {
                                throw new IllegalStateException("Dequeue-d command is not the first.");
                            }
                            ld1Var6.w = null;
                        }
                        d71 d71Var = ((lr1) ld1Var6.q).a;
                        vj vjVar = ld1Var6.u;
                        synchronized (vjVar.r) {
                            isEmpty = vjVar.q.isEmpty();
                        }
                        if (isEmpty && ld1Var6.v.isEmpty()) {
                            synchronized (d71Var.t) {
                                isEmpty2 = d71Var.r.isEmpty();
                            }
                            if (isEmpty2) {
                                cm0.e().a(str3, "No more commands & intents.");
                                SystemAlarmService systemAlarmService = ld1Var6.x;
                                if (systemAlarmService != null) {
                                    systemAlarmService.a();
                                }
                            }
                        }
                        if (!ld1Var6.v.isEmpty()) {
                            ld1Var6.d();
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return;
        }
    }
}
