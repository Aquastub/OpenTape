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
public abstract class x implements ListenableFuture {
    public static final boolean s = Boolean.parseBoolean(System.getProperty("guava.concurrent.generate_cancellation_cause", "false"));
    public static final Logger t = Logger.getLogger(x.class.getName());
    public static final oi1 u;
    public static final Object v;
    public volatile Object p;
    public volatile q q;
    public volatile w r;

    static {
        oi1 tVar;
        try {
            tVar = new r(AtomicReferenceFieldUpdater.newUpdater(w.class, Thread.class, "a"), AtomicReferenceFieldUpdater.newUpdater(w.class, w.class, "b"), AtomicReferenceFieldUpdater.newUpdater(x.class, w.class, AndroidDynamicDeviceInfoDataSource.DIRECTORY_MODE_READ), AtomicReferenceFieldUpdater.newUpdater(x.class, q.class, "q"), AtomicReferenceFieldUpdater.newUpdater(x.class, Object.class, "p"));
            th = null;
        } catch (Throwable th) {
            th = th;
            tVar = new t();
        }
        u = tVar;
        if (th != null) {
            t.log(Level.SEVERE, "SafeAtomicHelper is broken!", th);
        }
        v = new Object();
    }

    public static void b(x xVar) {
        q qVar;
        q qVar2;
        q qVar3 = null;
        while (true) {
            w wVar = xVar.r;
            if (u.l(xVar, wVar, w.c)) {
                while (wVar != null) {
                    Thread thread = wVar.a;
                    if (thread != null) {
                        wVar.a = null;
                        LockSupport.unpark(thread);
                    }
                    wVar = wVar.b;
                }
                do {
                    qVar = xVar.q;
                } while (!u.j(xVar, qVar, q.d));
                while (true) {
                    qVar2 = qVar3;
                    qVar3 = qVar;
                    if (qVar3 == null) {
                        break;
                    }
                    qVar = qVar3.c;
                    qVar3.c = qVar2;
                }
                while (qVar2 != null) {
                    qVar3 = qVar2.c;
                    Runnable runnable = qVar2.a;
                    if (runnable instanceof s) {
                        s sVar = (s) runnable;
                        xVar = sVar.p;
                        if (xVar.p == sVar) {
                            if (u.k(xVar, sVar, e(sVar.q))) {
                                break;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        c(runnable, qVar2.b);
                    }
                    qVar2 = qVar3;
                }
                return;
            }
        }
    }

    public static void c(Runnable runnable, Executor executor) {
        try {
            executor.execute(runnable);
        } catch (RuntimeException e) {
            t.log(Level.SEVERE, "RuntimeException while executing runnable " + runnable + " with executor " + executor, (Throwable) e);
        }
    }

    public static Object d(Object obj) {
        if (obj instanceof n) {
            Throwable th = ((n) obj).b;
            CancellationException cancellationException = new CancellationException("Task was cancelled.");
            cancellationException.initCause(th);
            throw cancellationException;
        }
        if (obj instanceof p) {
            throw new ExecutionException(((p) obj).a);
        }
        if (obj == v) {
            return null;
        }
        return obj;
    }

    public static Object e(ListenableFuture listenableFuture) {
        V v2;
        if (listenableFuture instanceof x) {
            Object obj = ((x) listenableFuture).p;
            if (!(obj instanceof n)) {
                return obj;
            }
            n nVar = (n) obj;
            return nVar.a ? nVar.b != null ? new n(nVar.b, false) : n.d : obj;
        }
        boolean isCancelled = listenableFuture.isCancelled();
        boolean z = true;
        if ((!s) && isCancelled) {
            return n.d;
        }
        boolean z2 = false;
        while (true) {
            try {
                try {
                    v2 = listenableFuture.get();
                    break;
                } catch (InterruptedException unused) {
                    z2 = z;
                } catch (Throwable th) {
                    if (z2) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException e) {
                if (isCancelled) {
                    return new n(e, false);
                }
                return new p(new IllegalArgumentException("get() threw CancellationException, despite reporting isCancelled() == false: " + listenableFuture, e));
            } catch (ExecutionException e2) {
                return new p(e2.getCause());
            } catch (Throwable th2) {
                return new p(th2);
            }
        }
        if (z2) {
            Thread.currentThread().interrupt();
        }
        return v2 == 0 ? v : v2;
    }

    public final void a(StringBuilder sb) {
        V v2;
        boolean z = false;
        while (true) {
            try {
                try {
                    v2 = get();
                    break;
                } catch (InterruptedException unused) {
                    z = true;
                } catch (Throwable th) {
                    if (z) {
                        Thread.currentThread().interrupt();
                    }
                    throw th;
                }
            } catch (CancellationException unused2) {
                sb.append("CANCELLED");
                return;
            } catch (RuntimeException e) {
                sb.append("UNKNOWN, cause=[");
                sb.append(e.getClass());
                sb.append(" thrown from get()]");
                return;
            } catch (ExecutionException e2) {
                sb.append("FAILURE, cause=[");
                sb.append(e2.getCause());
                sb.append("]");
                return;
            }
        }
        if (z) {
            Thread.currentThread().interrupt();
        }
        sb.append("SUCCESS, result=[");
        sb.append(v2 == this ? "this future" : String.valueOf(v2));
        sb.append("]");
    }

    @Override // com.google.common.util.concurrent.ListenableFuture
    public final void c0(Runnable runnable, Executor executor) {
        runnable.getClass();
        executor.getClass();
        q qVar = this.q;
        q qVar2 = q.d;
        if (qVar != qVar2) {
            q qVar3 = new q(runnable, executor);
            do {
                qVar3.c = qVar;
                if (u.j(this, qVar, qVar3)) {
                    return;
                } else {
                    qVar = this.q;
                }
            } while (qVar != qVar2);
        }
        c(runnable, executor);
    }

    @Override // java.util.concurrent.Future
    public final boolean cancel(boolean z) {
        Object obj = this.p;
        if (!(obj == null) && !(obj instanceof s)) {
            return false;
        }
        n nVar = s ? new n(new CancellationException("Future.cancel() was called."), z) : z ? n.c : n.d;
        boolean z2 = false;
        while (true) {
            if (u.k(this, obj, nVar)) {
                b(this);
                if (!(obj instanceof s)) {
                    break;
                }
                ListenableFuture listenableFuture = ((s) obj).q;
                if (!(listenableFuture instanceof x)) {
                    listenableFuture.cancel(z);
                    break;
                }
                this = (x) listenableFuture;
                obj = this.p;
                if (!(obj == null) && !(obj instanceof s)) {
                    break;
                }
                z2 = true;
            } else {
                obj = this.p;
                if (!(obj instanceof s)) {
                    return z2;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String f() {
        Object obj = this.p;
        if (obj instanceof s) {
            StringBuilder sb = new StringBuilder("setFuture=[");
            ListenableFuture listenableFuture = ((s) obj).q;
            return fo.s(sb, listenableFuture == this ? "this future" : String.valueOf(listenableFuture), "]");
        }
        if (!(this instanceof ScheduledFuture)) {
            return null;
        }
        return "remaining delay=[" + ((ScheduledFuture) this).getDelay(TimeUnit.MILLISECONDS) + " ms]";
    }

    public final void g(w wVar) {
        wVar.a = null;
        while (true) {
            w wVar2 = this.r;
            if (wVar2 == w.c) {
                return;
            }
            w wVar3 = null;
            while (wVar2 != null) {
                w wVar4 = wVar2.b;
                if (wVar2.a != null) {
                    wVar3 = wVar2;
                } else if (wVar3 != null) {
                    wVar3.b = wVar4;
                    if (wVar3.a == null) {
                        break;
                    }
                } else if (!u.l(this, wVar2, wVar4)) {
                    break;
                }
                wVar2 = wVar4;
            }
            return;
        }
    }

    @Override // java.util.concurrent.Future
    public final Object get(long j, TimeUnit timeUnit) {
        boolean z;
        w wVar = w.c;
        long nanos = timeUnit.toNanos(j);
        if (Thread.interrupted()) {
            throw new InterruptedException();
        }
        Object obj = this.p;
        if ((obj != null) && (!(obj instanceof s))) {
            return d(obj);
        }
        long nanoTime = nanos > 0 ? System.nanoTime() + nanos : 0L;
        if (nanos >= 1000) {
            w wVar2 = this.r;
            if (wVar2 != wVar) {
                w wVar3 = new w();
                z = true;
                do {
                    oi1 oi1Var = u;
                    oi1Var.O(wVar3, wVar2);
                    if (oi1Var.l(this, wVar2, wVar3)) {
                        do {
                            LockSupport.parkNanos(this, nanos);
                            if (Thread.interrupted()) {
                                g(wVar3);
                                throw new InterruptedException();
                            }
                            Object obj2 = this.p;
                            if ((obj2 != null) && (!(obj2 instanceof s))) {
                                return d(obj2);
                            }
                            nanos = nanoTime - System.nanoTime();
                        } while (nanos >= 1000);
                        g(wVar3);
                    } else {
                        wVar2 = this.r;
                    }
                } while (wVar2 != wVar);
            }
            return d(this.p);
        }
        z = true;
        while (nanos > 0) {
            Object obj3 = this.p;
            if ((obj3 != null ? z : false) && (!(obj3 instanceof s))) {
                return d(obj3);
            }
            if (Thread.interrupted()) {
                throw new InterruptedException();
            }
            nanos = nanoTime - System.nanoTime();
        }
        String xVar = toString();
        String obj4 = timeUnit.toString();
        Locale locale = Locale.ROOT;
        String lowerCase = obj4.toLowerCase(locale);
        String str = "Waited " + j + " " + timeUnit.toString().toLowerCase(locale);
        if (nanos + 1000 < 0) {
            String concat = str.concat(" (plus ");
            long j2 = -nanos;
            long convert = timeUnit.convert(j2, TimeUnit.NANOSECONDS);
            long nanos2 = j2 - timeUnit.toNanos(convert);
            boolean z2 = (convert == 0 || nanos2 > 1000) ? z : false;
            if (convert > 0) {
                String str2 = concat + convert + " " + lowerCase;
                if (z2) {
                    str2 = str2.concat(",");
                }
                concat = str2.concat(" ");
            }
            if (z2) {
                concat = concat + nanos2 + " nanoseconds ";
            }
            str = concat.concat("delay)");
        }
        if (isDone()) {
            throw new TimeoutException(str.concat(" but future completed as timeout expired"));
        }
        throw new TimeoutException(fo.m(str, " for ", xVar));
    }

    @Override // java.util.concurrent.Future
    public final boolean isCancelled() {
        return this.p instanceof n;
    }

    @Override // java.util.concurrent.Future
    public final boolean isDone() {
        return (!(r2 instanceof s)) & (this.p != null);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append("[status=");
        if (this.p instanceof n) {
            sb.append("CANCELLED");
        } else if (isDone()) {
            a(sb);
        } else {
            try {
                str = f();
            } catch (RuntimeException e) {
                str = "Exception thrown from implementation: " + e.getClass();
            }
            if (str != null && !str.isEmpty()) {
                fo.x(sb, "PENDING, info=[", str, "]");
            } else if (isDone()) {
                a(sb);
            } else {
                sb.append("PENDING");
            }
        }
        sb.append("]");
        return sb.toString();
    }

    @Override // java.util.concurrent.Future
    public final Object get() {
        Object obj;
        w wVar = w.c;
        if (!Thread.interrupted()) {
            Object obj2 = this.p;
            if ((obj2 != null) & (!(obj2 instanceof s))) {
                return d(obj2);
            }
            w wVar2 = this.r;
            if (wVar2 != wVar) {
                w wVar3 = new w();
                do {
                    oi1 oi1Var = u;
                    oi1Var.O(wVar3, wVar2);
                    if (oi1Var.l(this, wVar2, wVar3)) {
                        do {
                            LockSupport.park(this);
                            if (!Thread.interrupted()) {
                                obj = this.p;
                            } else {
                                g(wVar3);
                                throw new InterruptedException();
                            }
                        } while (!((obj != null) & (!(obj instanceof s))));
                        return d(obj);
                    }
                    wVar2 = this.r;
                } while (wVar2 != wVar);
            }
            return d(this.p);
        }
        throw new InterruptedException();
    }
}
