package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.BroadcastReceiver;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ir1 extends gr1 {
    public static ir1 k;
    public static ir1 l;
    public static final Object m;
    public final Context a;
    public final jl b;
    public final WorkDatabase c;
    public final he1 d;
    public final List e;
    public final my0 f;
    public final gd0 g;
    public boolean h = false;
    public BroadcastReceiver.PendingResult i;
    public final eh1 j;

    static {
        cm0.i("WorkManagerImpl");
        k = null;
        l = null;
        m = new Object();
    }

    public ir1(Context context, final jl jlVar, he1 he1Var, final WorkDatabase workDatabase, final List list, my0 my0Var, eh1 eh1Var) {
        Context applicationContext = context.getApplicationContext();
        if (hr1.a(applicationContext)) {
            t0.o("Cannot initialize WorkManager in direct boot mode");
            throw null;
        }
        cm0 cm0Var = new cm0(jlVar.g, false);
        synchronized (cm0.b) {
            cm0.c = cm0Var;
        }
        this.a = applicationContext;
        this.d = he1Var;
        this.c = workDatabase;
        this.f = my0Var;
        this.j = eh1Var;
        this.b = jlVar;
        this.e = list;
        this.g = new gd0(workDatabase, 1);
        final d71 d71Var = ((lr1) he1Var).a;
        String str = q51.a;
        my0Var.a(new zz() { // from class: p51
            @Override // defpackage.zz
            public final void a(cr1 cr1Var, boolean z) {
                d71Var.execute(new zt(list, cr1Var, jlVar, workDatabase, 1));
            }
        });
        he1Var.a(new z50(applicationContext, this));
    }

    public static ir1 b(Context context) {
        ir1 ir1Var;
        Object obj = m;
        synchronized (obj) {
            try {
                synchronized (obj) {
                    ir1Var = k;
                    if (ir1Var == null) {
                        ir1Var = l;
                    }
                }
                return ir1Var;
            } catch (Throwable th) {
                throw th;
            } finally {
            }
        }
        if (ir1Var != null) {
            return ir1Var;
        }
        context.getApplicationContext();
        throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0018, code lost:
    
        r3 = r3.getApplicationContext();
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x001e, code lost:
    
        if (defpackage.ir1.l != null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0020, code lost:
    
        defpackage.ir1.l = defpackage.kr1.o(r3, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0026, code lost:
    
        defpackage.ir1.k = defpackage.ir1.l;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void c(android.content.Context r3, defpackage.jl r4) {
        /*
            java.lang.Object r0 = defpackage.ir1.m
            monitor-enter(r0)
            ir1 r1 = defpackage.ir1.k     // Catch: java.lang.Throwable -> L14
            if (r1 == 0) goto L16
            ir1 r2 = defpackage.ir1.l     // Catch: java.lang.Throwable -> L14
            if (r2 != 0) goto Lc
            goto L16
        Lc:
            java.lang.IllegalStateException r3 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L14
            java.lang.String r4 = "WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information."
            r3.<init>(r4)     // Catch: java.lang.Throwable -> L14
            throw r3     // Catch: java.lang.Throwable -> L14
        L14:
            r3 = move-exception
            goto L2c
        L16:
            if (r1 != 0) goto L2a
            android.content.Context r3 = r3.getApplicationContext()     // Catch: java.lang.Throwable -> L14
            ir1 r1 = defpackage.ir1.l     // Catch: java.lang.Throwable -> L14
            if (r1 != 0) goto L26
            ir1 r3 = defpackage.kr1.o(r3, r4)     // Catch: java.lang.Throwable -> L14
            defpackage.ir1.l = r3     // Catch: java.lang.Throwable -> L14
        L26:
            ir1 r3 = defpackage.ir1.l     // Catch: java.lang.Throwable -> L14
            defpackage.ir1.k = r3     // Catch: java.lang.Throwable -> L14
        L2a:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            return
        L2c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L14
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ir1.c(android.content.Context, jl):void");
    }

    public final void d() {
        synchronized (m) {
            try {
                this.h = true;
                BroadcastReceiver.PendingResult pendingResult = this.i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        ArrayList d;
        String str = ud1.u;
        Context context = this.a;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler != null && (d = ud1.d(context, jobScheduler)) != null && !d.isEmpty()) {
            int size = d.size();
            int i = 0;
            while (i < size) {
                Object obj = d.get(i);
                i++;
                ud1.a(jobScheduler, ((JobInfo) obj).getId());
            }
        }
        WorkDatabase workDatabase = this.c;
        wr1 wr1Var = (wr1) workDatabase.workSpecDao();
        WorkDatabase_Impl workDatabase_Impl = wr1Var.a;
        workDatabase_Impl.assertNotSuspendingTransaction();
        sd1 sd1Var = wr1Var.m;
        zc1 acquire = sd1Var.acquire();
        workDatabase_Impl.beginTransaction();
        try {
            acquire.v();
            workDatabase_Impl.setTransactionSuccessful();
            workDatabase_Impl.endTransaction();
            sd1Var.release(acquire);
            q51.b(this.b, workDatabase, this.e);
        } catch (Throwable th) {
            workDatabase_Impl.endTransaction();
            sd1Var.release(acquire);
            throw th;
        }
    }
}
