package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class vj implements zz {
    public static final String u = cm0.i("CommandHandler");
    public final Context p;
    public final HashMap q = new HashMap();
    public final Object r = new Object();
    public final qi s;
    public final n8 t;

    public vj(Context context, hz0 hz0Var, n8 n8Var) {
        this.p = context;
        this.s = hz0Var;
        this.t = n8Var;
    }

    public static cr1 c(Intent intent) {
        return new cr1(intent.getStringExtra("KEY_WORKSPEC_ID"), intent.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    public static void d(Intent intent, cr1 cr1Var) {
        intent.putExtra("KEY_WORKSPEC_ID", cr1Var.a);
        intent.putExtra("KEY_WORKSPEC_GENERATION", cr1Var.b);
    }

    @Override // defpackage.zz
    public final void a(cr1 cr1Var, boolean z) {
        synchronized (this.r) {
            try {
                pu puVar = (pu) this.q.remove(cr1Var);
                this.t.S(cr1Var);
                if (puVar != null) {
                    puVar.f(z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(Intent intent, int i, ld1 ld1Var) {
        List<xa1> list;
        String action = intent.getAction();
        int i2 = 2;
        int i3 = 0;
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            cm0.e().a(u, "Handling constraints changed " + intent);
            Context context = this.p;
            an anVar = new an(context, this.s, i, ld1Var);
            ArrayList g = ((wr1) ld1Var.t.c.workSpecDao()).g();
            String str = jm.a;
            int size = g.size();
            boolean z = false;
            boolean z2 = false;
            boolean z3 = false;
            boolean z4 = false;
            int i4 = 0;
            while (i4 < size) {
                Object obj = g.get(i4);
                i4++;
                ym ymVar = ((ur1) obj).j;
                z |= ymVar.d;
                z2 |= ymVar.b;
                z3 |= ymVar.e;
                z4 |= ymVar.a != 1;
                if (z && z2 && z3 && z4) {
                    break;
                }
            }
            String str2 = ConstraintProxyUpdateReceiver.a;
            Intent intent2 = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
            intent2.setComponent(new ComponentName(context, (Class<?>) ConstraintProxyUpdateReceiver.class));
            intent2.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z2).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z3).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z4);
            context.sendBroadcast(intent2);
            ArrayList arrayList = new ArrayList(g.size());
            ((hz0) anVar.a).getClass();
            long currentTimeMillis = System.currentTimeMillis();
            int size2 = g.size();
            int i5 = 0;
            while (i5 < size2) {
                Object obj2 = g.get(i5);
                i5++;
                ur1 ur1Var = (ur1) obj2;
                if (currentTimeMillis >= ur1Var.a() && (!ur1Var.b() || anVar.c.c(ur1Var))) {
                    arrayList.add(ur1Var);
                }
            }
            int size3 = arrayList.size();
            while (i3 < size3) {
                Object obj3 = arrayList.get(i3);
                i3++;
                ur1 ur1Var2 = (ur1) obj3;
                String str3 = ur1Var2.a;
                cr1 n = qd.n(ur1Var2);
                Intent intent3 = new Intent(context, (Class<?>) SystemAlarmService.class);
                intent3.setAction("ACTION_DELAY_MET");
                d(intent3, n);
                cm0.e().a(an.d, "Creating a delay_met command for workSpec with id (" + str3 + ")");
                ((lr1) ld1Var.q).d.execute(new d9(ld1Var, intent3, anVar.b, i2));
            }
            return;
        }
        if ("ACTION_RESCHEDULE".equals(action)) {
            cm0.e().a(u, "Handling reschedule " + intent + ", " + i);
            ld1Var.t.e();
            return;
        }
        Bundle extras = intent.getExtras();
        String[] strArr = {"KEY_WORKSPEC_ID"};
        if (extras == null || extras.isEmpty() || extras.get(strArr[0]) == null) {
            cm0.e().b(u, "Invalid request for " + action + " , requires KEY_WORKSPEC_ID .");
            return;
        }
        if ("ACTION_SCHEDULE_WORK".equals(action)) {
            Context context2 = this.p;
            cr1 c = c(intent);
            cm0 e = cm0.e();
            String str4 = u;
            e.a(str4, "Handling schedule work for " + c);
            WorkDatabase workDatabase = ld1Var.t.c;
            workDatabase.beginTransaction();
            try {
                ur1 k = ((wr1) workDatabase.workSpecDao()).k(c.a);
                if (k == null) {
                    cm0.e().j(str4, "Skipping scheduling " + c + " because it's no longer in the DB");
                    return;
                }
                if (tg1.a(k.b)) {
                    cm0.e().j(str4, "Skipping scheduling " + c + "because it is finished.");
                    return;
                }
                long a = k.a();
                if (k.b()) {
                    cm0.e().a(str4, "Opportunistically setting an alarm for " + c + "at " + a);
                    c5.b(context2, workDatabase, c, a);
                    Intent intent4 = new Intent(context2, (Class<?>) SystemAlarmService.class);
                    intent4.setAction("ACTION_CONSTRAINTS_CHANGED");
                    ((lr1) ld1Var.q).d.execute(new d9(ld1Var, intent4, i, i2));
                } else {
                    cm0.e().a(str4, "Setting up Alarms for " + c + "at " + a);
                    c5.b(context2, workDatabase, c, a);
                }
                workDatabase.setTransactionSuccessful();
                return;
            } finally {
                workDatabase.endTransaction();
            }
        }
        if ("ACTION_DELAY_MET".equals(action)) {
            synchronized (this.r) {
                try {
                    cr1 c2 = c(intent);
                    cm0 e2 = cm0.e();
                    String str5 = u;
                    e2.a(str5, "Handing delay met for " + c2);
                    if (this.q.containsKey(c2)) {
                        cm0.e().a(str5, "WorkSpec " + c2 + " is is already being handled for ACTION_DELAY_MET");
                    } else {
                        pu puVar = new pu(this.p, i, ld1Var, this.t.Z(c2));
                        this.q.put(c2, puVar);
                        puVar.e();
                    }
                } finally {
                }
            }
            return;
        }
        if (!"ACTION_STOP_WORK".equals(action)) {
            if (!"ACTION_EXECUTION_COMPLETED".equals(action)) {
                cm0.e().j(u, "Ignoring intent " + intent);
                return;
            }
            cr1 c3 = c(intent);
            boolean z5 = intent.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
            cm0.e().a(u, "Handling onExecutionCompleted " + intent + ", " + i);
            a(c3, z5);
            return;
        }
        n8 n8Var = this.t;
        Bundle extras2 = intent.getExtras();
        String string = extras2.getString("KEY_WORKSPEC_ID");
        if (extras2.containsKey("KEY_WORKSPEC_GENERATION")) {
            int i6 = extras2.getInt("KEY_WORKSPEC_GENERATION");
            ArrayList arrayList2 = new ArrayList(1);
            xa1 S = n8Var.S(new cr1(string, i6));
            list = arrayList2;
            if (S != null) {
                arrayList2.add(S);
                list = arrayList2;
            }
        } else {
            list = n8Var.T(string);
        }
        for (xa1 xa1Var : list) {
            cm0.e().a(u, "Handing stopWork work for " + string);
            fr1 fr1Var = ld1Var.y;
            fr1Var.getClass();
            xa1Var.getClass();
            fr1Var.c(xa1Var, -512);
            cr1 cr1Var = xa1Var.a;
            Context context3 = this.p;
            WorkDatabase workDatabase2 = ld1Var.t.c;
            String str6 = c5.a;
            y4 y4Var = (y4) workDatabase2.systemIdInfoDao();
            qd1 u2 = y4Var.u(cr1Var);
            if (u2 != null) {
                c5.a(context3, cr1Var, u2.c);
                cm0.e().a(c5.a, "Removing SystemIdInfo for workSpecId (" + cr1Var + ")");
                String str7 = cr1Var.a;
                int i7 = cr1Var.b;
                WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) y4Var.p;
                workDatabase_Impl.assertNotSuspendingTransaction();
                sd1 sd1Var = (sd1) y4Var.r;
                zc1 acquire = sd1Var.acquire();
                if (str7 == null) {
                    acquire.y0(1);
                } else {
                    acquire.a0(1, str7);
                }
                acquire.j0(2, i7);
                workDatabase_Impl.beginTransaction();
                try {
                    acquire.v();
                    workDatabase_Impl.setTransactionSuccessful();
                } finally {
                    workDatabase_Impl.endTransaction();
                    sd1Var.release(acquire);
                }
            }
            ld1Var.a(cr1Var, false);
        }
    }
}
