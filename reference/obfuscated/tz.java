package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class tz extends oz implements nu {
    public static final /* synthetic */ AtomicReferenceFieldUpdater u = AtomicReferenceFieldUpdater.newUpdater(tz.class, Object.class, "_queue$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater v = AtomicReferenceFieldUpdater.newUpdater(tz.class, Object.class, "_delayed$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater w = AtomicIntegerFieldUpdater.newUpdater(tz.class, "_isCompleted$volatile");
    private volatile /* synthetic */ Object _delayed$volatile;
    private volatile /* synthetic */ int _isCompleted$volatile;
    private volatile /* synthetic */ Object _queue$volatile;

    public final void B0(long j, rz rzVar) {
        int g;
        Thread v0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = v;
        if (w.get(this) == 1) {
            g = 1;
        } else {
            sz szVar = (sz) atomicReferenceFieldUpdater.get(this);
            if (szVar == null) {
                sz szVar2 = new sz();
                szVar2.c = j;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, szVar2) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = atomicReferenceFieldUpdater.get(this);
                obj.getClass();
                szVar = (sz) obj;
            }
            g = rzVar.g(j, szVar, this);
        }
        if (g != 0) {
            if (g == 1) {
                z0(j, rzVar);
                return;
            } else {
                if (g == 2) {
                    return;
                }
                t0.o("unexpected result");
                return;
            }
        }
        sz szVar3 = (sz) atomicReferenceFieldUpdater.get(this);
        if (szVar3 != null) {
            synchronized (szVar3) {
                rz[] rzVarArr = szVar3.a;
                r2 = rzVarArr != null ? rzVarArr[0] : null;
            }
        }
        if (r2 != rzVar || Thread.currentThread() == (v0 = v0())) {
            return;
        }
        LockSupport.unpark(v0);
    }

    @Override // defpackage.lo
    public final void G(jo joVar, Runnable runnable) {
        n0(runnable);
    }

    @Override // defpackage.oz
    public final long f0() {
        Runnable runnable;
        rz rzVar;
        my myVar = kr1.c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = u;
        if (!g0()) {
            p0();
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(this);
                if (obj == null) {
                    break;
                }
                if (!(obj instanceof am0)) {
                    if (obj != myVar) {
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                                break;
                            }
                        }
                        runnable = (Runnable) obj;
                        break loop0;
                    }
                    break;
                }
                am0 am0Var = (am0) obj;
                Object d = am0Var.d();
                if (d != am0.g) {
                    runnable = (Runnable) d;
                    break;
                }
                am0 c = am0Var.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            }
            runnable = null;
            if (runnable != null) {
                runnable.run();
                return 0L;
            }
            aa aaVar = this.s;
            if (((aaVar == null || aaVar.isEmpty()) ? Long.MAX_VALUE : 0L) != 0) {
                Object obj2 = atomicReferenceFieldUpdater.get(this);
                if (obj2 != null) {
                    if (obj2 instanceof am0) {
                        long j = am0.f.get((am0) obj2);
                        if (((int) (1073741823 & j)) != ((int) ((j & 1152921503533105152L) >> 30))) {
                            return 0L;
                        }
                    } else if (obj2 == myVar) {
                        return Long.MAX_VALUE;
                    }
                }
                sz szVar = (sz) v.get(this);
                if (szVar != null) {
                    synchronized (szVar) {
                        rz[] rzVarArr = szVar.a;
                        rzVar = rzVarArr != null ? rzVarArr[0] : null;
                    }
                    if (rzVar != null) {
                        long nanoTime = rzVar.p - System.nanoTime();
                        if (nanoTime >= 0) {
                            return nanoTime;
                        }
                    }
                }
                return Long.MAX_VALUE;
            }
        }
        return 0L;
    }

    @Override // defpackage.nu
    public final void m(long j, tf tfVar) {
        long j2 = j > 0 ? j >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j : 0L;
        if (j2 < 4611686018427387903L) {
            long nanoTime = System.nanoTime();
            pz pzVar = new pz(this, j2 + nanoTime, tfVar);
            B0(nanoTime, pzVar);
            tfVar.u(new lf(pzVar, 2));
        }
    }

    public void n0(Runnable runnable) {
        p0();
        if (!r0(runnable)) {
            ft.x.n0(runnable);
            return;
        }
        Thread v0 = v0();
        if (Thread.currentThread() != v0) {
            LockSupport.unpark(v0);
        }
    }

    public final void p0() {
        rz rzVar;
        sz szVar = (sz) v.get(this);
        if (szVar == null || jf1.b.get(szVar) == 0) {
            return;
        }
        long nanoTime = System.nanoTime();
        do {
            synchronized (szVar) {
                try {
                    rz[] rzVarArr = szVar.a;
                    rz rzVar2 = rzVarArr != null ? rzVarArr[0] : null;
                    if (rzVar2 != null) {
                        rzVar = ((nanoTime - rzVar2.p) > 0L ? 1 : ((nanoTime - rzVar2.p) == 0L ? 0 : -1)) >= 0 ? r0(rzVar2) : false ? szVar.b(0) : null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } while (rzVar != null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0062, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean r0(java.lang.Runnable r6) {
        /*
            r5 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = defpackage.tz.u
            java.lang.Object r1 = r0.get(r5)
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r2 = defpackage.tz.w
            int r2 = r2.get(r5)
            r3 = 1
            if (r2 != r3) goto L10
            goto L4a
        L10:
            if (r1 != 0) goto L21
        L12:
            r1 = 0
            boolean r1 = r0.compareAndSet(r5, r1, r6)
            if (r1 == 0) goto L1a
            goto L62
        L1a:
            java.lang.Object r1 = r0.get(r5)
            if (r1 == 0) goto L12
            goto L0
        L21:
            boolean r2 = r1 instanceof defpackage.am0
            if (r2 == 0) goto L46
            r2 = r1
            am0 r2 = (defpackage.am0) r2
            int r4 = r2.a(r6)
            if (r4 == 0) goto L62
            if (r4 == r3) goto L34
            r0 = 2
            if (r4 == r0) goto L4a
            goto L0
        L34:
            am0 r2 = r2.c()
        L38:
            boolean r3 = r0.compareAndSet(r5, r1, r2)
            if (r3 == 0) goto L3f
            goto L0
        L3f:
            java.lang.Object r3 = r0.get(r5)
            if (r3 == r1) goto L38
            goto L0
        L46:
            my r2 = defpackage.kr1.c
            if (r1 != r2) goto L4c
        L4a:
            r5 = 0
            return r5
        L4c:
            am0 r2 = new am0
            r4 = 8
            r2.<init>(r4, r3)
            r4 = r1
            java.lang.Runnable r4 = (java.lang.Runnable) r4
            r2.a(r4)
            r2.a(r6)
        L5c:
            boolean r4 = r0.compareAndSet(r5, r1, r2)
            if (r4 == 0) goto L63
        L62:
            return r3
        L63:
            java.lang.Object r4 = r0.get(r5)
            if (r4 == r1) goto L5c
            goto L0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tz.r0(java.lang.Runnable):boolean");
    }

    @Override // defpackage.oz
    public void shutdown() {
        rz b;
        if1.a.set(null);
        w.set(this, 1);
        my myVar = kr1.c;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = u;
        loop0: while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != null) {
                if (!(obj instanceof am0)) {
                    if (obj != myVar) {
                        am0 am0Var = new am0(8, true);
                        am0Var.a((Runnable) obj);
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, am0Var)) {
                            if (atomicReferenceFieldUpdater.get(this) != obj) {
                                break;
                            }
                        }
                        break loop0;
                    }
                    break;
                }
                ((am0) obj).b();
                break;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(this, null, myVar)) {
                if (atomicReferenceFieldUpdater.get(this) != null) {
                    break;
                }
            }
            break loop0;
        }
        while (f0() <= 0) {
        }
        long nanoTime = System.nanoTime();
        while (true) {
            sz szVar = (sz) v.get(this);
            if (szVar == null) {
                return;
            }
            synchronized (szVar) {
                b = jf1.b.get(szVar) > 0 ? szVar.b(0) : null;
            }
            if (b == null) {
                return;
            } else {
                z0(nanoTime, b);
            }
        }
    }

    public abstract Thread v0();

    public gw w(long j, Runnable runnable, jo joVar) {
        return gt.a.w(j, runnable, joVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0024, code lost:
    
        if ((defpackage.jf1.b.get(r0) == 0) == false) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean w0() {
        /*
            r7 = this;
            aa r0 = r7.s
            r1 = 1
            if (r0 == 0) goto La
            boolean r0 = r0.isEmpty()
            goto Lb
        La:
            r0 = r1
        Lb:
            r2 = 0
            if (r0 != 0) goto Lf
            goto L54
        Lf:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = defpackage.tz.v
            java.lang.Object r0 = r0.get(r7)
            sz r0 = (defpackage.sz) r0
            if (r0 == 0) goto L27
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r3 = defpackage.jf1.b
            int r0 = r3.get(r0)
            if (r0 != 0) goto L23
            r0 = r1
            goto L24
        L23:
            r0 = r2
        L24:
            if (r0 != 0) goto L27
            goto L54
        L27:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = defpackage.tz.u
            java.lang.Object r7 = r0.get(r7)
            if (r7 != 0) goto L30
            goto L53
        L30:
            boolean r0 = r7 instanceof defpackage.am0
            if (r0 == 0) goto L4f
            am0 r7 = (defpackage.am0) r7
            java.util.concurrent.atomic.AtomicLongFieldUpdater r0 = defpackage.am0.f
            long r3 = r0.get(r7)
            r5 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r5 = r5 & r3
            int r7 = (int) r5
            r5 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r3 = r3 & r5
            r0 = 30
            long r3 = r3 >> r0
            int r0 = (int) r3
            if (r7 != r0) goto L4e
            return r1
        L4e:
            return r2
        L4f:
            my r0 = defpackage.kr1.c
            if (r7 != r0) goto L54
        L53:
            return r1
        L54:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tz.w0():boolean");
    }

    public void z0(long j, rz rzVar) {
        ft.x.B0(j, rzVar);
    }
}
