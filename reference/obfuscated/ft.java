package defpackage;

import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ft extends tz implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final ft x;
    public static final long y;

    static {
        Long l;
        ft ftVar = new ft();
        x = ftVar;
        ftVar.c0(false);
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        y = TimeUnit.MILLISECONDS.toNanos(l.longValue());
    }

    public final synchronized void E0() {
        int i = debugStatus;
        if (i == 2 || i == 3) {
            debugStatus = 3;
            tz.u.set(this, null);
            tz.v.set(this, null);
            notifyAll();
        }
    }

    @Override // defpackage.tz
    public final void n0(Runnable runnable) {
        if (debugStatus == 4) {
            throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
        }
        super.n0(runnable);
    }

    @Override // java.lang.Runnable
    public final void run() {
        boolean w0;
        if1.a.set(this);
        try {
            synchronized (this) {
                int i = debugStatus;
                if (i == 2 || i == 3) {
                    if (w0) {
                        return;
                    } else {
                        return;
                    }
                }
                debugStatus = 1;
                notifyAll();
                long j = Long.MAX_VALUE;
                while (true) {
                    Thread.interrupted();
                    long f0 = f0();
                    if (f0 == Long.MAX_VALUE) {
                        long nanoTime = System.nanoTime();
                        if (j == Long.MAX_VALUE) {
                            j = y + nanoTime;
                        }
                        long j2 = j - nanoTime;
                        if (j2 <= 0) {
                            _thread = null;
                            E0();
                            if (w0()) {
                                return;
                            }
                            v0();
                            return;
                        }
                        if (f0 > j2) {
                            f0 = j2;
                        }
                    } else {
                        j = Long.MAX_VALUE;
                    }
                    if (f0 > 0) {
                        int i2 = debugStatus;
                        if (i2 == 2 || i2 == 3) {
                            _thread = null;
                            E0();
                            if (w0()) {
                                return;
                            }
                            v0();
                            return;
                        }
                        LockSupport.parkNanos(this, f0);
                    }
                }
            }
        } finally {
            _thread = null;
            E0();
            if (!w0()) {
                v0();
            }
        }
    }

    @Override // defpackage.tz, defpackage.oz
    public final void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // defpackage.lo
    public final String toString() {
        return "DefaultExecutor";
    }

    @Override // defpackage.tz
    public final Thread v0() {
        Thread thread;
        Thread thread2 = _thread;
        if (thread2 != null) {
            return thread2;
        }
        synchronized (this) {
            thread = _thread;
            if (thread == null) {
                thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
                _thread = thread;
                thread.setContextClassLoader(x.getClass().getClassLoader());
                thread.setDaemon(true);
                thread.start();
            }
        }
        return thread;
    }

    @Override // defpackage.tz, defpackage.nu
    public final gw w(long j, Runnable runnable, jo joVar) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 >= 4611686018427387903L) {
            return ws0.p;
        }
        long nanoTime = System.nanoTime();
        qz qzVar = new qz(runnable, j2 + nanoTime);
        B0(nanoTime, qzVar);
        return qzVar;
    }

    @Override // defpackage.tz
    public final void z0(long j, rz rzVar) {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }
}
