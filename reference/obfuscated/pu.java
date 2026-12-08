package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.SystemAlarmService;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class pu implements lu0 {
    public static final String D = cm0.i("DelayMetCommandHandler");
    public final xa1 A;
    public final lo B;
    public volatile fg0 C;
    public final Context p;
    public final int q;
    public final cr1 r;
    public final ld1 s;
    public final dp1 t;
    public final Object u;
    public int v;
    public final d71 w;
    public final v21 x;
    public PowerManager.WakeLock y;
    public boolean z;

    public pu(Context context, int i, ld1 ld1Var, xa1 xa1Var) {
        this.p = context;
        this.q = i;
        this.s = ld1Var;
        this.r = xa1Var.a;
        this.A = xa1Var;
        eh1 eh1Var = ld1Var.t.j;
        lr1 lr1Var = (lr1) ld1Var.q;
        this.w = lr1Var.a;
        this.x = lr1Var.d;
        this.B = lr1Var.b;
        this.t = new dp1(eh1Var);
        this.z = false;
        this.v = 0;
        this.u = new Object();
    }

    public static void a(pu puVar) {
        boolean z;
        int i = puVar.q;
        v21 v21Var = puVar.x;
        Context context = puVar.p;
        String str = D;
        ld1 ld1Var = puVar.s;
        cr1 cr1Var = puVar.r;
        String str2 = cr1Var.a;
        if (puVar.v >= 2) {
            cm0.e().a(str, "Already stopped work for " + str2);
            return;
        }
        puVar.v = 2;
        cm0.e().a(str, "Stopping work for WorkSpec " + str2);
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_STOP_WORK");
        vj.d(intent, cr1Var);
        v21Var.execute(new d9(ld1Var, intent, i, 2));
        my0 my0Var = ld1Var.s;
        String str3 = cr1Var.a;
        synchronized (my0Var.k) {
            z = my0Var.c(str3) != null;
        }
        if (!z) {
            cm0.e().a(str, "Processor does not have WorkSpec " + str2 + ". No need to reschedule");
            return;
        }
        cm0.e().a(str, "WorkSpec " + str2 + " needs to be rescheduled");
        Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent2.setAction("ACTION_SCHEDULE_WORK");
        vj.d(intent2, cr1Var);
        v21Var.execute(new d9(ld1Var, intent2, i, 2));
    }

    public static void b(pu puVar) {
        if (puVar.v != 0) {
            cm0.e().a(D, "Already started work for " + puVar.r);
            return;
        }
        puVar.v = 1;
        cm0.e().a(D, "onAllConstraintsMet for " + puVar.r);
        if (!puVar.s.s.h(puVar.A, null)) {
            puVar.c();
            return;
        }
        as1 as1Var = puVar.s.r;
        cr1 cr1Var = puVar.r;
        synchronized (as1Var.d) {
            cm0.e().a(as1.e, "Starting timer for " + cr1Var);
            as1Var.a(cr1Var);
            zr1 zr1Var = new zr1(as1Var, cr1Var);
            as1Var.b.put(cr1Var, zr1Var);
            as1Var.c.put(cr1Var, puVar);
            ((Handler) as1Var.a.q).postDelayed(zr1Var, 600000L);
        }
    }

    public final void c() {
        synchronized (this.u) {
            try {
                if (this.C != null) {
                    this.C.g(null);
                }
                this.s.r.a(this.r);
                PowerManager.WakeLock wakeLock = this.y;
                if (wakeLock != null && wakeLock.isHeld()) {
                    cm0.e().a(D, "Releasing wakelock " + this.y + "for WorkSpec " + this.r);
                    this.y.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.lu0
    public final void d(ur1 ur1Var, dn dnVar) {
        boolean z = dnVar instanceof bn;
        d71 d71Var = this.w;
        if (z) {
            d71Var.execute(new ou(this, 1));
        } else {
            d71Var.execute(new ou(this, 0));
        }
    }

    public final void e() {
        String str = this.r.a;
        Context context = this.p;
        StringBuilder w = ev.w(str, " (");
        w.append(this.q);
        w.append(")");
        this.y = fo1.a(context, w.toString());
        cm0 e = cm0.e();
        String str2 = D;
        e.a(str2, "Acquiring wakelock " + this.y + "for WorkSpec " + str);
        this.y.acquire();
        ur1 k = ((wr1) this.s.t.c.workSpecDao()).k(str);
        if (k == null) {
            this.w.execute(new ou(this, 0));
            return;
        }
        boolean b = k.b();
        this.z = b;
        if (b) {
            this.C = uq1.a(this.t, k, this.B, this);
            return;
        }
        cm0.e().a(str2, "No constraints for " + str);
        this.w.execute(new ou(this, 1));
    }

    public final void f(boolean z) {
        cm0 e = cm0.e();
        StringBuilder sb = new StringBuilder("onExecuted ");
        cr1 cr1Var = this.r;
        sb.append(cr1Var);
        sb.append(", ");
        sb.append(z);
        e.a(D, sb.toString());
        c();
        int i = this.q;
        ld1 ld1Var = this.s;
        v21 v21Var = this.x;
        Context context = this.p;
        if (z) {
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_SCHEDULE_WORK");
            vj.d(intent, cr1Var);
            v21Var.execute(new d9(ld1Var, intent, i, 2));
        }
        if (this.z) {
            Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent2.setAction("ACTION_CONSTRAINTS_CHANGED");
            v21Var.execute(new d9(ld1Var, intent2, i, 2));
        }
    }
}
