package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.SystemAlarmService;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class c5 {
    public static final String a = cm0.i("Alarms");

    public static void a(Context context, cr1 cr1Var, int i) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        String str = vj.u;
        Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_DELAY_MET");
        vj.d(intent, cr1Var);
        PendingIntent service = PendingIntent.getService(context, i, intent, 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        cm0.e().a(a, "Cancelling existing alarm with (workSpecId, systemId) (" + cr1Var + ", " + i + ")");
        alarmManager.cancel(service);
    }

    public static void b(Context context, WorkDatabase workDatabase, cr1 cr1Var, long j) {
        y4 y4Var = (y4) workDatabase.systemIdInfoDao();
        qd1 u = y4Var.u(cr1Var);
        if (u != null) {
            int i = u.c;
            a(context, cr1Var, i);
            AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
            String str = vj.u;
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_DELAY_MET");
            vj.d(intent, cr1Var);
            PendingIntent service = PendingIntent.getService(context, i, intent, 201326592);
            if (alarmManager != null) {
                b5.a(alarmManager, 0, j, service);
                return;
            }
            return;
        }
        Object runInTransaction = workDatabase.runInTransaction(new el(new gd0(workDatabase, 0), 1));
        runInTransaction.getClass();
        int intValue = ((Number) runInTransaction).intValue();
        y4Var.w(new qd1(cr1Var.a, cr1Var.b, intValue));
        AlarmManager alarmManager2 = (AlarmManager) context.getSystemService("alarm");
        String str2 = vj.u;
        Intent intent2 = new Intent(context, (Class<?>) SystemAlarmService.class);
        intent2.setAction("ACTION_DELAY_MET");
        vj.d(intent2, cr1Var);
        PendingIntent service2 = PendingIntent.getService(context, intValue, intent2, 201326592);
        if (alarmManager2 != null) {
            b5.a(alarmManager2, 0, j, service2);
        }
    }
}
