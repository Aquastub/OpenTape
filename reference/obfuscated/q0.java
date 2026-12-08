package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import com.unity3d.ads.core.data.datasource.AndroidDynamicDeviceInfoDataSource;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class q0 implements ListenableFuture {
    public static final boolean s = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger t = Logger.getLogger(q0.class.getName());
    public static final sc u;
    public static final Object v;
    public volatile Object p;
    public volatile m0 q;
    public volatile p0 r;

    static {
        sc o0Var;
        try {
            o0Var = new n0(AtomicReferenceFieldUpdater.newUpdater(p0.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(p0.class, p0.class, "b"), AtomicReferenceFieldUpdater.newUpdater(q0.class, p0.class, AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ), AtomicReferenceFieldUpdater.newUpdater(q0.class, m0.class, "q"), AtomicReferenceFieldUpdater.newUpdater(q0.class, Object.class, "p"));
            th = null;
        } catch (Throwable th) {
            th = th;
            o0Var = new o0();
        }
        u = o0Var;
        if (th != null) {
            t.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        v = new Object();
    }

    public static void g(q0 q0Var) {
        p0 p0Var;
        m0 m0Var;
        m0 m0Var2;
        m0 m0Var3;
        do {
            p0Var = q0Var.r;
        } while (!u.n(q0Var, p0Var, p0.c));
        while (true) {
            m0Var = null;
            if (p0Var == null) {
                break;
            }
            Thread thread = p0Var.a;
            if (thread != null) {
                p0Var.a = null;
                LockSupport.unpark(thread);
            }
            p0Var = p0Var.b;
        }
        q0Var.e();
        do {
            m0Var2 = q0Var.q;
        } while (!u.l(q0Var, m0Var2, m0.d));
        while (true) {
            m0Var3 = m0Var;
            m0Var = m0Var2;
            if (m0Var == null) {
                break;
            }
            m0Var2 = m0Var.c;
            m0Var.c = m0Var3;
        }
        while (m0Var3 != null) {
            m0 m0Var4 = m0Var3.c;
            h(m0Var3.a, m0Var3.b);
            m0Var3 = m0Var4;
        }
    }

    public static void h(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            t.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public static Object i(Object obj) {
        if (obj instanceof k0) {
            Throwable th = ((k0) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof l0) {
            throw new ExecutionException(((l0) obj).a);
        }
        if (obj == v) {
            return null;
        }
        return obj;
    }

    public static Object j(q0 q0Var) {
        V v2;
        boolean z = false;
        while (true) {
            try {
                v2 = q0Var.get();
                break;
            } catch (InterruptedException unused) {
                z = true;
            } catch (Throwable th) {
                if (z) {
                    Thread.currentThread().interrupt();
                }
                throw th;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        return v2;
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void c0(Runnable runnable, Executor executor) {
        runnable.getClass();
        executor.getClass();
        m0 m0Var = this.q;
        m0 m0Var2 = m0.d;
        if (m0Var != m0Var2) {
            m0 m0Var3 = new m0(runnable, executor);
            do {
                m0Var3.c = m0Var;
                if (u.l(this, m0Var, m0Var3)) {
                    return;
                } else {
                    m0Var = this.q;
                }
            } while (m0Var != m0Var2);
        }
        h(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.p;
        if (obj == null) {
            if (u.m(this, obj, s ? new k0(new CancellationException("Future.cancel() was called."), z) : z ? k0.c : k0.d)) {
                g(this);
                return true;
            }
        }
        return false;
    }

    public final void d(StringBuilder sb) {
        try {
            Object j = j(this);
            sb.append("SUCCESS, result=[");
            sb.append(j == this ? "this future" : String.valueOf(j));
            sb.append("]");
        } catch (CancellationException unused) {
            sb.append("CANCELLED");
        } catch (RuntimeException e) {
            sb.append("UNKNOWN, cause=[");
            sb.append(e.getClass());
            sb.append(" thrown from get()]");
        } catch (ExecutionException e2) {
            sb.append("FAILURE, cause=[");
            sb.append(e2.getCause());
            sb.append("]");
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        p0 p0Var = p0.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.p;
        if (obj != null) {
            return i(obj);
        }
        long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            p0 p0Var2 = this.r;
            if (p0Var2 != p0Var) {
                p0 p0Var3 = new p0();
                do {
                    sc scVar = u;
                    scVar.R(p0Var3, p0Var2);
                    if (scVar.n(this, p0Var2, p0Var3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                l(p0Var3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.p;
                            if (obj2 != null) {
                                return i(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        l(p0Var3);
                    } else {
                        p0Var2 = this.r;
                    }
                } while (p0Var2 != p0Var);
            }
            return i(this.p);
        }
        while (nanos > 0) {
            Object obj3 = this.p;
            if (obj3 != null) {
                return i(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = nanoTime - System.nanoTime();
        }
        String q0Var = toString();
        String obj4 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj4.toLowerCase(locale);
        String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String concat = str.concat(" (plus ");
            long j2 = -nanos;
            long convert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(convert);
            boolean z = convert == 0 || nanos2 > 1000;
            if (convert > 0) {
                String str2 = concat + convert + " " + lowerCase;
                if (z) {
                    str2 = str2.concat(",");
                }
                concat = str2.concat(" ");
            }
            if (z) {
                concat = concat + nanos2 + " nanoseconds ";
            }
            str = concat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(str.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(fo.m(str, " for ", q0Var));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.p instanceof k0;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return this.p != null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public String k() {
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void l(p0 p0Var) {
        p0Var.a = null;
        while (true) {
            p0 p0Var2 = this.r;
            if (p0Var2 == p0.c) {
                return;
            }
            p0 p0Var3 = null;
            while (p0Var2 != null) {
                p0 p0Var4 = p0Var2.b;
                if (p0Var2.a != null) {
                    p0Var3 = p0Var2;
                } else if (p0Var3 != null) {
                    p0Var3.b = p0Var4;
                    if (p0Var3.a == null) {
                        break;
                    }
                } else if (!u.n(this, p0Var2, p0Var4)) {
                    break;
                }
                p0Var2 = p0Var4;
            }
            return;
        }
    }

    public boolean m(Object obj) {
        if (obj == null) {
            obj = v;
        }
        if (!u.m(this, null, obj)) {
            return false;
        }
        g(this);
        return true;
    }

    public boolean n(Throwable th) {
        th.getClass();
        if (!u.m(this, null, new l0(th))) {
            return false;
        }
        g(this);
        return true;
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.p instanceof k0) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            d(sb);
        } else {
            try {
                str = k();
            } catch (RuntimeException e) {
                str = "Exception thrown from implementation: " + e.getClass();
            }
            if (str != null && !str.isEmpty()) {
                fo.x(sb, "PENDING, info=[", str, "]");
            } else if (isDone()) {
                d(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public void e() {
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        p0 p0Var = p0.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.p;
            if (obj2 != null) {
                return i(obj2);
            }
            p0 p0Var2 = this.r;
            if (p0Var2 != p0Var) {
                p0 p0Var3 = new p0();
                do {
                    sc scVar = u;
                    scVar.R(p0Var3, p0Var2);
                    if (scVar.n(this, p0Var2, p0Var3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.p;
                            } else {
                                l(p0Var3);
                                throw new InterruptedException();
                            }
                        } while (obj == null);
                        return i(obj);
                    }
                    p0Var2 = this.r;
                } while (p0Var2 != p0Var);
            }
            return i(this.p);
        }
        throw new InterruptedException();
    }
}
