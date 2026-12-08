package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ro extends Thread {
    public static final /* synthetic */ AtomicIntegerFieldUpdater x = AtomicIntegerFieldUpdater.newUpdater(ro.class, "workerCtl$volatile");
    private volatile int indexInArray;
    private volatile Object nextParkedWorker;
    public final rr1 p;
    public final w11 q;
    public so r;
    public long s;
    public long t;
    public int u;
    public boolean v;
    public final /* synthetic */ to w;
    private volatile /* synthetic */ int workerCtl$volatile;

    public ro(to toVar, int i) {
        this.w = toVar;
        setDaemon(true);
        setContextClassLoader(to.class.getClassLoader());
        this.p = new rr1();
        this.q = new w11();
        this.r = so.s;
        this.nextParkedWorker = to.z;
        int nanoTime = (int) System.nanoTime();
        this.u = nanoTime == 0 ? 42 : nanoTime;
        f(i);
    }

    public final ge1 a(boolean z) {
        ge1 e;
        ge1 e2;
        long j;
        so soVar = this.r;
        to toVar = this.w;
        ge1 ge1Var = null;
        rr1 rr1Var = this.p;
        so soVar2 = so.p;
        if (soVar != soVar2) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = to.x;
            do {
                j = atomicLongFieldUpdater.get(toVar);
                if (((int) ((9223367638808264704L & j) >> 42)) == 0) {
                    rr1Var.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = rr1.b;
                        ge1 ge1Var2 = (ge1) atomicReferenceFieldUpdater.get(rr1Var);
                        if (ge1Var2 != null && ge1Var2.q) {
                            while (!atomicReferenceFieldUpdater.compareAndSet(rr1Var, ge1Var2, null)) {
                                if (atomicReferenceFieldUpdater.get(rr1Var) != ge1Var2) {
                                    break;
                                }
                            }
                            ge1Var = ge1Var2;
                            break loop1;
                        }
                    }
                    int i = rr1.d.get(rr1Var);
                    int i2 = rr1.c.get(rr1Var);
                    while (true) {
                        if (i == i2 || rr1.e.get(rr1Var) == 0) {
                            break;
                        }
                        i2--;
                        ge1 c = rr1Var.c(i2, true);
                        if (c != null) {
                            ge1Var = c;
                            break;
                        }
                    }
                    if (ge1Var != null) {
                        return ge1Var;
                    }
                    ge1 ge1Var3 = (ge1) toVar.u.d();
                    return ge1Var3 == null ? i(1) : ge1Var3;
                }
            } while (!to.x.compareAndSet(toVar, j, j - 4398046511104L));
            this.r = soVar2;
        }
        if (z) {
            boolean z2 = d(toVar.p * 2) == 0;
            if (z2 && (e2 = e()) != null) {
                return e2;
            }
            rr1Var.getClass();
            ge1 ge1Var4 = (ge1) rr1.b.getAndSet(rr1Var, null);
            if (ge1Var4 == null) {
                ge1Var4 = rr1Var.b();
            }
            if (ge1Var4 != null) {
                return ge1Var4;
            }
            if (!z2 && (e = e()) != null) {
                return e;
            }
        } else {
            ge1 e3 = e();
            if (e3 != null) {
                return e3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i) {
        int i2 = this.u;
        int i3 = i2 ^ (i2 << 13);
        int i4 = i3 ^ (i3 >> 17);
        int i5 = i4 ^ (i4 << 5);
        this.u = i5;
        int i6 = i - 1;
        return (i6 & i) == 0 ? i6 & i5 : (Integer.MAX_VALUE & i5) % i;
    }

    public final ge1 e() {
        int d = d(2);
        to toVar = this.w;
        ha0 ha0Var = toVar.u;
        ha0 ha0Var2 = toVar.t;
        if (d == 0) {
            ge1 ge1Var = (ge1) ha0Var2.d();
            return ge1Var != null ? ge1Var : (ge1) ha0Var.d();
        }
        ge1 ge1Var2 = (ge1) ha0Var.d();
        return ge1Var2 != null ? ge1Var2 : (ge1) ha0Var2.d();
    }

    public final void f(int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.w.s);
        sb.append("-worker-");
        sb.append(i == 0 ? "TERMINATED" : String.valueOf(i));
        setName(sb.toString());
        this.indexInArray = i;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(so soVar) {
        so soVar2 = this.r;
        boolean z = soVar2 == so.p;
        if (z) {
            to.x.addAndGet(this.w, 4398046511104L);
        }
        if (soVar2 != soVar) {
            this.r = soVar;
        }
        return z;
    }

    public final ge1 i(int i) {
        long j;
        ge1 ge1Var;
        long j2;
        long j3;
        ge1 ge1Var2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = to.x;
        to toVar = this.w;
        int i2 = (int) (atomicLongFieldUpdater.get(toVar) & 2097151);
        ge1 ge1Var3 = null;
        if (i2 < 2) {
            return null;
        }
        int d = d(i2);
        int i3 = 0;
        long j4 = Long.MAX_VALUE;
        while (i3 < i2) {
            d++;
            if (d > i2) {
                d = 1;
            }
            ro roVar = (ro) toVar.v.b(d);
            if (roVar != null && roVar != this) {
                rr1 rr1Var = roVar.p;
                if (i == 3) {
                    ge1Var = rr1Var.b();
                    j = 0;
                } else {
                    rr1Var.getClass();
                    int i4 = rr1.d.get(rr1Var);
                    int i5 = rr1.c.get(rr1Var);
                    boolean z = i == 1;
                    while (true) {
                        if (i4 == i5) {
                            j = 0;
                            break;
                        }
                        j = 0;
                        if (!z || rr1.e.get(rr1Var) != 0) {
                            int i6 = i4 + 1;
                            ge1Var = rr1Var.c(i4, z);
                            if (ge1Var != null) {
                                break;
                            }
                            i4 = i6;
                        } else {
                            break;
                        }
                    }
                    ge1Var = ge1Var3;
                }
                w11 w11Var = this.q;
                if (ge1Var != null) {
                    w11Var.p = ge1Var;
                    ge1Var2 = ge1Var3;
                    j3 = -1;
                    j2 = -1;
                } else {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = rr1.b;
                        ge1 ge1Var4 = (ge1) atomicReferenceFieldUpdater.get(rr1Var);
                        if (ge1Var4 == null) {
                            j2 = -1;
                            break;
                        }
                        j2 = -1;
                        if (((ge1Var4.q ? 1 : 2) & i) == 0) {
                            break;
                        }
                        me1.f.getClass();
                        rr1 rr1Var2 = rr1Var;
                        long nanoTime = System.nanoTime() - ge1Var4.p;
                        long j5 = me1.b;
                        if (nanoTime < j5) {
                            j3 = j5 - nanoTime;
                            ge1Var2 = null;
                            break;
                        }
                        do {
                            ge1Var2 = null;
                            if (atomicReferenceFieldUpdater.compareAndSet(rr1Var2, ge1Var4, null)) {
                                w11Var.p = ge1Var4;
                                j3 = -1;
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(rr1Var2) == ge1Var4);
                        rr1Var = rr1Var2;
                        ge1Var3 = null;
                    }
                    j3 = -2;
                    ge1Var2 = ge1Var3;
                }
                if (j3 == j2) {
                    ge1 ge1Var5 = (ge1) w11Var.p;
                    w11Var.p = ge1Var2;
                    return ge1Var5;
                }
                if (j3 > j) {
                    j4 = Math.min(j4, j3);
                }
            }
            i3++;
            ge1Var3 = null;
        }
        if (j4 == Long.MAX_VALUE) {
            j4 = 0;
        }
        this.t = j4;
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:80:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0004, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0004, code lost:
    
        continue;
     */
    @Override // java.lang.Thread, java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run() {
        /*
            Method dump skipped, instructions count: 417
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ro.run():void");
    }
}
