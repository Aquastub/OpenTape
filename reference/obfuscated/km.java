package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.os.Handler;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryChargingProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$BatteryNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$NetworkStateProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy$StorageNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.UUID;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class km implements Runnable {
    public final /* synthetic */ int p;
    public Object q;
    public Object r;
    public Object s;

    public km(ir1 ir1Var, String str) {
        this.p = 3;
        this.r = ir1Var;
        this.s = str;
        this.q = new f81();
    }

    public ArrayList a() {
        int i;
        ArrayList arrayList;
        int i2;
        dr1 dr1Var;
        int i3;
        long j;
        long j2;
        int i4;
        boolean z;
        vr1 workSpecDao = ((ir1) this.r).c.workSpecDao();
        String str = (String) this.s;
        wr1 wr1Var = (wr1) workSpecDao;
        WorkDatabase_Impl workDatabase_Impl = wr1Var.a;
        z31 j3 = z31.j(1, "SELECT id, state, output, run_attempt_count, generation, required_network_type, requires_charging,requires_device_idle, requires_battery_not_low, requires_storage_not_low, trigger_content_update_delay, trigger_max_content_delay, content_uri_triggers, initial_delay, interval_duration, flex_duration, backoff_policy, backoff_delay_duration, last_enqueue_time, period_count, next_schedule_time_override, stop_reason FROM workspec WHERE id IN\n            (SELECT work_spec_id FROM worktag WHERE tag=?)");
        if (str == null) {
            j3.y0(1);
        } else {
            j3.a0(1, str);
        }
        workDatabase_Impl.assertNotSuspendingTransaction();
        workDatabase_Impl.beginTransaction();
        try {
            Cursor B = fu1.B(workDatabase_Impl, j3, true);
            try {
                HashMap hashMap = new HashMap();
                HashMap hashMap2 = new HashMap();
                while (true) {
                    i = 0;
                    if (!B.moveToNext()) {
                        break;
                    }
                    String string = B.getString(0);
                    if (((ArrayList) hashMap.get(string)) == null) {
                        hashMap.put(string, new ArrayList());
                    }
                    String string2 = B.getString(0);
                    if (((ArrayList) hashMap2.get(string2)) == null) {
                        hashMap2.put(string2, new ArrayList());
                    }
                }
                B.moveToPosition(-1);
                wr1Var.b(hashMap);
                wr1Var.a(hashMap2);
                ArrayList arrayList2 = new ArrayList(B.getCount());
                while (B.moveToNext()) {
                    String string3 = B.isNull(0) ? null : B.getString(0);
                    int U = vs.U(B.getInt(1));
                    oq a = oq.a(B.isNull(2) ? null : B.getBlob(2));
                    int i5 = B.getInt(3);
                    int i6 = B.getInt(4);
                    long j4 = B.getLong(13);
                    long j5 = B.getLong(14);
                    long j6 = B.getLong(15);
                    int R = vs.R(B.getInt(16));
                    long j7 = B.getLong(17);
                    long j8 = B.getLong(18);
                    int i7 = B.getInt(19);
                    long j9 = B.getLong(20);
                    int i8 = B.getInt(21);
                    ym ymVar = new ym(vs.S(B.getInt(5)), B.getInt(6) != 0, B.getInt(7) != 0, B.getInt(8) != 0, B.getInt(9) != 0, B.getLong(10), B.getLong(11), vs.z(B.isNull(12) ? null : B.getBlob(12)));
                    ArrayList arrayList3 = (ArrayList) hashMap.get(B.getString(0));
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    ArrayList arrayList4 = (ArrayList) hashMap2.get(B.getString(0));
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                    }
                    arrayList2.add(new tr1(string3, U, a, j4, j5, j6, ymVar, i5, R, j7, j8, i7, i6, j9, i8, arrayList3, arrayList4));
                }
                workDatabase_Impl.setTransactionSuccessful();
                B.close();
                j3.k();
                workDatabase_Impl.endTransaction();
                ur1.x.getClass();
                ArrayList arrayList5 = new ArrayList(hj.v0(arrayList2, 10));
                int size = arrayList2.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj = arrayList2.get(i9);
                    i9++;
                    tr1 tr1Var = (tr1) obj;
                    ArrayList arrayList6 = tr1Var.q;
                    oq oqVar = !arrayList6.isEmpty() ? (oq) arrayList6.get(i) : oq.c;
                    UUID fromString = UUID.fromString(tr1Var.a);
                    fromString.getClass();
                    int i10 = tr1Var.b;
                    HashSet hashSet = new HashSet(tr1Var.p);
                    oq oqVar2 = tr1Var.c;
                    oqVar.getClass();
                    int i11 = tr1Var.h;
                    int i12 = tr1Var.m;
                    ym ymVar2 = tr1Var.g;
                    long j10 = tr1Var.d;
                    long j11 = tr1Var.e;
                    int i13 = (j11 > 0L ? 1 : (j11 == 0L ? 0 : -1));
                    if (i13 != 0) {
                        arrayList = arrayList2;
                        i2 = size;
                        dr1Var = new dr1(j11, tr1Var.f);
                    } else {
                        arrayList = arrayList2;
                        i2 = size;
                        dr1Var = null;
                    }
                    int i14 = tr1Var.b;
                    if (i14 == 1) {
                        al1 al1Var = ur1.x;
                        if (i14 != 1 || i11 <= 0) {
                            i4 = i13;
                            z = false;
                        } else {
                            i4 = i13;
                            z = true;
                        }
                        j2 = xc.m(z, i11, tr1Var.i, tr1Var.j, tr1Var.k, tr1Var.l, i4 != 0, j10, tr1Var.f, j11, tr1Var.n);
                        i3 = i11;
                        j = j10;
                    } else {
                        i3 = i11;
                        j = j10;
                        j2 = Long.MAX_VALUE;
                    }
                    arrayList5.add(new er1(fromString, i10, hashSet, oqVar2, oqVar, i3, i12, ymVar2, j, dr1Var, j2, tr1Var.o));
                    arrayList2 = arrayList;
                    size = i2;
                    i = 0;
                }
                return arrayList5;
            } catch (Throwable th) {
                B.close();
                j3.k();
                throw th;
            }
        } catch (Throwable th2) {
            workDatabase_Impl.endTransaction();
            throw th2;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        switch (this.p) {
            case 0:
                BroadcastReceiver.PendingResult pendingResult = (BroadcastReceiver.PendingResult) this.s;
                Context context = (Context) this.r;
                Intent intent = (Intent) this.q;
                try {
                    boolean booleanExtra = intent.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
                    boolean booleanExtra2 = intent.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
                    boolean booleanExtra3 = intent.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
                    boolean booleanExtra4 = intent.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
                    cm0.e().a(ConstraintProxyUpdateReceiver.a, "Updating proxies: (BatteryNotLowProxy (" + booleanExtra + "), BatteryChargingProxy (" + booleanExtra2 + "), StorageNotLowProxy (" + booleanExtra3 + "), NetworkStateProxy (" + booleanExtra4 + "), ");
                    sv0.a(context, ConstraintProxy$BatteryNotLowProxy.class, booleanExtra);
                    sv0.a(context, ConstraintProxy$BatteryChargingProxy.class, booleanExtra2);
                    sv0.a(context, ConstraintProxy$StorageNotLowProxy.class, booleanExtra3);
                    sv0.a(context, ConstraintProxy$NetworkStateProxy.class, booleanExtra4);
                    return;
                } finally {
                    pendingResult.finish();
                }
            case 1:
                try {
                    obj = ((q50) this.q).call();
                } catch (Exception unused) {
                    obj = null;
                }
                ((Handler) this.s).post(new k2(10, this.r, obj, false));
                return;
            case 2:
                ((my0) this.q).h((xa1) this.r, (t9) this.s);
                return;
            default:
                f81 f81Var = (f81) this.q;
                try {
                    f81Var.h(a());
                    return;
                } catch (Throwable th) {
                    f81Var.i(th);
                    return;
                }
        }
    }

    public km(my0 my0Var, xa1 xa1Var, t9 t9Var) {
        this.p = 2;
        my0Var.getClass();
        this.q = my0Var;
        this.r = xa1Var;
        this.s = t9Var;
    }

    public /* synthetic */ km() {
        this.p = 1;
    }

    public km(Intent intent, Context context, BroadcastReceiver.PendingResult pendingResult) {
        this.p = 0;
        this.q = intent;
        this.r = context;
        this.s = pendingResult;
    }
}
