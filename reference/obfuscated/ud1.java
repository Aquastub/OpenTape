package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.WorkDatabase_Impl;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ud1 implements o51 {
    public static final String u = cm0.i("SystemJobScheduler");
    public final Context p;
    public final JobScheduler q;
    public final td1 r;
    public final WorkDatabase s;
    public final jl t;

    public ud1(Context context, WorkDatabase workDatabase, jl jlVar) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        td1 td1Var = new td1(context, jlVar.c);
        this.p = context;
        this.q = jobScheduler;
        this.r = td1Var;
        this.s = workDatabase;
        this.t = jlVar;
    }

    public static void a(JobScheduler jobScheduler, int i) {
        try {
            jobScheduler.cancel(i);
        } catch (Throwable th) {
            cm0.e().c(u, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i)), th);
        }
    }

    public static ArrayList d(Context context, JobScheduler jobScheduler) {
        List<JobInfo> list;
        try {
            list = jobScheduler.getAllPendingJobs();
        } catch (Throwable th) {
            cm0.e().c(u, "getAllPendingJobs() is not reliable on this device.", th);
            list = null;
        }
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(list.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : list) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    public static cr1 f(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (!extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return null;
            }
            return new cr1(extras.getString("EXTRA_WORK_SPEC_ID"), extras.getInt("EXTRA_WORK_SPEC_GENERATION", 0));
        } catch (NullPointerException unused) {
            return null;
        }
    }

    @Override // defpackage.o51
    public final void b(String str) {
        ArrayList arrayList;
        Context context = this.p;
        JobScheduler jobScheduler = this.q;
        ArrayList d = d(context, jobScheduler);
        int i = 0;
        if (d == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList(2);
            int size = d.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = d.get(i2);
                i2++;
                JobInfo jobInfo = (JobInfo) obj;
                cr1 f = f(jobInfo);
                if (f != null && str.equals(f.a)) {
                    arrayList2.add(Integer.valueOf(jobInfo.getId()));
                }
            }
            arrayList = arrayList2;
        }
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            a(jobScheduler, ((Integer) obj2).intValue());
        }
        y4 y4Var = (y4) this.s.systemIdInfoDao();
        WorkDatabase_Impl workDatabase_Impl = (WorkDatabase_Impl) y4Var.p;
        workDatabase_Impl.assertNotSuspendingTransaction();
        sd1 sd1Var = (sd1) y4Var.s;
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
        } finally {
            workDatabase_Impl.endTransaction();
            sd1Var.release(acquire);
        }
    }

    @Override // defpackage.o51
    public final void c(ur1... ur1VarArr) {
        int intValue;
        jl jlVar = this.t;
        WorkDatabase workDatabase = this.s;
        final gd0 gd0Var = new gd0(workDatabase, 0);
        for (ur1 ur1Var : ur1VarArr) {
            workDatabase.beginTransaction();
            try {
                vr1 workSpecDao = workDatabase.workSpecDao();
                String str = ur1Var.a;
                ur1 k = ((wr1) workSpecDao).k(str);
                String str2 = u;
                if (k == null) {
                    cm0.e().j(str2, "Skipping scheduling " + str + " because it's no longer in the DB");
                    workDatabase.setTransactionSuccessful();
                } else if (k.b != 1) {
                    cm0.e().j(str2, "Skipping scheduling " + str + " because it is no longer enqueued");
                    workDatabase.setTransactionSuccessful();
                } else {
                    cr1 n = qd.n(ur1Var);
                    qd1 u2 = ((y4) workDatabase.systemIdInfoDao()).u(n);
                    if (u2 != null) {
                        intValue = u2.c;
                    } else {
                        jlVar.getClass();
                        final int i = jlVar.h;
                        Object runInTransaction = gd0Var.a.runInTransaction((Callable<Object>) new Callable() { // from class: fd0
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                WorkDatabase workDatabase2 = gd0.this.a;
                                int c = qd.c(workDatabase2, "next_job_scheduler_id");
                                if (c < 0 || c > i) {
                                    ((n8) workDatabase2.preferenceDao()).G(new ax0(1L, "next_job_scheduler_id"));
                                    c = 0;
                                }
                                return Integer.valueOf(c);
                            }
                        });
                        runInTransaction.getClass();
                        intValue = ((Number) runInTransaction).intValue();
                    }
                    if (u2 == null) {
                        ((y4) workDatabase.systemIdInfoDao()).w(new qd1(n.a, n.b, intValue));
                    }
                    g(ur1Var, intValue);
                    workDatabase.setTransactionSuccessful();
                }
            } finally {
                workDatabase.endTransaction();
            }
        }
    }

    @Override // defpackage.o51
    public final boolean e() {
        return true;
    }

    public final void g(ur1 ur1Var, int i) {
        int i2;
        int i3;
        JobScheduler jobScheduler = this.q;
        td1 td1Var = this.r;
        td1Var.getClass();
        ym ymVar = ur1Var.j;
        PersistableBundle persistableBundle = new PersistableBundle();
        String str = ur1Var.a;
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", str);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", ur1Var.t);
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", ur1Var.c());
        JobInfo.Builder builder = new JobInfo.Builder(i, td1Var.a);
        boolean z = ymVar.b;
        Set<xm> set = ymVar.h;
        JobInfo.Builder requiresCharging = builder.setRequiresCharging(z);
        boolean z2 = ymVar.c;
        JobInfo.Builder extras = requiresCharging.setRequiresDeviceIdle(z2).setExtras(persistableBundle);
        int i4 = ymVar.a;
        int i5 = Build.VERSION.SDK_INT;
        if (i5 < 30 || i4 != 6) {
            int A = fo.A(i4);
            if (A != 0) {
                if (A != 1) {
                    if (A != 2) {
                        i2 = 3;
                        if (A != 3) {
                            i2 = 4;
                            if (A != 4 || i5 < 26) {
                                cm0.e().a(td1.c, "API version too low. Cannot convert network type value ".concat(ev.B(i4)));
                            }
                        }
                    } else {
                        i2 = 2;
                    }
                }
                i2 = 1;
            } else {
                i2 = 0;
            }
            extras.setRequiredNetworkType(i2);
        } else {
            extras.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
        if (!z2) {
            extras.setBackoffCriteria(ur1Var.m, ur1Var.l == 2 ? 0 : 1);
        }
        long a = ur1Var.a();
        ((hz0) td1Var.b).getClass();
        long max = Math.max(a - System.currentTimeMillis(), 0L);
        if (i5 <= 28) {
            extras.setMinimumLatency(max);
        } else if (max > 0) {
            extras.setMinimumLatency(max);
        } else if (!ur1Var.q) {
            extras.setImportantWhileForeground(true);
        }
        if (!set.isEmpty()) {
            for (xm xmVar : set) {
                extras.addTriggerContentUri(new JobInfo.TriggerContentUri(xmVar.a, xmVar.b ? 1 : 0));
            }
            extras.setTriggerContentUpdateDelay(ymVar.f);
            extras.setTriggerContentMaxDelay(ymVar.g);
        }
        extras.setPersisted(false);
        int i6 = Build.VERSION.SDK_INT;
        if (i6 >= 26) {
            extras.setRequiresBatteryNotLow(ymVar.d);
            extras.setRequiresStorageNotLow(ymVar.e);
        }
        boolean z3 = ur1Var.k > 0;
        boolean z4 = max > 0;
        if (i6 >= 31 && ur1Var.q && !z3 && !z4) {
            extras.setExpedited(true);
        }
        JobInfo build = extras.build();
        String str2 = u;
        cm0.e().a(str2, "Scheduling work ID " + str + "Job ID " + i);
        try {
            try {
                if (jobScheduler.schedule(build) == 0) {
                    cm0.e().j(str2, "Unable to schedule work ID " + str);
                    if (ur1Var.q) {
                        if (ur1Var.r == 1) {
                            i3 = 0;
                            try {
                                ur1Var.q = false;
                                cm0.e().a(str2, "Scheduling a non-expedited job (work ID " + str + ")");
                                g(ur1Var, i);
                            } catch (IllegalStateException e) {
                                e = e;
                                ArrayList d = d(this.p, jobScheduler);
                                String format = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", Integer.valueOf(d != null ? d.size() : i3), Integer.valueOf(((wr1) this.s.workSpecDao()).g().size()), Integer.valueOf(this.t.j));
                                cm0.e().b(str2, format);
                                throw new IllegalStateException(format, e);
                            }
                        }
                    }
                }
            } catch (IllegalStateException e2) {
                e = e2;
                i3 = 0;
            }
        } catch (Throwable th) {
            cm0.e().c(str2, "Unable to schedule " + ur1Var, th);
        }
    }
}
