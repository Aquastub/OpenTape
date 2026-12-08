package defpackage;

import android.database.Cursor;
import android.os.CancellationSignal;
import androidx.work.impl.WorkDatabase_Impl;
import com.google.ads.mediation.facebook.FacebookMediationAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class wr1 implements vr1 {
    public final WorkDatabase_Impl a;
    public final av b;
    public final sd1 c;
    public final sd1 d;
    public final sd1 e;
    public final sd1 f;
    public final sd1 g;
    public final sd1 h;
    public final sd1 i;
    public final sd1 j;
    public final sd1 k;
    public final sd1 l;
    public final sd1 m;
    public final sd1 n;

    public wr1(WorkDatabase_Impl workDatabase_Impl) {
        this.a = workDatabase_Impl;
        int i = 5;
        this.b = new av(workDatabase_Impl, i);
        new sd1(workDatabase_Impl, 12);
        this.c = new sd1(workDatabase_Impl, 13);
        this.d = new sd1(workDatabase_Impl, 14);
        this.e = new sd1(workDatabase_Impl, 15);
        this.f = new sd1(workDatabase_Impl, 16);
        this.g = new sd1(workDatabase_Impl, 17);
        this.h = new sd1(workDatabase_Impl, 18);
        this.i = new sd1(workDatabase_Impl, 19);
        this.j = new sd1(workDatabase_Impl, 4);
        new sd1(workDatabase_Impl, i);
        this.k = new sd1(workDatabase_Impl, 6);
        this.l = new sd1(workDatabase_Impl, 7);
        this.m = new sd1(workDatabase_Impl, 8);
        new sd1(workDatabase_Impl, 9);
        new sd1(workDatabase_Impl, 10);
        this.n = new sd1(workDatabase_Impl, 11);
    }

    public final void a(HashMap hashMap) {
        int i;
        Set<String> keySet = hashMap.keySet();
        if (keySet.isEmpty()) {
            return;
        }
        if (hashMap.size() > 999) {
            HashMap hashMap2 = new HashMap(999);
            loop0: while (true) {
                i = 0;
                for (String str : keySet) {
                    hashMap2.put(str, (ArrayList) hashMap.get(str));
                    i++;
                    if (i == 999) {
                        break;
                    }
                }
                a(hashMap2);
                hashMap2 = new HashMap(999);
            }
            if (i > 0) {
                a(hashMap2);
                return;
            }
            return;
        }
        StringBuilder sb = new StringBuilder("SELECT `progress`,`work_spec_id` FROM `WorkProgress` WHERE `work_spec_id` IN (");
        int size = keySet.size();
        for (int i2 = 0; i2 < size; i2++) {
            sb.append("?");
            if (i2 < size - 1) {
                sb.append(",");
            }
        }
        sb.append(")");
        z31 j = z31.j(size, sb.toString());
        int i3 = 1;
        for (String str2 : keySet) {
            if (str2 == null) {
                j.y0(i3);
            } else {
                j.a0(i3, str2);
            }
            i3++;
        }
        Cursor query = this.a.query(j, (CancellationSignal) null);
        try {
            int v = kr1.v(query, "work_spec_id");
            if (v == -1) {
                return;
            }
            while (query.moveToNext()) {
                ArrayList arrayList = (ArrayList) hashMap.get(query.getString(v));
                if (arrayList != null) {
                    arrayList.add(oq.a(query.isNull(0) ? null : query.getBlob(0)));
                }
            }
        } finally {
            query.close();
        }
    }

    public final void b(HashMap hashMap) {
        int i;
        Set<String> keySet = hashMap.keySet();
        if (keySet.isEmpty()) {
            return;
        }
        if (hashMap.size() > 999) {
            HashMap hashMap2 = new HashMap(999);
            loop0: while (true) {
                i = 0;
                for (String str : keySet) {
                    hashMap2.put(str, (ArrayList) hashMap.get(str));
                    i++;
                    if (i == 999) {
                        break;
                    }
                }
                b(hashMap2);
                hashMap2 = new HashMap(999);
            }
            if (i > 0) {
                b(hashMap2);
                return;
            }
            return;
        }
        StringBuilder sb = new StringBuilder("SELECT `tag`,`work_spec_id` FROM `WorkTag` WHERE `work_spec_id` IN (");
        int size = keySet.size();
        for (int i2 = 0; i2 < size; i2++) {
            sb.append("?");
            if (i2 < size - 1) {
                sb.append(",");
            }
        }
        sb.append(")");
        z31 j = z31.j(size, sb.toString());
        int i3 = 1;
        for (String str2 : keySet) {
            if (str2 == null) {
                j.y0(i3);
            } else {
                j.a0(i3, str2);
            }
            i3++;
        }
        Cursor query = this.a.query(j, (CancellationSignal) null);
        try {
            int v = kr1.v(query, "work_spec_id");
            if (v == -1) {
                return;
            }
            while (query.moveToNext()) {
                ArrayList arrayList = (ArrayList) hashMap.get(query.getString(v));
                if (arrayList != null) {
                    arrayList.add(query.isNull(0) ? null : query.getString(0));
                }
            }
        } finally {
            query.close();
        }
    }

    public final ArrayList c() {
        z31 z31Var;
        z31 j = z31.j(1, "SELECT * FROM workspec WHERE state=0 ORDER BY last_enqueue_time LIMIT ?");
        j.j0(1, 200L);
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor query = workDatabase_Impl.query(j, (CancellationSignal) null);
        try {
            int w = kr1.w(query, FacebookMediationAdapter.KEY_ID);
            int w2 = kr1.w(query, "state");
            int w3 = kr1.w(query, "worker_class_name");
            int w4 = kr1.w(query, "input_merger_class_name");
            int w5 = kr1.w(query, "input");
            int w6 = kr1.w(query, "output");
            int w7 = kr1.w(query, "initial_delay");
            int w8 = kr1.w(query, "interval_duration");
            int w9 = kr1.w(query, "flex_duration");
            int w10 = kr1.w(query, "run_attempt_count");
            int w11 = kr1.w(query, "backoff_policy");
            int w12 = kr1.w(query, "backoff_delay_duration");
            int w13 = kr1.w(query, "last_enqueue_time");
            int w14 = kr1.w(query, "minimum_retention_duration");
            z31Var = j;
            try {
                int w15 = kr1.w(query, "schedule_requested_at");
                int w16 = kr1.w(query, "run_in_foreground");
                int w17 = kr1.w(query, "out_of_quota_policy");
                int w18 = kr1.w(query, "period_count");
                int w19 = kr1.w(query, "generation");
                int w20 = kr1.w(query, "next_schedule_time_override");
                int w21 = kr1.w(query, "next_schedule_time_override_generation");
                int w22 = kr1.w(query, "stop_reason");
                int w23 = kr1.w(query, "required_network_type");
                int w24 = kr1.w(query, "requires_charging");
                int w25 = kr1.w(query, "requires_device_idle");
                int w26 = kr1.w(query, "requires_battery_not_low");
                int w27 = kr1.w(query, "requires_storage_not_low");
                int w28 = kr1.w(query, "trigger_content_update_delay");
                int w29 = kr1.w(query, "trigger_max_content_delay");
                int w30 = kr1.w(query, "content_uri_triggers");
                int i = w14;
                ArrayList arrayList = new ArrayList(query.getCount());
                while (query.moveToNext()) {
                    String string = query.isNull(w) ? null : query.getString(w);
                    int U = vs.U(query.getInt(w2));
                    String string2 = query.isNull(w3) ? null : query.getString(w3);
                    String string3 = query.isNull(w4) ? null : query.getString(w4);
                    oq a = oq.a(query.isNull(w5) ? null : query.getBlob(w5));
                    oq a2 = oq.a(query.isNull(w6) ? null : query.getBlob(w6));
                    long j2 = query.getLong(w7);
                    long j3 = query.getLong(w8);
                    long j4 = query.getLong(w9);
                    int i2 = query.getInt(w10);
                    int R = vs.R(query.getInt(w11));
                    long j5 = query.getLong(w12);
                    long j6 = query.getLong(w13);
                    int i3 = i;
                    long j7 = query.getLong(i3);
                    int i4 = w13;
                    int i5 = w15;
                    long j8 = query.getLong(i5);
                    w15 = i5;
                    int i6 = w16;
                    boolean z = query.getInt(i6) != 0;
                    w16 = i6;
                    int i7 = w17;
                    int T = vs.T(query.getInt(i7));
                    w17 = i7;
                    int i8 = w18;
                    int i9 = query.getInt(i8);
                    w18 = i8;
                    int i10 = w19;
                    int i11 = query.getInt(i10);
                    w19 = i10;
                    int i12 = w20;
                    long j9 = query.getLong(i12);
                    w20 = i12;
                    int i13 = w21;
                    int i14 = query.getInt(i13);
                    w21 = i13;
                    int i15 = w22;
                    int i16 = query.getInt(i15);
                    w22 = i15;
                    int i17 = w23;
                    int S = vs.S(query.getInt(i17));
                    w23 = i17;
                    int i18 = w24;
                    boolean z2 = query.getInt(i18) != 0;
                    w24 = i18;
                    int i19 = w25;
                    boolean z3 = query.getInt(i19) != 0;
                    w25 = i19;
                    int i20 = w26;
                    boolean z4 = query.getInt(i20) != 0;
                    w26 = i20;
                    int i21 = w27;
                    boolean z5 = query.getInt(i21) != 0;
                    w27 = i21;
                    int i22 = w28;
                    long j10 = query.getLong(i22);
                    w28 = i22;
                    int i23 = w29;
                    long j11 = query.getLong(i23);
                    w29 = i23;
                    int i24 = w30;
                    w30 = i24;
                    arrayList.add(new ur1(string, U, string2, string3, a, a2, j2, j3, j4, new ym(S, z2, z3, z4, z5, j10, j11, vs.z(query.isNull(i24) ? null : query.getBlob(i24))), i2, R, j5, j6, j7, j8, z, T, i9, i11, j9, i14, i16));
                    w13 = i4;
                    i = i3;
                }
                query.close();
                z31Var.k();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                query.close();
                z31Var.k();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            z31Var = j;
        }
    }

    public final ArrayList d(int i) {
        z31 z31Var;
        z31 j = z31.j(1, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY last_enqueue_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND LENGTH(content_uri_triggers)=0 AND state NOT IN (2, 3, 5))");
        j.j0(1, i);
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor query = workDatabase_Impl.query(j, (CancellationSignal) null);
        try {
            int w = kr1.w(query, FacebookMediationAdapter.KEY_ID);
            int w2 = kr1.w(query, "state");
            int w3 = kr1.w(query, "worker_class_name");
            int w4 = kr1.w(query, "input_merger_class_name");
            int w5 = kr1.w(query, "input");
            int w6 = kr1.w(query, "output");
            int w7 = kr1.w(query, "initial_delay");
            int w8 = kr1.w(query, "interval_duration");
            int w9 = kr1.w(query, "flex_duration");
            int w10 = kr1.w(query, "run_attempt_count");
            int w11 = kr1.w(query, "backoff_policy");
            int w12 = kr1.w(query, "backoff_delay_duration");
            int w13 = kr1.w(query, "last_enqueue_time");
            int w14 = kr1.w(query, "minimum_retention_duration");
            z31Var = j;
            try {
                int w15 = kr1.w(query, "schedule_requested_at");
                int w16 = kr1.w(query, "run_in_foreground");
                int w17 = kr1.w(query, "out_of_quota_policy");
                int w18 = kr1.w(query, "period_count");
                int w19 = kr1.w(query, "generation");
                int w20 = kr1.w(query, "next_schedule_time_override");
                int w21 = kr1.w(query, "next_schedule_time_override_generation");
                int w22 = kr1.w(query, "stop_reason");
                int w23 = kr1.w(query, "required_network_type");
                int w24 = kr1.w(query, "requires_charging");
                int w25 = kr1.w(query, "requires_device_idle");
                int w26 = kr1.w(query, "requires_battery_not_low");
                int w27 = kr1.w(query, "requires_storage_not_low");
                int w28 = kr1.w(query, "trigger_content_update_delay");
                int w29 = kr1.w(query, "trigger_max_content_delay");
                int w30 = kr1.w(query, "content_uri_triggers");
                int i2 = w14;
                ArrayList arrayList = new ArrayList(query.getCount());
                while (query.moveToNext()) {
                    String string = query.isNull(w) ? null : query.getString(w);
                    int U = vs.U(query.getInt(w2));
                    String string2 = query.isNull(w3) ? null : query.getString(w3);
                    String string3 = query.isNull(w4) ? null : query.getString(w4);
                    oq a = oq.a(query.isNull(w5) ? null : query.getBlob(w5));
                    oq a2 = oq.a(query.isNull(w6) ? null : query.getBlob(w6));
                    long j2 = query.getLong(w7);
                    long j3 = query.getLong(w8);
                    long j4 = query.getLong(w9);
                    int i3 = query.getInt(w10);
                    int R = vs.R(query.getInt(w11));
                    long j5 = query.getLong(w12);
                    long j6 = query.getLong(w13);
                    int i4 = i2;
                    long j7 = query.getLong(i4);
                    int i5 = w13;
                    int i6 = w15;
                    long j8 = query.getLong(i6);
                    w15 = i6;
                    int i7 = w16;
                    boolean z = query.getInt(i7) != 0;
                    w16 = i7;
                    int i8 = w17;
                    int T = vs.T(query.getInt(i8));
                    w17 = i8;
                    int i9 = w18;
                    int i10 = query.getInt(i9);
                    w18 = i9;
                    int i11 = w19;
                    int i12 = query.getInt(i11);
                    w19 = i11;
                    int i13 = w20;
                    long j9 = query.getLong(i13);
                    w20 = i13;
                    int i14 = w21;
                    int i15 = query.getInt(i14);
                    w21 = i14;
                    int i16 = w22;
                    int i17 = query.getInt(i16);
                    w22 = i16;
                    int i18 = w23;
                    int S = vs.S(query.getInt(i18));
                    w23 = i18;
                    int i19 = w24;
                    boolean z2 = query.getInt(i19) != 0;
                    w24 = i19;
                    int i20 = w25;
                    boolean z3 = query.getInt(i20) != 0;
                    w25 = i20;
                    int i21 = w26;
                    boolean z4 = query.getInt(i21) != 0;
                    w26 = i21;
                    int i22 = w27;
                    boolean z5 = query.getInt(i22) != 0;
                    w27 = i22;
                    int i23 = w28;
                    long j10 = query.getLong(i23);
                    w28 = i23;
                    int i24 = w29;
                    long j11 = query.getLong(i24);
                    w29 = i24;
                    int i25 = w30;
                    w30 = i25;
                    arrayList.add(new ur1(string, U, string2, string3, a, a2, j2, j3, j4, new ym(S, z2, z3, z4, z5, j10, j11, vs.z(query.isNull(i25) ? null : query.getBlob(i25))), i3, R, j5, j6, j7, j8, z, T, i10, i12, j9, i15, i17));
                    w13 = i5;
                    i2 = i4;
                }
                query.close();
                z31Var.k();
                return arrayList;
            } catch (Throwable th) {
                th = th;
                query.close();
                z31Var.k();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            z31Var = j;
        }
    }

    public final ArrayList e() {
        z31 z31Var;
        int w;
        int w2;
        int w3;
        int w4;
        int w5;
        int w6;
        int w7;
        int w8;
        int w9;
        int w10;
        int w11;
        int w12;
        int w13;
        int w14;
        z31 j = z31.j(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 AND LENGTH(content_uri_triggers)<>0 ORDER BY last_enqueue_time");
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor query = workDatabase_Impl.query(j, (CancellationSignal) null);
        try {
            w = kr1.w(query, FacebookMediationAdapter.KEY_ID);
            w2 = kr1.w(query, "state");
            w3 = kr1.w(query, "worker_class_name");
            w4 = kr1.w(query, "input_merger_class_name");
            w5 = kr1.w(query, "input");
            w6 = kr1.w(query, "output");
            w7 = kr1.w(query, "initial_delay");
            w8 = kr1.w(query, "interval_duration");
            w9 = kr1.w(query, "flex_duration");
            w10 = kr1.w(query, "run_attempt_count");
            w11 = kr1.w(query, "backoff_policy");
            w12 = kr1.w(query, "backoff_delay_duration");
            w13 = kr1.w(query, "last_enqueue_time");
            w14 = kr1.w(query, "minimum_retention_duration");
            z31Var = j;
        } catch (Throwable th) {
            th = th;
            z31Var = j;
        }
        try {
            int w15 = kr1.w(query, "schedule_requested_at");
            int w16 = kr1.w(query, "run_in_foreground");
            int w17 = kr1.w(query, "out_of_quota_policy");
            int w18 = kr1.w(query, "period_count");
            int w19 = kr1.w(query, "generation");
            int w20 = kr1.w(query, "next_schedule_time_override");
            int w21 = kr1.w(query, "next_schedule_time_override_generation");
            int w22 = kr1.w(query, "stop_reason");
            int w23 = kr1.w(query, "required_network_type");
            int w24 = kr1.w(query, "requires_charging");
            int w25 = kr1.w(query, "requires_device_idle");
            int w26 = kr1.w(query, "requires_battery_not_low");
            int w27 = kr1.w(query, "requires_storage_not_low");
            int w28 = kr1.w(query, "trigger_content_update_delay");
            int w29 = kr1.w(query, "trigger_max_content_delay");
            int w30 = kr1.w(query, "content_uri_triggers");
            int i = w14;
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                String string = query.isNull(w) ? null : query.getString(w);
                int U = vs.U(query.getInt(w2));
                String string2 = query.isNull(w3) ? null : query.getString(w3);
                String string3 = query.isNull(w4) ? null : query.getString(w4);
                oq a = oq.a(query.isNull(w5) ? null : query.getBlob(w5));
                oq a2 = oq.a(query.isNull(w6) ? null : query.getBlob(w6));
                long j2 = query.getLong(w7);
                long j3 = query.getLong(w8);
                long j4 = query.getLong(w9);
                int i2 = query.getInt(w10);
                int R = vs.R(query.getInt(w11));
                long j5 = query.getLong(w12);
                long j6 = query.getLong(w13);
                int i3 = i;
                long j7 = query.getLong(i3);
                int i4 = w13;
                int i5 = w15;
                long j8 = query.getLong(i5);
                w15 = i5;
                int i6 = w16;
                boolean z = query.getInt(i6) != 0;
                w16 = i6;
                int i7 = w17;
                int T = vs.T(query.getInt(i7));
                w17 = i7;
                int i8 = w18;
                int i9 = query.getInt(i8);
                w18 = i8;
                int i10 = w19;
                int i11 = query.getInt(i10);
                w19 = i10;
                int i12 = w20;
                long j9 = query.getLong(i12);
                w20 = i12;
                int i13 = w21;
                int i14 = query.getInt(i13);
                w21 = i13;
                int i15 = w22;
                int i16 = query.getInt(i15);
                w22 = i15;
                int i17 = w23;
                int S = vs.S(query.getInt(i17));
                w23 = i17;
                int i18 = w24;
                boolean z2 = query.getInt(i18) != 0;
                w24 = i18;
                int i19 = w25;
                boolean z3 = query.getInt(i19) != 0;
                w25 = i19;
                int i20 = w26;
                boolean z4 = query.getInt(i20) != 0;
                w26 = i20;
                int i21 = w27;
                boolean z5 = query.getInt(i21) != 0;
                w27 = i21;
                int i22 = w28;
                long j10 = query.getLong(i22);
                w28 = i22;
                int i23 = w29;
                long j11 = query.getLong(i23);
                w29 = i23;
                int i24 = w30;
                w30 = i24;
                arrayList.add(new ur1(string, U, string2, string3, a, a2, j2, j3, j4, new ym(S, z2, z3, z4, z5, j10, j11, vs.z(query.isNull(i24) ? null : query.getBlob(i24))), i2, R, j5, j6, j7, j8, z, T, i9, i11, j9, i14, i16));
                w13 = i4;
                i = i3;
            }
            query.close();
            z31Var.k();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            query.close();
            z31Var.k();
            throw th;
        }
    }

    public final ArrayList f() {
        z31 z31Var;
        int w;
        int w2;
        int w3;
        int w4;
        int w5;
        int w6;
        int w7;
        int w8;
        int w9;
        int w10;
        int w11;
        int w12;
        int w13;
        int w14;
        z31 j = z31.j(0, "SELECT * FROM workspec WHERE state=1");
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor query = workDatabase_Impl.query(j, (CancellationSignal) null);
        try {
            w = kr1.w(query, FacebookMediationAdapter.KEY_ID);
            w2 = kr1.w(query, "state");
            w3 = kr1.w(query, "worker_class_name");
            w4 = kr1.w(query, "input_merger_class_name");
            w5 = kr1.w(query, "input");
            w6 = kr1.w(query, "output");
            w7 = kr1.w(query, "initial_delay");
            w8 = kr1.w(query, "interval_duration");
            w9 = kr1.w(query, "flex_duration");
            w10 = kr1.w(query, "run_attempt_count");
            w11 = kr1.w(query, "backoff_policy");
            w12 = kr1.w(query, "backoff_delay_duration");
            w13 = kr1.w(query, "last_enqueue_time");
            w14 = kr1.w(query, "minimum_retention_duration");
            z31Var = j;
        } catch (Throwable th) {
            th = th;
            z31Var = j;
        }
        try {
            int w15 = kr1.w(query, "schedule_requested_at");
            int w16 = kr1.w(query, "run_in_foreground");
            int w17 = kr1.w(query, "out_of_quota_policy");
            int w18 = kr1.w(query, "period_count");
            int w19 = kr1.w(query, "generation");
            int w20 = kr1.w(query, "next_schedule_time_override");
            int w21 = kr1.w(query, "next_schedule_time_override_generation");
            int w22 = kr1.w(query, "stop_reason");
            int w23 = kr1.w(query, "required_network_type");
            int w24 = kr1.w(query, "requires_charging");
            int w25 = kr1.w(query, "requires_device_idle");
            int w26 = kr1.w(query, "requires_battery_not_low");
            int w27 = kr1.w(query, "requires_storage_not_low");
            int w28 = kr1.w(query, "trigger_content_update_delay");
            int w29 = kr1.w(query, "trigger_max_content_delay");
            int w30 = kr1.w(query, "content_uri_triggers");
            int i = w14;
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                String string = query.isNull(w) ? null : query.getString(w);
                int U = vs.U(query.getInt(w2));
                String string2 = query.isNull(w3) ? null : query.getString(w3);
                String string3 = query.isNull(w4) ? null : query.getString(w4);
                oq a = oq.a(query.isNull(w5) ? null : query.getBlob(w5));
                oq a2 = oq.a(query.isNull(w6) ? null : query.getBlob(w6));
                long j2 = query.getLong(w7);
                long j3 = query.getLong(w8);
                long j4 = query.getLong(w9);
                int i2 = query.getInt(w10);
                int R = vs.R(query.getInt(w11));
                long j5 = query.getLong(w12);
                long j6 = query.getLong(w13);
                int i3 = i;
                long j7 = query.getLong(i3);
                int i4 = w13;
                int i5 = w15;
                long j8 = query.getLong(i5);
                w15 = i5;
                int i6 = w16;
                boolean z = query.getInt(i6) != 0;
                w16 = i6;
                int i7 = w17;
                int T = vs.T(query.getInt(i7));
                w17 = i7;
                int i8 = w18;
                int i9 = query.getInt(i8);
                w18 = i8;
                int i10 = w19;
                int i11 = query.getInt(i10);
                w19 = i10;
                int i12 = w20;
                long j9 = query.getLong(i12);
                w20 = i12;
                int i13 = w21;
                int i14 = query.getInt(i13);
                w21 = i13;
                int i15 = w22;
                int i16 = query.getInt(i15);
                w22 = i15;
                int i17 = w23;
                int S = vs.S(query.getInt(i17));
                w23 = i17;
                int i18 = w24;
                boolean z2 = query.getInt(i18) != 0;
                w24 = i18;
                int i19 = w25;
                boolean z3 = query.getInt(i19) != 0;
                w25 = i19;
                int i20 = w26;
                boolean z4 = query.getInt(i20) != 0;
                w26 = i20;
                int i21 = w27;
                boolean z5 = query.getInt(i21) != 0;
                w27 = i21;
                int i22 = w28;
                long j10 = query.getLong(i22);
                w28 = i22;
                int i23 = w29;
                long j11 = query.getLong(i23);
                w29 = i23;
                int i24 = w30;
                w30 = i24;
                arrayList.add(new ur1(string, U, string2, string3, a, a2, j2, j3, j4, new ym(S, z2, z3, z4, z5, j10, j11, vs.z(query.isNull(i24) ? null : query.getBlob(i24))), i2, R, j5, j6, j7, j8, z, T, i9, i11, j9, i14, i16));
                w13 = i4;
                i = i3;
            }
            query.close();
            z31Var.k();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            query.close();
            z31Var.k();
            throw th;
        }
    }

    public final ArrayList g() {
        z31 z31Var;
        int w;
        int w2;
        int w3;
        int w4;
        int w5;
        int w6;
        int w7;
        int w8;
        int w9;
        int w10;
        int w11;
        int w12;
        int w13;
        int w14;
        z31 j = z31.j(0, "SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1");
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor query = workDatabase_Impl.query(j, (CancellationSignal) null);
        try {
            w = kr1.w(query, FacebookMediationAdapter.KEY_ID);
            w2 = kr1.w(query, "state");
            w3 = kr1.w(query, "worker_class_name");
            w4 = kr1.w(query, "input_merger_class_name");
            w5 = kr1.w(query, "input");
            w6 = kr1.w(query, "output");
            w7 = kr1.w(query, "initial_delay");
            w8 = kr1.w(query, "interval_duration");
            w9 = kr1.w(query, "flex_duration");
            w10 = kr1.w(query, "run_attempt_count");
            w11 = kr1.w(query, "backoff_policy");
            w12 = kr1.w(query, "backoff_delay_duration");
            w13 = kr1.w(query, "last_enqueue_time");
            w14 = kr1.w(query, "minimum_retention_duration");
            z31Var = j;
        } catch (Throwable th) {
            th = th;
            z31Var = j;
        }
        try {
            int w15 = kr1.w(query, "schedule_requested_at");
            int w16 = kr1.w(query, "run_in_foreground");
            int w17 = kr1.w(query, "out_of_quota_policy");
            int w18 = kr1.w(query, "period_count");
            int w19 = kr1.w(query, "generation");
            int w20 = kr1.w(query, "next_schedule_time_override");
            int w21 = kr1.w(query, "next_schedule_time_override_generation");
            int w22 = kr1.w(query, "stop_reason");
            int w23 = kr1.w(query, "required_network_type");
            int w24 = kr1.w(query, "requires_charging");
            int w25 = kr1.w(query, "requires_device_idle");
            int w26 = kr1.w(query, "requires_battery_not_low");
            int w27 = kr1.w(query, "requires_storage_not_low");
            int w28 = kr1.w(query, "trigger_content_update_delay");
            int w29 = kr1.w(query, "trigger_max_content_delay");
            int w30 = kr1.w(query, "content_uri_triggers");
            int i = w14;
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                String string = query.isNull(w) ? null : query.getString(w);
                int U = vs.U(query.getInt(w2));
                String string2 = query.isNull(w3) ? null : query.getString(w3);
                String string3 = query.isNull(w4) ? null : query.getString(w4);
                oq a = oq.a(query.isNull(w5) ? null : query.getBlob(w5));
                oq a2 = oq.a(query.isNull(w6) ? null : query.getBlob(w6));
                long j2 = query.getLong(w7);
                long j3 = query.getLong(w8);
                long j4 = query.getLong(w9);
                int i2 = query.getInt(w10);
                int R = vs.R(query.getInt(w11));
                long j5 = query.getLong(w12);
                long j6 = query.getLong(w13);
                int i3 = i;
                long j7 = query.getLong(i3);
                int i4 = w13;
                int i5 = w15;
                long j8 = query.getLong(i5);
                w15 = i5;
                int i6 = w16;
                boolean z = query.getInt(i6) != 0;
                w16 = i6;
                int i7 = w17;
                int T = vs.T(query.getInt(i7));
                w17 = i7;
                int i8 = w18;
                int i9 = query.getInt(i8);
                w18 = i8;
                int i10 = w19;
                int i11 = query.getInt(i10);
                w19 = i10;
                int i12 = w20;
                long j9 = query.getLong(i12);
                w20 = i12;
                int i13 = w21;
                int i14 = query.getInt(i13);
                w21 = i13;
                int i15 = w22;
                int i16 = query.getInt(i15);
                w22 = i15;
                int i17 = w23;
                int S = vs.S(query.getInt(i17));
                w23 = i17;
                int i18 = w24;
                boolean z2 = query.getInt(i18) != 0;
                w24 = i18;
                int i19 = w25;
                boolean z3 = query.getInt(i19) != 0;
                w25 = i19;
                int i20 = w26;
                boolean z4 = query.getInt(i20) != 0;
                w26 = i20;
                int i21 = w27;
                boolean z5 = query.getInt(i21) != 0;
                w27 = i21;
                int i22 = w28;
                long j10 = query.getLong(i22);
                w28 = i22;
                int i23 = w29;
                long j11 = query.getLong(i23);
                w29 = i23;
                int i24 = w30;
                w30 = i24;
                arrayList.add(new ur1(string, U, string2, string3, a, a2, j2, j3, j4, new ym(S, z2, z3, z4, z5, j10, j11, vs.z(query.isNull(i24) ? null : query.getBlob(i24))), i2, R, j5, j6, j7, j8, z, T, i9, i11, j9, i14, i16));
                w13 = i4;
                i = i3;
            }
            query.close();
            z31Var.k();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            query.close();
            z31Var.k();
            throw th;
        }
    }

    public final int h(String str) {
        z31 j = z31.j(1, "SELECT state FROM workspec WHERE id=?");
        if (str == null) {
            j.y0(1);
        } else {
            j.a0(1, str);
        }
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        Integer num = null;
        Cursor query = workDatabase_Impl.query(j, (CancellationSignal) null);
        try {
            int i = 0;
            if (query.moveToFirst()) {
                if (!query.isNull(0)) {
                    num = Integer.valueOf(query.getInt(0));
                }
                if (num != null) {
                    i = vs.U(num.intValue());
                }
            }
            return i;
        } finally {
            query.close();
            j.k();
        }
    }

    public final ArrayList i() {
        z31 j = z31.j(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)");
        j.y0(1);
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor query = workDatabase_Impl.query(j, (CancellationSignal) null);
        try {
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                arrayList.add(query.isNull(0) ? null : query.getString(0));
            }
            return arrayList;
        } finally {
            query.close();
            j.k();
        }
    }

    public final ArrayList j(String str) {
        z31 j = z31.j(1, "SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)");
        j.a0(1, str);
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor query = workDatabase_Impl.query(j, (CancellationSignal) null);
        try {
            ArrayList arrayList = new ArrayList(query.getCount());
            while (query.moveToNext()) {
                arrayList.add(query.isNull(0) ? null : query.getString(0));
            }
            return arrayList;
        } finally {
            query.close();
            j.k();
        }
    }

    public final ur1 k(String str) {
        z31 z31Var;
        ur1 ur1Var;
        z31 j = z31.j(1, "SELECT * FROM workspec WHERE id=?");
        if (str == null) {
            j.y0(1);
        } else {
            j.a0(1, str);
        }
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        Cursor query = workDatabase_Impl.query(j, (CancellationSignal) null);
        try {
            int w = kr1.w(query, FacebookMediationAdapter.KEY_ID);
            int w2 = kr1.w(query, "state");
            int w3 = kr1.w(query, "worker_class_name");
            int w4 = kr1.w(query, "input_merger_class_name");
            int w5 = kr1.w(query, "input");
            int w6 = kr1.w(query, "output");
            int w7 = kr1.w(query, "initial_delay");
            int w8 = kr1.w(query, "interval_duration");
            int w9 = kr1.w(query, "flex_duration");
            int w10 = kr1.w(query, "run_attempt_count");
            int w11 = kr1.w(query, "backoff_policy");
            int w12 = kr1.w(query, "backoff_delay_duration");
            int w13 = kr1.w(query, "last_enqueue_time");
            int w14 = kr1.w(query, "minimum_retention_duration");
            z31Var = j;
            try {
                int w15 = kr1.w(query, "schedule_requested_at");
                int w16 = kr1.w(query, "run_in_foreground");
                int w17 = kr1.w(query, "out_of_quota_policy");
                int w18 = kr1.w(query, "period_count");
                int w19 = kr1.w(query, "generation");
                int w20 = kr1.w(query, "next_schedule_time_override");
                int w21 = kr1.w(query, "next_schedule_time_override_generation");
                int w22 = kr1.w(query, "stop_reason");
                int w23 = kr1.w(query, "required_network_type");
                int w24 = kr1.w(query, "requires_charging");
                int w25 = kr1.w(query, "requires_device_idle");
                int w26 = kr1.w(query, "requires_battery_not_low");
                int w27 = kr1.w(query, "requires_storage_not_low");
                int w28 = kr1.w(query, "trigger_content_update_delay");
                int w29 = kr1.w(query, "trigger_max_content_delay");
                int w30 = kr1.w(query, "content_uri_triggers");
                if (query.moveToFirst()) {
                    ur1Var = new ur1(query.isNull(w) ? null : query.getString(w), vs.U(query.getInt(w2)), query.isNull(w3) ? null : query.getString(w3), query.isNull(w4) ? null : query.getString(w4), oq.a(query.isNull(w5) ? null : query.getBlob(w5)), oq.a(query.isNull(w6) ? null : query.getBlob(w6)), query.getLong(w7), query.getLong(w8), query.getLong(w9), new ym(vs.S(query.getInt(w23)), query.getInt(w24) != 0, query.getInt(w25) != 0, query.getInt(w26) != 0, query.getInt(w27) != 0, query.getLong(w28), query.getLong(w29), vs.z(query.isNull(w30) ? null : query.getBlob(w30))), query.getInt(w10), vs.R(query.getInt(w11)), query.getLong(w12), query.getLong(w13), query.getLong(w14), query.getLong(w15), query.getInt(w16) != 0, vs.T(query.getInt(w17)), query.getInt(w18), query.getInt(w19), query.getLong(w20), query.getInt(w21), query.getInt(w22));
                } else {
                    ur1Var = null;
                }
                query.close();
                z31Var.k();
                return ur1Var;
            } catch (Throwable th) {
                th = th;
                query.close();
                z31Var.k();
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            z31Var = j;
        }
    }

    public final int l(long j, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        sd1 sd1Var = this.l;
        zc1 acquire = sd1Var.acquire();
        acquire.j0(1, j);
        if (str == null) {
            acquire.y0(2);
        } else {
            acquire.a0(2, str);
        }
        workDatabase_Impl.beginTransaction();
        try {
            int v = acquire.v();
            workDatabase_Impl.setTransactionSuccessful();
            return v;
        } finally {
            workDatabase_Impl.endTransaction();
            sd1Var.release(acquire);
        }
    }

    public final void m(int i, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        sd1 sd1Var = this.k;
        zc1 acquire = sd1Var.acquire();
        if (str == null) {
            acquire.y0(1);
        } else {
            acquire.a0(1, str);
        }
        acquire.j0(2, i);
        workDatabase_Impl.beginTransaction();
        try {
            acquire.v();
            workDatabase_Impl.setTransactionSuccessful();
        } finally {
            workDatabase_Impl.endTransaction();
            sd1Var.release(acquire);
        }
    }

    public final void n(long j, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        sd1 sd1Var = this.h;
        zc1 acquire = sd1Var.acquire();
        acquire.j0(1, j);
        if (str == null) {
            acquire.y0(2);
        } else {
            acquire.a0(2, str);
        }
        workDatabase_Impl.beginTransaction();
        try {
            acquire.v();
            workDatabase_Impl.setTransactionSuccessful();
        } finally {
            workDatabase_Impl.endTransaction();
            sd1Var.release(acquire);
        }
    }

    public final void o(String str, oq oqVar) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        sd1 sd1Var = this.g;
        zc1 acquire = sd1Var.acquire();
        byte[] c = oq.c(oqVar);
        if (c == null) {
            acquire.y0(1);
        } else {
            acquire.l0(1, c);
        }
        if (str == null) {
            acquire.y0(2);
        } else {
            acquire.a0(2, str);
        }
        workDatabase_Impl.beginTransaction();
        try {
            acquire.v();
            workDatabase_Impl.setTransactionSuccessful();
        } finally {
            workDatabase_Impl.endTransaction();
            sd1Var.release(acquire);
        }
    }

    public final int p(int i, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        sd1 sd1Var = this.d;
        zc1 acquire = sd1Var.acquire();
        acquire.j0(1, vs.k0(i));
        if (str == null) {
            acquire.y0(2);
        } else {
            acquire.a0(2, str);
        }
        workDatabase_Impl.beginTransaction();
        try {
            int v = acquire.v();
            workDatabase_Impl.setTransactionSuccessful();
            return v;
        } finally {
            workDatabase_Impl.endTransaction();
            sd1Var.release(acquire);
        }
    }

    public final void q(int i, String str) {
        WorkDatabase_Impl workDatabase_Impl = this.a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        sd1 sd1Var = this.n;
        zc1 acquire = sd1Var.acquire();
        acquire.j0(1, i);
        if (str == null) {
            acquire.y0(2);
        } else {
            acquire.a0(2, str);
        }
        workDatabase_Impl.beginTransaction();
        try {
            acquire.v();
            workDatabase_Impl.setTransactionSuccessful();
        } finally {
            workDatabase_Impl.endTransaction();
            sd1Var.release(acquire);
        }
    }
}
