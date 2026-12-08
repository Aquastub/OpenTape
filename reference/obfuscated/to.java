package defpackage;

import java.io.Closeable;
import java.util.ArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class to implements Executor, Closeable {
    public static final /* synthetic */ AtomicLongFieldUpdater w = AtomicLongFieldUpdater.newUpdater(to.class, "parkedWorkersStack$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater x = AtomicLongFieldUpdater.newUpdater(to.class, "controlState$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater y = AtomicIntegerFieldUpdater.newUpdater(to.class, "_isTerminated$volatile");
    public static final my z = new my("NOT_IN_STACK", 2);
    private volatile /* synthetic */ int _isTerminated$volatile;
    private volatile /* synthetic */ long controlState$volatile;
    public final int p;
    private volatile /* synthetic */ long parkedWorkersStack$volatile;
    public final int q;
    public final long r;
    public final String s;
    public final ha0 t;
    public final ha0 u;
    public final x21 v;

    public to(int i, int i2, long j, String str) {
        this.p = i;
        this.q = i2;
        this.r = j;
        this.s = str;
        if (i < 1) {
            t0.h(fo.i(i, "Core pool size ", " should be at least 1"));
            throw null;
        }
        if (i2 < i) {
            t0.h(fo.j("Max pool size ", i2, i, " should be greater than or equals to core pool size "));
            throw null;
        }
        if (i2 > 2097150) {
            t0.h(fo.i(i2, "Max pool size ", " should not exceed maximal supported number of threads 2097150"));
            throw null;
        }
        if (j <= 0) {
            throw new IllegalArgumentException(("Idle worker keep alive time " + j + " must be positive").toString());
        }
        this.t = new ha0();
        this.u = new ha0();
        this.v = new x21((i + 1) * 2);
        this.controlState$volatile = i << 42;
    }

    public static /* synthetic */ void j(to toVar, Runnable runnable, int i) {
        toVar.i(runnable, false, (i & 4) == 0);
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x0083, code lost:
    
        if (r1 == null) goto L38;
     */
    @Override // java.io.Closeable, java.lang.AutoCloseable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void close() {
        /*
            r8 = this;
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r0 = defpackage.to.y
            r1 = 0
            r2 = 1
            boolean r0 = r0.compareAndSet(r8, r1, r2)
            if (r0 != 0) goto Lb
            return
        Lb:
            java.lang.Thread r0 = java.lang.Thread.currentThread()
            boolean r1 = r0 instanceof defpackage.ro
            r3 = 0
            if (r1 == 0) goto L17
            ro r0 = (defpackage.ro) r0
            goto L18
        L17:
            r0 = r3
        L18:
            if (r0 == 0) goto L1e
            to r1 = r0.w
            if (r1 == r8) goto L1f
        L1e:
            r0 = r3
        L1f:
            x21 r1 = r8.v
            monitor-enter(r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r4 = defpackage.to.x     // Catch: java.lang.Throwable -> Lbe
            long r4 = r4.get(r8)     // Catch: java.lang.Throwable -> Lbe
            r6 = 2097151(0x1fffff, double:1.0361303E-317)
            long r4 = r4 & r6
            int r4 = (int) r4
            monitor-exit(r1)
            if (r2 > r4) goto L73
            r1 = r2
        L31:
            x21 r5 = r8.v
            java.lang.Object r5 = r5.b(r1)
            r5.getClass()
            ro r5 = (defpackage.ro) r5
            if (r5 == r0) goto L6e
        L3e:
            java.lang.Thread$State r6 = r5.getState()
            java.lang.Thread$State r7 = java.lang.Thread.State.TERMINATED
            if (r6 == r7) goto L4f
            java.util.concurrent.locks.LockSupport.unpark(r5)
            r6 = 10000(0x2710, double:4.9407E-320)
            r5.join(r6)
            goto L3e
        L4f:
            rr1 r5 = r5.p
            ha0 r6 = r8.u
            r5.getClass()
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r7 = defpackage.rr1.b
            java.lang.Object r7 = r7.getAndSet(r5, r3)
            ge1 r7 = (defpackage.ge1) r7
            if (r7 == 0) goto L63
            r6.a(r7)
        L63:
            ge1 r7 = r5.b()
            if (r7 != 0) goto L6a
            goto L6e
        L6a:
            r6.a(r7)
            goto L63
        L6e:
            if (r1 == r4) goto L73
            int r1 = r1 + 1
            goto L31
        L73:
            ha0 r1 = r8.u
            r1.b()
            ha0 r1 = r8.t
            r1.b()
        L7d:
            if (r0 == 0) goto L85
            ge1 r1 = r0.a(r2)
            if (r1 != 0) goto Lad
        L85:
            ha0 r1 = r8.t
            java.lang.Object r1 = r1.d()
            ge1 r1 = (defpackage.ge1) r1
            if (r1 != 0) goto Lad
            ha0 r1 = r8.u
            java.lang.Object r1 = r1.d()
            ge1 r1 = (defpackage.ge1) r1
            if (r1 != 0) goto Lad
            if (r0 == 0) goto La0
            so r1 = defpackage.so.t
            r0.h(r1)
        La0:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = defpackage.to.w
            r1 = 0
            r0.set(r8, r1)
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = defpackage.to.x
            r0.set(r8, r1)
            return
        Lad:
            r1.run()     // Catch: java.lang.Throwable -> Lb1
            goto L7d
        Lb1:
            r1 = move-exception
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            java.lang.Thread$UncaughtExceptionHandler r4 = r3.getUncaughtExceptionHandler()
            r4.uncaughtException(r3, r1)
            goto L7d
        Lbe:
            r8 = move-exception
            monitor-exit(r1)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.to.close():void");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        j(this, runnable, 6);
    }

    public final int g() {
        synchronized (this.v) {
            try {
                if (y.get(this) == 1) {
                    return -1;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater = x;
                long j = atomicLongFieldUpdater.get(this);
                int i = (int) (j & 2097151);
                int i2 = i - ((int) ((j & 4398044413952L) >> 21));
                if (i2 < 0) {
                    i2 = 0;
                }
                if (i2 >= this.p) {
                    return 0;
                }
                if (i >= this.q) {
                    return 0;
                }
                int i3 = ((int) (atomicLongFieldUpdater.get(this) & 2097151)) + 1;
                if (i3 <= 0 || this.v.b(i3) != null) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                ro roVar = new ro(this, i3);
                this.v.c(i3, roVar);
                if (i3 != ((int) (2097151 & atomicLongFieldUpdater.incrementAndGet(this)))) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                int i4 = i2 + 1;
                roVar.start();
                return i4;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void i(Runnable runnable, boolean z2, boolean z3) {
        ge1 ie1Var;
        so soVar;
        me1.f.getClass();
        long nanoTime = System.nanoTime();
        if (runnable instanceof ge1) {
            ie1Var = (ge1) runnable;
            ie1Var.p = nanoTime;
            ie1Var.q = z2;
        } else {
            ie1Var = new ie1(runnable, nanoTime, z2);
        }
        boolean z4 = ie1Var.q;
        AtomicLongFieldUpdater atomicLongFieldUpdater = x;
        long addAndGet = z4 ? atomicLongFieldUpdater.addAndGet(this, 2097152L) : 0L;
        Thread currentThread = Thread.currentThread();
        ro roVar = currentThread instanceof ro ? (ro) currentThread : null;
        if (roVar == null || roVar.w != this) {
            roVar = null;
        }
        if (roVar != null && (soVar = roVar.r) != so.t && (ie1Var.q || soVar != so.q)) {
            roVar.v = true;
            rr1 rr1Var = roVar.p;
            if (z3) {
                ie1Var = rr1Var.a(ie1Var);
            } else {
                rr1Var.getClass();
                ge1 ge1Var = (ge1) rr1.b.getAndSet(rr1Var, ie1Var);
                ie1Var = ge1Var == null ? null : rr1Var.a(ge1Var);
            }
        }
        if (ie1Var != null) {
            if (!(ie1Var.q ? this.u.a(ie1Var) : this.t.a(ie1Var))) {
                throw new RejectedExecutionException(fo.s(new StringBuilder(), this.s, " was terminated"));
            }
        }
        if (z4) {
            if (p() || m(addAndGet)) {
                return;
            }
            p();
            return;
        }
        if (p() || m(atomicLongFieldUpdater.get(this))) {
            return;
        }
        p();
    }

    public final void k(ro roVar, int i, int i2) {
        while (true) {
            long j = w.get(this);
            int i3 = (int) (2097151 & j);
            long j2 = (2097152 + j) & (-2097152);
            if (i3 == i) {
                if (i2 == 0) {
                    Object c = roVar.c();
                    while (true) {
                        if (c == z) {
                            i3 = -1;
                            break;
                        }
                        if (c == null) {
                            i3 = 0;
                            break;
                        }
                        ro roVar2 = (ro) c;
                        int b = roVar2.b();
                        if (b != 0) {
                            i3 = b;
                            break;
                        }
                        c = roVar2.c();
                    }
                } else {
                    i3 = i2;
                }
            }
            if (i3 >= 0) {
                to toVar = this;
                if (w.compareAndSet(toVar, j, i3 | j2)) {
                    return;
                } else {
                    this = toVar;
                }
            }
        }
    }

    public final boolean m(long j) {
        int i = ((int) (2097151 & j)) - ((int) ((j & 4398044413952L) >> 21));
        if (i < 0) {
            i = 0;
        }
        int i2 = this.p;
        if (i < i2) {
            int g = g();
            if (g == 1 && i2 > 1) {
                g();
            }
            if (g > 0) {
                return true;
            }
        }
        return false;
    }

    public final boolean p() {
        to toVar;
        my myVar;
        int i;
        while (true) {
            long j = w.get(this);
            ro roVar = (ro) this.v.b((int) (2097151 & j));
            if (roVar == null) {
                roVar = null;
                toVar = this;
            } else {
                long j2 = (2097152 + j) & (-2097152);
                Object c = roVar.c();
                while (true) {
                    myVar = z;
                    if (c == myVar) {
                        i = -1;
                        break;
                    }
                    if (c == null) {
                        i = 0;
                        break;
                    }
                    ro roVar2 = (ro) c;
                    i = roVar2.b();
                    if (i != 0) {
                        break;
                    }
                    c = roVar2.c();
                    j = j;
                }
                if (i >= 0) {
                    to toVar2 = this;
                    boolean compareAndSet = w.compareAndSet(toVar2, j, i | j2);
                    toVar = toVar2;
                    if (compareAndSet) {
                        roVar.g(myVar);
                    }
                    this = toVar;
                } else {
                    continue;
                }
            }
            if (roVar == null) {
                return false;
            }
            if (ro.x.compareAndSet(roVar, -1, 0)) {
                LockSupport.unpark(roVar);
                return true;
            }
            this = toVar;
        }
    }

    public final String toString() {
        ArrayList arrayList = new ArrayList();
        x21 x21Var = this.v;
        int a = x21Var.a();
        int i = 0;
        int i2 = 0;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        for (int i6 = 1; i6 < a; i6++) {
            ro roVar = (ro) x21Var.b(i6);
            if (roVar != null) {
                rr1 rr1Var = roVar.p;
                rr1Var.getClass();
                int i7 = rr1.b.get(rr1Var) != null ? (rr1.c.get(rr1Var) - rr1.d.get(rr1Var)) + 1 : rr1.c.get(rr1Var) - rr1.d.get(rr1Var);
                int ordinal = roVar.r.ordinal();
                if (ordinal == 0) {
                    i++;
                    StringBuilder sb = new StringBuilder();
                    sb.append(i7);
                    sb.append('c');
                    arrayList.add(sb.toString());
                } else if (ordinal == 1) {
                    i2++;
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(i7);
                    sb2.append('b');
                    arrayList.add(sb2.toString());
                } else if (ordinal == 2) {
                    i3++;
                } else if (ordinal == 3) {
                    i4++;
                    if (i7 > 0) {
                        StringBuilder sb3 = new StringBuilder();
                        sb3.append(i7);
                        sb3.append('d');
                        arrayList.add(sb3.toString());
                    }
                } else {
                    if (ordinal != 4) {
                        te0.b();
                        return null;
                    }
                    i5++;
                }
            }
        }
        long j = x.get(this);
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.s);
        sb4.append('@');
        sb4.append(vs.J(this));
        sb4.append("[Pool Size {core = ");
        int i8 = this.p;
        sb4.append(i8);
        sb4.append(", max = ");
        sb4.append(this.q);
        sb4.append("}, Worker States {CPU = ");
        sb4.append(i);
        sb4.append(", blocking = ");
        sb4.append(i2);
        sb4.append(", parked = ");
        sb4.append(i3);
        sb4.append(", dormant = ");
        sb4.append(i4);
        sb4.append(", terminated = ");
        sb4.append(i5);
        sb4.append("}, running workers queues = ");
        sb4.append(arrayList);
        sb4.append(", global CPU queue size = ");
        sb4.append(this.t.c());
        sb4.append(", global blocking queue size = ");
        sb4.append(this.u.c());
        sb4.append(", Control State {created workers= ");
        sb4.append((int) (2097151 & j));
        sb4.append(", blocking tasks = ");
        sb4.append((int) ((4398044413952L & j) >> 21));
        sb4.append(", CPUs acquired = ");
        sb4.append(i8 - ((int) ((j & 9223367638808264704L) >> 42)));
        sb4.append("}]");
        return sb4.toString();
    }
}
