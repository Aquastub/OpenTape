package defpackage;

import java.lang.reflect.Method;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class b00 extends a00 implements nu {
    public final Executor q;

    public b00(Executor executor) {
        Method method;
        this.q = executor;
        Method method2 = bl.a;
        try {
            ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = executor instanceof ScheduledThreadPoolExecutor ? (ScheduledThreadPoolExecutor) executor : null;
            if (scheduledThreadPoolExecutor != null && (method = bl.a) != null) {
                method.invoke(scheduledThreadPoolExecutor, Boolean.TRUE);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // defpackage.lo
    public final void G(jo joVar, Runnable runnable) {
        try {
            this.q.execute(runnable);
        } catch (RejectedExecutionException e) {
            CancellationException cancellationException = new CancellationException("The task was rejected");
            cancellationException.initCause(e);
            dg0 dg0Var = (dg0) joVar.get(wa.v);
            if (dg0Var != null) {
                dg0Var.g(cancellationException);
            }
            au auVar = aw.a;
            lt.q.G(joVar, runnable);
        }
    }

    @Override // defpackage.a00
    public final Executor Y() {
        return this.q;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        Executor executor = this.q;
        ExecutorService executorService = executor instanceof ExecutorService ? (ExecutorService) executor : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof b00) && ((b00) obj).q == this.q;
    }

    public final int hashCode() {
        return System.identityHashCode(this.q);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.nu
    public final void m(long j, tf tfVar) {
        Executor executor = this.q;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        boolean z = false;
        Object[] objArr = 0;
        if (scheduledExecutorService != null) {
            k2 k2Var = new k2(11, this, tfVar, z);
            jo joVar = tfVar.t;
            try {
                scheduledFuture = scheduledExecutorService.schedule(k2Var, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                dg0 dg0Var = (dg0) joVar.get(wa.v);
                if (dg0Var != null) {
                    dg0Var.g(cancellationException);
                }
            }
        }
        if (scheduledFuture != null) {
            tfVar.u(new lf(scheduledFuture, objArr == true ? 1 : 0));
        } else {
            ft.x.m(j, tfVar);
        }
    }

    @Override // defpackage.lo
    public final String toString() {
        return this.q.toString();
    }

    @Override // defpackage.nu
    public final gw w(long j, Runnable runnable, jo joVar) {
        Executor executor = this.q;
        ScheduledFuture<?> scheduledFuture = null;
        ScheduledExecutorService scheduledExecutorService = executor instanceof ScheduledExecutorService ? (ScheduledExecutorService) executor : null;
        if (scheduledExecutorService != null) {
            try {
                scheduledFuture = scheduledExecutorService.schedule(runnable, j, TimeUnit.MILLISECONDS);
            } catch (RejectedExecutionException e) {
                CancellationException cancellationException = new CancellationException("The task was rejected");
                cancellationException.initCause(e);
                dg0 dg0Var = (dg0) joVar.get(wa.v);
                if (dg0Var != null) {
                    dg0Var.g(cancellationException);
                }
            }
        }
        return scheduledFuture != null ? new fw(scheduledFuture) : ft.x.w(j, runnable, joVar);
    }
}
