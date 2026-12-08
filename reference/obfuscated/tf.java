package defpackage;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class tf extends yv implements rf, wo, do1 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater u = AtomicIntegerFieldUpdater.newUpdater(tf.class, "_decisionAndIndex$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater v = AtomicReferenceFieldUpdater.newUpdater(tf.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater w = AtomicReferenceFieldUpdater.newUpdater(tf.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ int _decisionAndIndex$volatile;
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;
    public final rn s;
    public final jo t;

    public tf(int i, rn rnVar) {
        super(i);
        this.s = rnVar;
        this.t = rnVar.getContext();
        this._decisionAndIndex$volatile = 536870911;
        this._state$volatile = s2.p;
    }

    public static Object C(ys0 ys0Var, Object obj, int i, t80 t80Var) {
        if (obj instanceof bk) {
            return obj;
        }
        if (i != 1 && i != 2) {
            return obj;
        }
        if (t80Var != null || (ys0Var instanceof mf)) {
            return new zj(obj, ys0Var instanceof mf ? (mf) ys0Var : null, t80Var, (Throwable) null, 16);
        }
        return obj;
    }

    public static void w(Object obj, Object obj2) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + obj + ", already has " + obj2).toString());
    }

    public final void A(Object obj, int i, t80 t80Var) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = v;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof ys0) {
                Object C = C((ys0) obj2, obj, i, t80Var);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, C)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                        break;
                    }
                }
                if (!v()) {
                    n();
                }
                o(i);
                return;
            }
            if (obj2 instanceof wf) {
                wf wfVar = (wf) obj2;
                if (wf.c.compareAndSet(wfVar, 0, 1)) {
                    if (t80Var != null) {
                        l(t80Var, wfVar.a, obj);
                        return;
                    }
                    return;
                }
            }
            te0.j(obj, "Already resumed, but proposed with update ");
            return;
        }
    }

    public final void B(lo loVar) {
        rn rnVar = this.s;
        wv wvVar = rnVar instanceof wv ? (wv) rnVar : null;
        A(ak1.a, (wvVar != null ? wvVar.s : null) == loVar ? 4 : this.r, null);
    }

    public final my D(Object obj, t80 t80Var) {
        my myVar = kr1.a;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = v;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof ys0)) {
                return null;
            }
            Object C = C((ys0) obj2, obj, this.r, t80Var);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, C)) {
                if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    break;
                }
            }
            if (!v()) {
                n();
            }
            return myVar;
        }
    }

    @Override // defpackage.rf
    public final my a(Object obj, t80 t80Var) {
        return D(obj, t80Var);
    }

    @Override // defpackage.do1
    public final void b(g61 g61Var, int i) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = u;
            i2 = atomicIntegerFieldUpdater.get(this);
            if ((i2 & 536870911) != 536870911) {
                t0.o("invokeOnCancellation should be called at most once");
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, ((i2 >> 29) << 29) + i));
        u(g61Var);
    }

    @Override // defpackage.rf
    public final boolean c(Throwable th) {
        Throwable th2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = v;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof ys0)) {
                return false;
            }
            boolean z = (obj instanceof mf) || (obj instanceof g61);
            if (th == null) {
                th2 = new CancellationException("Continuation " + this + " was cancelled normally");
            } else {
                th2 = th;
            }
            wf wfVar = new wf(th2, z);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, wfVar)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            ys0 ys0Var = (ys0) obj;
            if (ys0Var instanceof mf) {
                k((mf) obj, th);
            } else if (ys0Var instanceof g61) {
                m((g61) obj, th);
            }
            if (!v()) {
                n();
            }
            o(this.r);
            return true;
        }
    }

    @Override // defpackage.yv
    public final void d(CancellationException cancellationException) {
        CancellationException cancellationException2;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = v;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof ys0) {
                t0.o("Not completed");
                return;
            }
            if (obj instanceof bk) {
                return;
            }
            if (!(obj instanceof zj)) {
                cancellationException2 = cancellationException;
                zj zjVar = new zj(obj, (mf) null, (t80) null, cancellationException2, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, zjVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                        break;
                    }
                }
                return;
            }
            zj zjVar2 = (zj) obj;
            if (zjVar2.e != null) {
                t0.o("Must be called at most once");
                return;
            }
            zj a = zj.a(zjVar2, null, cancellationException, 15);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, a)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    cancellationException2 = cancellationException;
                }
            }
            mf mfVar = zjVar2.b;
            if (mfVar != null) {
                k(mfVar, cancellationException);
            }
            t80 t80Var = zjVar2.c;
            if (t80Var != null) {
                l(t80Var, cancellationException, zjVar2.a);
                return;
            }
            return;
            cancellationException = cancellationException2;
        }
    }

    @Override // defpackage.yv
    public final rn e() {
        return this.s;
    }

    @Override // defpackage.rf
    public final void f(Object obj) {
        o(this.r);
    }

    @Override // defpackage.yv
    public final Throwable g(Object obj) {
        Throwable g = super.g(obj);
        if (g != null) {
            return g;
        }
        return null;
    }

    @Override // defpackage.wo
    public final wo getCallerFrame() {
        rn rnVar = this.s;
        if (rnVar instanceof wo) {
            return (wo) rnVar;
        }
        return null;
    }

    @Override // defpackage.rn
    public final jo getContext() {
        return this.t;
    }

    @Override // defpackage.yv
    public final Object h(Object obj) {
        return obj instanceof zj ? ((zj) obj).a : obj;
    }

    @Override // defpackage.rf
    public final boolean isActive() {
        return v.get(this) instanceof ys0;
    }

    @Override // defpackage.yv
    public final Object j() {
        return v.get(this);
    }

    public final void k(mf mfVar, Throwable th) {
        try {
            mfVar.a(th);
        } catch (Throwable th2) {
            vs.P(this.t, new ck("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void l(t80 t80Var, Throwable th, Object obj) {
        jo joVar = this.t;
        try {
            t80Var.invoke(th, obj, joVar);
        } catch (Throwable th2) {
            vs.P(joVar, new ck("Exception in resume onCancellation handler for " + this, th2));
        }
    }

    public final void m(g61 g61Var, Throwable th) {
        jo joVar = this.t;
        int i = u.get(this) & 536870911;
        if (i == 536870911) {
            t0.o("The index for Segment.onCancellation(..) is broken");
            return;
        }
        try {
            g61Var.h(i, joVar);
        } catch (Throwable th2) {
            vs.P(joVar, new ck("Exception in invokeOnCancellation handler for " + this, th2));
        }
    }

    public final void n() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = w;
        gw gwVar = (gw) atomicReferenceFieldUpdater.get(this);
        if (gwVar == null) {
            return;
        }
        gwVar.e();
        atomicReferenceFieldUpdater.set(this, ws0.p);
    }

    public final void o(int i) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        do {
            atomicIntegerFieldUpdater = u;
            i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = i2 >> 29;
            if (i3 != 0) {
                if (i3 != 1) {
                    t0.o("Already resumed");
                    return;
                }
                boolean z = i == 4;
                rn rnVar = this.s;
                if (!z && (rnVar instanceof wv)) {
                    boolean z2 = i == 1 || i == 2;
                    int i4 = this.r;
                    if (z2 == (i4 == 1 || i4 == 2)) {
                        wv wvVar = (wv) rnVar;
                        lo loVar = wvVar.s;
                        jo context = wvVar.t.getContext();
                        if (ef0.z0(loVar, context)) {
                            ef0.y0(loVar, context, this);
                            return;
                        }
                        oz a = if1.a();
                        if (a.q >= 4294967296L) {
                            a.b0(this);
                            return;
                        }
                        a.c0(true);
                        try {
                            zu0.g0(this, rnVar, true);
                            do {
                            } while (a.g0());
                        } finally {
                            try {
                                return;
                            } finally {
                            }
                        }
                        return;
                    }
                }
                zu0.g0(this, rnVar, z);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, 1073741824 + (536870911 & i2)));
    }

    public Throwable p(pg0 pg0Var) {
        return pg0Var.k();
    }

    public final Object q() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i;
        dg0 dg0Var;
        boolean v2 = v();
        do {
            atomicIntegerFieldUpdater = u;
            i = atomicIntegerFieldUpdater.get(this);
            int i2 = i >> 29;
            if (i2 != 0) {
                if (i2 != 2) {
                    t0.o("Already suspended");
                    return null;
                }
                if (v2) {
                    y();
                }
                Object obj = v.get(this);
                if (obj instanceof bk) {
                    throw ((bk) obj).a;
                }
                int i3 = this.r;
                if ((i3 != 1 && i3 != 2) || (dg0Var = (dg0) this.t.get(wa.v)) == null || dg0Var.isActive()) {
                    return h(obj);
                }
                CancellationException k = dg0Var.k();
                d(k);
                throw k;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i, 536870912 + (536870911 & i)));
        if (((gw) w.get(this)) == null) {
            s();
        }
        if (v2) {
            y();
        }
        return vo.p;
    }

    public final void r() {
        gw s = s();
        if (s == null || (v.get(this) instanceof ys0)) {
            return;
        }
        s.e();
        w.set(this, ws0.p);
    }

    @Override // defpackage.rn
    public final void resumeWith(Object obj) {
        Throwable b = m31.b(obj);
        if (b != null) {
            obj = new bk(b, false);
        }
        A(obj, this.r, null);
    }

    public final gw s() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        dg0 dg0Var = (dg0) this.t.get(wa.v);
        if (dg0Var == null) {
            return null;
        }
        gw x = fu1.x(dg0Var, true, new ih(this, 0));
        do {
            atomicReferenceFieldUpdater = w;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, x)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return x;
    }

    public final void t(o80 o80Var) {
        u(new lf(o80Var, 1));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(x());
        sb.append('(');
        sb.append(vs.m0(this.s));
        sb.append("){");
        Object obj = v.get(this);
        sb.append(obj instanceof ys0 ? "Active" : obj instanceof wf ? "Cancelled" : "Completed");
        sb.append("}@");
        sb.append(vs.J(this));
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00aa, code lost:
    
        w(r8, r2);
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00ad, code lost:
    
        throw null;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u(defpackage.ys0 r8) {
        /*
            r7 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = defpackage.tf.v
            java.lang.Object r2 = r0.get(r7)
            boolean r1 = r2 instanceof defpackage.s2
            if (r1 == 0) goto L19
        La:
            boolean r1 = r0.compareAndSet(r7, r2, r8)
            if (r1 == 0) goto L12
            goto La1
        L12:
            java.lang.Object r1 = r0.get(r7)
            if (r1 == r2) goto La
            goto L0
        L19:
            boolean r1 = r2 instanceof defpackage.mf
            r3 = 0
            if (r1 != 0) goto Laa
            boolean r1 = r2 instanceof defpackage.g61
            if (r1 != 0) goto Laa
            boolean r1 = r2 instanceof defpackage.bk
            if (r1 == 0) goto L50
            r0 = r2
            bk r0 = (defpackage.bk) r0
            java.util.concurrent.atomic.AtomicIntegerFieldUpdater r1 = defpackage.bk.b
            r4 = 0
            r5 = 1
            boolean r1 = r1.compareAndSet(r0, r4, r5)
            if (r1 == 0) goto L4c
            boolean r1 = r2 instanceof defpackage.wf
            if (r1 == 0) goto La1
            java.lang.Throwable r0 = r0.a
            boolean r1 = r8 instanceof defpackage.mf
            if (r1 == 0) goto L43
            mf r8 = (defpackage.mf) r8
            r7.k(r8, r0)
            return
        L43:
            r8.getClass()
            g61 r8 = (defpackage.g61) r8
            r7.m(r8, r0)
            return
        L4c:
            w(r8, r2)
            throw r3
        L50:
            boolean r1 = r2 instanceof defpackage.zj
            if (r1 == 0) goto L87
            r1 = r2
            zj r1 = (defpackage.zj) r1
            mf r4 = r1.b
            if (r4 != 0) goto L83
            boolean r4 = r8 instanceof defpackage.g61
            if (r4 == 0) goto L60
            return
        L60:
            r8.getClass()
            r4 = r8
            mf r4 = (defpackage.mf) r4
            java.lang.Throwable r5 = r1.e
            if (r5 == 0) goto L6e
            r7.k(r4, r5)
            return
        L6e:
            r5 = 29
            zj r1 = defpackage.zj.a(r1, r4, r3, r5)
        L74:
            boolean r3 = r0.compareAndSet(r7, r2, r1)
            if (r3 == 0) goto L7b
            goto La1
        L7b:
            java.lang.Object r3 = r0.get(r7)
            if (r3 == r2) goto L74
            goto L0
        L83:
            w(r8, r2)
            throw r3
        L87:
            boolean r1 = r8 instanceof defpackage.g61
            if (r1 == 0) goto L8c
            return
        L8c:
            r8.getClass()
            r3 = r8
            mf r3 = (defpackage.mf) r3
            zj r1 = new zj
            r5 = 0
            r6 = 28
            r4 = 0
            r1.<init>(r2, r3, r4, r5, r6)
        L9b:
            boolean r3 = r0.compareAndSet(r7, r2, r1)
            if (r3 == 0) goto La2
        La1:
            return
        La2:
            java.lang.Object r3 = r0.get(r7)
            if (r3 == r2) goto L9b
            goto L0
        Laa:
            w(r8, r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.tf.u(ys0):void");
    }

    public final boolean v() {
        if (this.r == 2) {
            return wv.w.get((wv) this.s) != null;
        }
        return false;
    }

    public String x() {
        return "CancellableContinuation";
    }

    public final void y() {
        rn rnVar = this.s;
        Throwable th = null;
        wv wvVar = rnVar instanceof wv ? (wv) rnVar : null;
        if (wvVar != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = wv.w;
            loop0: while (true) {
                Object obj = atomicReferenceFieldUpdater.get(wvVar);
                my myVar = ef0.c;
                if (obj == myVar) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(wvVar, myVar, this)) {
                        if (atomicReferenceFieldUpdater.get(wvVar) != myVar) {
                            break;
                        }
                    }
                    break loop0;
                } else {
                    if (!(obj instanceof Throwable)) {
                        te0.j(obj, "Inconsistent state ");
                        return;
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(wvVar, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(wvVar) != obj) {
                            t0.k("Failed requirement.");
                            return;
                        }
                    }
                    th = (Throwable) obj;
                }
            }
            if (th == null) {
                return;
            }
            n();
            c(th);
        }
    }

    public final void z(Object obj, t80 t80Var) {
        A(obj, this.r, t80Var);
    }
}
