package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class p61 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(p61.class, Object.class, "head$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater c = AtomicLongFieldUpdater.newUpdater(p61.class, "deqIdx$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater d = AtomicReferenceFieldUpdater.newUpdater(p61.class, Object.class, "tail$volatile");
    public static final /* synthetic */ AtomicLongFieldUpdater e = AtomicLongFieldUpdater.newUpdater(p61.class, "enqIdx$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(p61.class, "_availablePermits$volatile");
    private volatile /* synthetic */ int _availablePermits$volatile;
    public final sf a;
    private volatile /* synthetic */ long deqIdx$volatile;
    private volatile /* synthetic */ long enqIdx$volatile;
    private volatile /* synthetic */ Object head$volatile;
    private volatile /* synthetic */ Object tail$volatile;

    public p61() {
        r61 r61Var = new r61(0L, null, 2);
        this.head$volatile = r61Var;
        this.tail$volatile = r61Var;
        this._availablePermits$volatile = 1;
        this.a = new sf(this, 2);
    }

    public final void a(wr0 wr0Var) {
        Object x;
        r61 r61Var;
        tf tfVar = wr0Var.p;
        xr0 xr0Var = wr0Var.q;
        while (true) {
            int andDecrement = f.getAndDecrement(this);
            if (andDecrement <= 1) {
                int i = 0;
                ak1 ak1Var = ak1.a;
                if (andDecrement > 0) {
                    xr0.g.set(xr0Var, null);
                    tfVar.A(ak1Var, tfVar.r, new sf(new c(xr0Var, wr0Var), i));
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = d;
                r61 r61Var2 = (r61) atomicReferenceFieldUpdater.get(this);
                long andIncrement = e.getAndIncrement(this);
                n61 n61Var = n61.p;
                long j = andIncrement / q61.f;
                while (true) {
                    x = sc.x(r61Var2, j, n61Var);
                    if (!qd.v(x)) {
                        g61 q = qd.q(x);
                        while (true) {
                            g61 g61Var = (g61) atomicReferenceFieldUpdater.get(this);
                            r61Var = r61Var2;
                            if (g61Var.r >= q.r) {
                                break;
                            }
                            if (!q.j()) {
                                break;
                            }
                            while (!atomicReferenceFieldUpdater.compareAndSet(this, g61Var, q)) {
                                if (atomicReferenceFieldUpdater.get(this) != g61Var) {
                                    if (q.f()) {
                                        q.e();
                                    }
                                    r61Var2 = r61Var;
                                }
                            }
                            if (g61Var.f()) {
                                g61Var.e();
                            }
                        }
                    } else {
                        break;
                    }
                    r61Var2 = r61Var;
                }
                r61 r61Var3 = (r61) qd.q(x);
                AtomicReferenceArray atomicReferenceArray = r61Var3.t;
                int i2 = (int) (andIncrement % q61.f);
                while (!atomicReferenceArray.compareAndSet(i2, null, wr0Var)) {
                    if (atomicReferenceArray.get(i2) != null) {
                        my myVar = q61.b;
                        my myVar2 = q61.c;
                        while (!atomicReferenceArray.compareAndSet(i2, myVar, myVar2)) {
                            if (atomicReferenceArray.get(i2) != myVar) {
                                break;
                            }
                        }
                        xr0.g.set(xr0Var, null);
                        tfVar.A(ak1Var, tfVar.r, new sf(new c(xr0Var, wr0Var), 0));
                        return;
                    }
                }
                wr0Var.b(r61Var3, i2);
                return;
            }
        }
    }

    public final void b() {
        boolean z;
        int i;
        Object x;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            z = true;
            if (andIncrement >= 1) {
                do {
                    i = atomicIntegerFieldUpdater.get(this);
                    if (i <= 1) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 1));
                w31.h("The number of released permits cannot be greater than 1");
                return;
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b;
            r61 r61Var = (r61) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = c.getAndIncrement(this);
            long j = andIncrement2 / q61.f;
            o61 o61Var = o61.p;
            while (true) {
                x = sc.x(r61Var, j, o61Var);
                if (!qd.v(x)) {
                    g61 q = qd.q(x);
                    while (true) {
                        g61 g61Var = (g61) atomicReferenceFieldUpdater.get(this);
                        if (g61Var.r >= q.r) {
                            break;
                        }
                        if (!q.j()) {
                            break;
                        }
                        while (!atomicReferenceFieldUpdater.compareAndSet(this, g61Var, q)) {
                            if (atomicReferenceFieldUpdater.get(this) != g61Var) {
                                if (q.f()) {
                                    q.e();
                                }
                            }
                        }
                        if (g61Var.f()) {
                            g61Var.e();
                        }
                    }
                } else {
                    break;
                }
            }
            r61 r61Var2 = (r61) qd.q(x);
            AtomicReferenceArray atomicReferenceArray = r61Var2.t;
            r61Var2.b();
            boolean z2 = false;
            if (r61Var2.r <= j) {
                int i2 = (int) (andIncrement2 % q61.f);
                Object andSet = atomicReferenceArray.getAndSet(i2, q61.b);
                if (andSet == null) {
                    int i3 = q61.a;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= i3) {
                            my myVar = q61.b;
                            my myVar2 = q61.d;
                            while (true) {
                                if (atomicReferenceArray.compareAndSet(i2, myVar, myVar2)) {
                                    z2 = true;
                                    break;
                                } else if (atomicReferenceArray.get(i2) != myVar) {
                                    break;
                                }
                            }
                            z = true ^ z2;
                        } else if (atomicReferenceArray.get(i2) == q61.c) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                } else if (andSet != q61.e) {
                    boolean z3 = andSet instanceof rf;
                    ak1 ak1Var = ak1.a;
                    if (z3) {
                        rf rfVar = (rf) andSet;
                        my a = rfVar.a(ak1Var, this.a);
                        if (a != null) {
                            rfVar.f(a);
                        }
                    } else if (!(andSet instanceof l61)) {
                        te0.j(andSet, "unexpected: ");
                        return;
                    } else if (((l61) andSet).h(this, ak1Var) == 0) {
                    }
                }
            }
            z = false;
        } while (!z);
    }
}
