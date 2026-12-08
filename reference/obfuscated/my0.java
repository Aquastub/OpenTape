package defpackage;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.PowerManager;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.Callable;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class my0 {
    public static final String l = cm0.i("Processor");
    public final Context b;
    public final jl c;
    public final lr1 d;
    public final WorkDatabase e;
    public final HashMap g = new HashMap();
    public final HashMap f = new HashMap();
    public final HashSet i = new HashSet();
    public final ArrayList j = new ArrayList();
    public PowerManager.WakeLock a = null;
    public final Object k = new Object();
    public final HashMap h = new HashMap();

    public my0(Context context, jl jlVar, lr1 lr1Var, WorkDatabase workDatabase) {
        this.b = context;
        this.c = jlVar;
        this.d = lr1Var;
        this.e = workDatabase;
    }

    public static boolean d(String str, es1 es1Var, int i) {
        if (es1Var == null) {
            cm0.e().a(l, "WorkerWrapper could not be found for " + str);
            return false;
        }
        es1Var.G = i;
        es1Var.h();
        es1Var.F.cancel(true);
        if (es1Var.t == null || !(es1Var.F.p instanceof n)) {
            cm0.e().a(es1.H, "WorkSpec " + es1Var.s + " is already done. Not interrupting.");
        } else {
            es1Var.t.stop(i);
        }
        cm0.e().a(l, "WorkerWrapper interrupted for " + str);
        return true;
    }

    public final void a(zz zzVar) {
        synchronized (this.k) {
            this.j.add(zzVar);
        }
    }

    public final es1 b(String str) {
        es1 es1Var = (es1) this.f.remove(str);
        boolean z = es1Var != null;
        if (!z) {
            es1Var = (es1) this.g.remove(str);
        }
        this.h.remove(str);
        if (z) {
            synchronized (this.k) {
                try {
                    if (this.f.isEmpty()) {
                        Context context = this.b;
                        String str2 = nd1.y;
                        Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
                        intent.setAction("ACTION_STOP_FOREGROUND");
                        try {
                            this.b.startService(intent);
                        } catch (Throwable th) {
                            cm0.e().c(l, "Unable to stop foreground service", th);
                        }
                        PowerManager.WakeLock wakeLock = this.a;
                        if (wakeLock != null) {
                            wakeLock.release();
                            this.a = null;
                        }
                    }
                } finally {
                }
            }
        }
        return es1Var;
    }

    public final es1 c(String str) {
        es1 es1Var = (es1) this.f.get(str);
        return es1Var == null ? (es1) this.g.get(str) : es1Var;
    }

    public final void e(zz zzVar) {
        synchronized (this.k) {
            this.j.remove(zzVar);
        }
    }

    public final void f(cr1 cr1Var) {
        this.d.d.execute(new p4(19, this, cr1Var));
    }

    public final void g(String str, a60 a60Var) {
        synchronized (this.k) {
            try {
                cm0.e().f(l, "Moving WorkSpec (" + str + ") to the foreground");
                es1 es1Var = (es1) this.g.remove(str);
                if (es1Var != null) {
                    if (this.a == null) {
                        PowerManager.WakeLock a = fo1.a(this.b, "ProcessorForegroundLck");
                        this.a = a;
                        a.acquire();
                    }
                    this.f.put(str, es1Var);
                    Intent c = nd1.c(this.b, qd.n(es1Var.s), a60Var);
                    Context context = this.b;
                    if (Build.VERSION.SDK_INT >= 26) {
                        u6.v(context, c);
                    } else {
                        context.startService(c);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean h(xa1 xa1Var, t9 t9Var) {
        boolean z;
        cr1 cr1Var = xa1Var.a;
        final String str = cr1Var.a;
        final ArrayList arrayList = new ArrayList();
        ur1 ur1Var = (ur1) this.e.runInTransaction(new Callable() { // from class: ly0
            @Override // java.util.concurrent.Callable
            public final Object call() {
                WorkDatabase workDatabase = my0.this.e;
                fr1 fr1Var = (fr1) workDatabase.workTagDao();
                String str2 = str;
                arrayList.addAll(fr1Var.a(str2));
                return ((wr1) workDatabase.workSpecDao()).k(str2);
            }
        });
        if (ur1Var == null) {
            cm0.e().j(l, "Didn't find WorkSpec for id " + cr1Var);
            f(cr1Var);
            return false;
        }
        synchronized (this.k) {
            try {
                synchronized (this.k) {
                    z = c(str) != null;
                }
                if (z) {
                    Set set = (Set) this.h.get(str);
                    if (((xa1) set.iterator().next()).a.b == cr1Var.b) {
                        set.add(xa1Var);
                        cm0.e().a(l, "Work " + cr1Var + " is already enqueued for processing");
                    } else {
                        f(cr1Var);
                    }
                    return false;
                }
                if (ur1Var.t != cr1Var.b) {
                    f(cr1Var);
                    return false;
                }
                ds1 ds1Var = new ds1(this.b, this.c, this.d, this, this.e, ur1Var, arrayList);
                if (t9Var != null) {
                    ds1Var.h = t9Var;
                }
                es1 es1Var = new es1(ds1Var);
                f81 f81Var = es1Var.E;
                f81Var.c0(new gl(8, this, f81Var, es1Var), this.d.d);
                this.g.put(str, es1Var);
                HashSet hashSet = new HashSet();
                hashSet.add(xa1Var);
                this.h.put(str, hashSet);
                this.d.a.execute(es1Var);
                cm0.e().a(l, my0.class.getSimpleName() + ": processing " + cr1Var);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
