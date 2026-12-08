package defpackage;

import android.content.Context;
import android.database.Cursor;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import java.util.LinkedList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class es1 implements Runnable {
    public static final String H = cm0.i("WorkerWrapper");
    public final vr1 A;
    public final zu B;
    public final ArrayList C;
    public String D;
    public final Context p;
    public final String q;
    public final t9 r;
    public final ur1 s;
    public ll0 t;
    public final lr1 u;
    public final jl w;
    public final hz0 x;
    public final my0 y;
    public final WorkDatabase z;
    public kl0 v = new hl0();
    public final f81 E = new f81();
    public final f81 F = new f81();
    public volatile int G = -256;

    public es1(ds1 ds1Var) {
        this.p = ds1Var.a;
        this.u = ds1Var.c;
        this.y = ds1Var.b;
        ur1 ur1Var = ds1Var.f;
        this.s = ur1Var;
        this.q = ur1Var.a;
        this.r = ds1Var.h;
        this.t = null;
        jl jlVar = ds1Var.d;
        this.w = jlVar;
        this.x = jlVar.c;
        WorkDatabase workDatabase = ds1Var.e;
        this.z = workDatabase;
        this.A = workDatabase.workSpecDao();
        this.B = workDatabase.dependencyDao();
        this.C = ds1Var.g;
    }

    public final void a(kl0 kl0Var) {
        boolean z = kl0Var instanceof jl0;
        ur1 ur1Var = this.s;
        String str = H;
        if (!z) {
            if (kl0Var instanceof il0) {
                cm0.e().f(str, "Worker result RETRY for " + this.D);
                c();
                return;
            }
            cm0.e().f(str, "Worker result FAILURE for " + this.D);
            if (ur1Var.c()) {
                d();
                return;
            } else {
                g();
                return;
            }
        }
        cm0.e().f(str, "Worker result SUCCESS for " + this.D);
        if (ur1Var.c()) {
            d();
            return;
        }
        zu zuVar = this.B;
        String str2 = this.q;
        vr1 vr1Var = this.A;
        WorkDatabase workDatabase = this.z;
        workDatabase.beginTransaction();
        try {
            ((wr1) vr1Var).p(3, str2);
            ((wr1) vr1Var).o(str2, ((jl0) this.v).a);
            this.x.getClass();
            long currentTimeMillis = System.currentTimeMillis();
            ArrayList C = ((n8) zuVar).C(str2);
            int size = C.size();
            int i = 0;
            while (i < size) {
                Object obj = C.get(i);
                i++;
                String str3 = (String) obj;
                if (((wr1) vr1Var).h(str3) == 5) {
                    WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) ((n8) zuVar).q;
                    z31 j = z31.j(1, "SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)");
                    if (str3 == null) {
                        j.y0(1);
                    } else {
                        j.a0(1, str3);
                    }
                    workDatabase_Impl.assertNotSuspendingTransaction();
                    Cursor B = fu1.B(workDatabase_Impl, j, false);
                    try {
                        if (B.moveToFirst() && B.getInt(0) != 0) {
                            cm0.e().f(str, "Setting status to enqueued for " + str3);
                            ((wr1) vr1Var).p(1, str3);
                            ((wr1) vr1Var).n(currentTimeMillis, str3);
                        }
                    } finally {
                        B.close();
                        j.k();
                    }
                }
            }
            workDatabase.setTransactionSuccessful();
            workDatabase.endTransaction();
            e(false);
        } catch (Throwable th) {
            workDatabase.endTransaction();
            e(false);
            throw th;
        }
    }

    public final void b() {
        if (h()) {
            return;
        }
        this.z.beginTransaction();
        try {
            int h = ((wr1) this.A).h(this.q);
            pr1 workProgressDao = this.z.workProgressDao();
            String str = this.q;
            y4 y4Var = (y4) workProgressDao;
            WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) y4Var.p;
            workDatabase_Impl.assertNotSuspendingTransaction();
            sd1 sd1Var = (sd1) y4Var.r;
            zc1 acquire = sd1Var.acquire();
            if (str == null) {
                acquire.y0(1);
            } else {
                acquire.a0(1, str);
            }
            workDatabase_Impl.beginTransaction();
            try {
                acquire.v();
                workDatabase_Impl.setTransactionSuccessful();
                if (h == 0) {
                    e(false);
                } else if (h == 2) {
                    a(this.v);
                } else if (!tg1.a(h)) {
                    this.G = -512;
                    c();
                }
                this.z.setTransactionSuccessful();
                this.z.endTransaction();
            } finally {
                workDatabase_Impl.endTransaction();
                sd1Var.release(acquire);
            }
        } catch (Throwable th) {
            this.z.endTransaction();
            throw th;
        }
    }

    public final void c() {
        String str = this.q;
        vr1 vr1Var = this.A;
        WorkDatabase workDatabase = this.z;
        workDatabase.beginTransaction();
        try {
            ((wr1) vr1Var).p(1, str);
            this.x.getClass();
            ((wr1) vr1Var).n(System.currentTimeMillis(), str);
            ((wr1) vr1Var).m(this.s.v, str);
            ((wr1) vr1Var).l(-1L, str);
            workDatabase.setTransactionSuccessful();
        } finally {
            workDatabase.endTransaction();
            e(true);
        }
    }

    public final void d() {
        String str = this.q;
        vr1 vr1Var = this.A;
        WorkDatabase workDatabase = this.z;
        workDatabase.beginTransaction();
        try {
            this.x.getClass();
            ((wr1) vr1Var).n(System.currentTimeMillis(), str);
            ((wr1) vr1Var).p(1, str);
            wr1 wr1Var = (wr1) vr1Var;
            WorkDatabase_Impl workDatabase_Impl = wr1Var.a;
            workDatabase_Impl.assertNotSuspendingTransaction();
            sd1 sd1Var = wr1Var.j;
            zc1 acquire = sd1Var.acquire();
            if (str == null) {
                acquire.y0(1);
            } else {
                acquire.a0(1, str);
            }
            workDatabase_Impl.beginTransaction();
            try {
                acquire.v();
                workDatabase_Impl.setTransactionSuccessful();
                workDatabase_Impl.endTransaction();
                sd1Var.release(acquire);
                ((wr1) vr1Var).m(this.s.v, str);
                wr1 wr1Var2 = (wr1) vr1Var;
                WorkDatabase_Impl workDatabase_Impl2 = wr1Var2.a;
                workDatabase_Impl2.assertNotSuspendingTransaction();
                sd1 sd1Var2 = wr1Var2.f;
                zc1 acquire2 = sd1Var2.acquire();
                if (str == null) {
                    acquire2.y0(1);
                } else {
                    acquire2.a0(1, str);
                }
                workDatabase_Impl2.beginTransaction();
                try {
                    acquire2.v();
                    workDatabase_Impl2.setTransactionSuccessful();
                    workDatabase_Impl2.endTransaction();
                    sd1Var2.release(acquire2);
                    ((wr1) vr1Var).l(-1L, str);
                    workDatabase.setTransactionSuccessful();
                } catch (Throwable th) {
                    workDatabase_Impl2.endTransaction();
                    sd1Var2.release(acquire2);
                    throw th;
                }
            } catch (Throwable th2) {
                workDatabase_Impl.endTransaction();
                sd1Var.release(acquire);
                throw th2;
            }
        } finally {
            workDatabase.endTransaction();
            e(false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x003a A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:3:0x0005, B:10:0x0032, B:12:0x003a, B:14:0x0046, B:15:0x0065, B:22:0x0079, B:23:0x007f, B:5:0x0020, B:7:0x0027), top: B:2:0x0005, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0046 A[Catch: all -> 0x0042, TryCatch #0 {all -> 0x0042, blocks: (B:3:0x0005, B:10:0x0032, B:12:0x003a, B:14:0x0046, B:15:0x0065, B:22:0x0079, B:23:0x007f, B:5:0x0020, B:7:0x0027), top: B:2:0x0005, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void e(boolean r6) {
        /*
            r5 = this;
            androidx.work.impl.WorkDatabase r0 = r5.z
            r0.beginTransaction()
            androidx.work.impl.WorkDatabase r0 = r5.z     // Catch: java.lang.Throwable -> L42
            vr1 r0 = r0.workSpecDao()     // Catch: java.lang.Throwable -> L42
            wr1 r0 = (defpackage.wr1) r0     // Catch: java.lang.Throwable -> L42
            r0.getClass()     // Catch: java.lang.Throwable -> L42
            java.lang.String r1 = "SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1"
            r2 = 0
            z31 r1 = defpackage.z31.j(r2, r1)     // Catch: java.lang.Throwable -> L42
            androidx.work.impl.WorkDatabase_Impl r0 = r0.a     // Catch: java.lang.Throwable -> L42
            r0.assertNotSuspendingTransaction()     // Catch: java.lang.Throwable -> L42
            android.database.Cursor r0 = defpackage.fu1.B(r0, r1, r2)     // Catch: java.lang.Throwable -> L42
            boolean r3 = r0.moveToFirst()     // Catch: java.lang.Throwable -> L2f
            r4 = 1
            if (r3 == 0) goto L31
            int r3 = r0.getInt(r2)     // Catch: java.lang.Throwable -> L2f
            if (r3 == 0) goto L31
            r3 = r4
            goto L32
        L2f:
            r6 = move-exception
            goto L79
        L31:
            r3 = r2
        L32:
            r0.close()     // Catch: java.lang.Throwable -> L42
            r1.k()     // Catch: java.lang.Throwable -> L42
            if (r3 != 0) goto L44
            android.content.Context r0 = r5.p     // Catch: java.lang.Throwable -> L42
            java.lang.Class<androidx.work.impl.background.systemalarm.RescheduleReceiver> r1 = androidx.work.impl.background.systemalarm.RescheduleReceiver.class
            defpackage.sv0.a(r0, r1, r2)     // Catch: java.lang.Throwable -> L42
            goto L44
        L42:
            r6 = move-exception
            goto L80
        L44:
            if (r6 == 0) goto L65
            vr1 r0 = r5.A     // Catch: java.lang.Throwable -> L42
            java.lang.String r1 = r5.q     // Catch: java.lang.Throwable -> L42
            wr1 r0 = (defpackage.wr1) r0     // Catch: java.lang.Throwable -> L42
            r0.p(r4, r1)     // Catch: java.lang.Throwable -> L42
            vr1 r0 = r5.A     // Catch: java.lang.Throwable -> L42
            java.lang.String r1 = r5.q     // Catch: java.lang.Throwable -> L42
            int r2 = r5.G     // Catch: java.lang.Throwable -> L42
            wr1 r0 = (defpackage.wr1) r0     // Catch: java.lang.Throwable -> L42
            r0.q(r2, r1)     // Catch: java.lang.Throwable -> L42
            vr1 r0 = r5.A     // Catch: java.lang.Throwable -> L42
            java.lang.String r1 = r5.q     // Catch: java.lang.Throwable -> L42
            wr1 r0 = (defpackage.wr1) r0     // Catch: java.lang.Throwable -> L42
            r2 = -1
            r0.l(r2, r1)     // Catch: java.lang.Throwable -> L42
        L65:
            androidx.work.impl.WorkDatabase r0 = r5.z     // Catch: java.lang.Throwable -> L42
            r0.setTransactionSuccessful()     // Catch: java.lang.Throwable -> L42
            androidx.work.impl.WorkDatabase r0 = r5.z
            r0.endTransaction()
            f81 r5 = r5.E
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            r5.h(r6)
            return
        L79:
            r0.close()     // Catch: java.lang.Throwable -> L42
            r1.k()     // Catch: java.lang.Throwable -> L42
            throw r6     // Catch: java.lang.Throwable -> L42
        L80:
            androidx.work.impl.WorkDatabase r5 = r5.z
            r5.endTransaction()
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.es1.e(boolean):void");
    }

    public final void f() {
        wr1 wr1Var = (wr1) this.A;
        String str = this.q;
        int h = wr1Var.h(str);
        String str2 = H;
        if (h == 2) {
            cm0.e().a(str2, "Status for " + str + " is RUNNING; not doing any work and rescheduling for later execution");
            e(true);
            return;
        }
        cm0 e = cm0.e();
        StringBuilder v = fo.v("Status for ", str, " is ");
        v.append(tg1.C(h));
        v.append(" ; not doing any work");
        e.a(str2, v.toString());
        e(false);
    }

    public final void g() {
        String str = this.q;
        WorkDatabase workDatabase = this.z;
        workDatabase.beginTransaction();
        try {
            LinkedList linkedList = new LinkedList();
            linkedList.add(str);
            while (true) {
                boolean isEmpty = linkedList.isEmpty();
                vr1 vr1Var = this.A;
                if (isEmpty) {
                    oq oqVar = ((hl0) this.v).a;
                    ((wr1) vr1Var).m(this.s.v, str);
                    ((wr1) vr1Var).o(str, oqVar);
                    workDatabase.setTransactionSuccessful();
                    return;
                }
                String str2 = (String) linkedList.remove();
                wr1 wr1Var = (wr1) vr1Var;
                if (wr1Var.h(str2) != 6) {
                    wr1Var.p(4, str2);
                }
                linkedList.addAll(((n8) this.B).C(str2));
            }
        } finally {
            workDatabase.endTransaction();
            e(false);
        }
    }

    public final boolean h() {
        if (this.G == -256) {
            return false;
        }
        cm0.e().a(H, "Work interrupted for " + this.D);
        if (((wr1) this.A).h(this.q) == 0) {
            e(false);
            return true;
        }
        e(!tg1.a(r0));
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x008f, code lost:
    
        if ((r4.b == 1 && r9 > 0) != false) goto L29;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 706
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.es1.run():void");
    }
}
