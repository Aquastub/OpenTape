package defpackage;

import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class pg0 implements dg0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater p = AtomicReferenceFieldUpdater.newUpdater(pg0.class, Object.class, "_state$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater q = AtomicReferenceFieldUpdater.newUpdater(pg0.class, Object.class, "_parentHandle$volatile");
    private volatile /* synthetic */ Object _parentHandle$volatile;
    private volatile /* synthetic */ Object _state$volatile;

    public pg0(boolean z) {
        this._state$volatile = z ? sc.i : sc.h;
    }

    public static kh R(xl0 xl0Var) {
        while (xl0Var.h()) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = xl0.q;
            xl0 c = xl0Var.c();
            if (c == null) {
                Object obj = atomicReferenceFieldUpdater.get(xl0Var);
                while (true) {
                    xl0Var = (xl0) obj;
                    if (!xl0Var.h()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(xl0Var);
                }
            } else {
                xl0Var = c;
            }
        }
        while (true) {
            xl0Var = xl0Var.g();
            if (!xl0Var.h()) {
                if (xl0Var instanceof kh) {
                    return (kh) xl0Var;
                }
                if (xl0Var instanceof us0) {
                    return null;
                }
            }
        }
    }

    public static String Y(Object obj) {
        if (!(obj instanceof lg0)) {
            return obj instanceof td0 ? ((td0) obj).isActive() ? "Active" : "New" : obj instanceof bk ? "Cancelled" : "Completed";
        }
        lg0 lg0Var = (lg0) obj;
        return lg0Var.d() ? "Cancelling" : lg0.q.get(lg0Var) == 1 ? "Completing" : "Active";
    }

    public final Object B(lg0 lg0Var, Object obj) {
        Throwable D;
        bk bkVar = obj instanceof bk ? (bk) obj : null;
        Throwable th = bkVar != null ? bkVar.a : null;
        synchronized (lg0Var) {
            lg0Var.d();
            ArrayList e = lg0Var.e(th);
            D = D(lg0Var, e);
            if (D != null && e.size() > 1) {
                Set newSetFromMap = Collections.newSetFromMap(new IdentityHashMap(e.size()));
                int size = e.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = e.get(i);
                    i++;
                    Throwable th2 = (Throwable) obj2;
                    if (th2 != D && th2 != D && !(th2 instanceof CancellationException) && newSetFromMap.add(th2)) {
                        sc.e(D, th2);
                    }
                }
            }
        }
        if (D != null && D != th) {
            obj = new bk(D, false);
        }
        if (D != null && (u(D) || I(D))) {
            obj.getClass();
            bk.b.compareAndSet((bk) obj, 0, 1);
        }
        T(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = p;
        Object ud0Var = obj instanceof td0 ? new ud0((td0) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, lg0Var, ud0Var) && atomicReferenceFieldUpdater.get(this) == lg0Var) {
        }
        x(lg0Var, obj);
        return obj;
    }

    public final Object C() {
        Object obj = p.get(this);
        if (obj instanceof td0) {
            t0.o("This job has not completed yet");
            return null;
        }
        if (obj instanceof bk) {
            throw ((bk) obj).a;
        }
        return sc.Z(obj);
    }

    public final Throwable D(lg0 lg0Var, ArrayList arrayList) {
        Object obj;
        Object obj2 = null;
        if (arrayList.isEmpty()) {
            if (lg0Var.d()) {
                return new eg0(v(), null, this);
            }
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                obj = null;
                break;
            }
            obj = arrayList.get(i2);
            i2++;
            if (!(((Throwable) obj) instanceof CancellationException)) {
                break;
            }
        }
        Throwable th = (Throwable) obj;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof tf1) {
            int size2 = arrayList.size();
            while (true) {
                if (i >= size2) {
                    break;
                }
                Object obj3 = arrayList.get(i);
                i++;
                Throwable th3 = (Throwable) obj3;
                if (th3 != th2 && (th3 instanceof tf1)) {
                    obj2 = obj3;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj2;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean E() {
        return true;
    }

    public final y4 F() {
        ng0 ng0Var = ng0.p;
        oi1.f(3, ng0Var);
        og0 og0Var = og0.p;
        oi1.f(3, og0Var);
        return new y4(this, ng0Var, og0Var, null);
    }

    public boolean G() {
        return this instanceof xj;
    }

    public final us0 H(td0 td0Var) {
        us0 a = td0Var.a();
        if (a != null) {
            return a;
        }
        if (td0Var instanceof ty) {
            return new us0();
        }
        if (td0Var instanceof ig0) {
            W((ig0) td0Var);
            return null;
        }
        te0.j(td0Var, "State should have list: ");
        return null;
    }

    public boolean I(Throwable th) {
        return false;
    }

    public final void K(dg0 dg0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = q;
        ws0 ws0Var = ws0.p;
        if (dg0Var == null) {
            atomicReferenceFieldUpdater.set(this, ws0Var);
            return;
        }
        dg0Var.start();
        jh q2 = dg0Var.q(this);
        atomicReferenceFieldUpdater.set(this, q2);
        if (M()) {
            q2.e();
            atomicReferenceFieldUpdater.set(this, ws0Var);
        }
    }

    public final gw L(boolean z, ig0 ig0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        ws0 ws0Var;
        boolean z2;
        boolean b;
        ig0Var.s = this;
        loop0: while (true) {
            atomicReferenceFieldUpdater = p;
            Object obj = atomicReferenceFieldUpdater.get(this);
            boolean z3 = obj instanceof ty;
            ws0Var = ws0.p;
            z2 = true;
            if (!z3) {
                if (!(obj instanceof td0)) {
                    z2 = false;
                    break;
                }
                td0 td0Var = (td0) obj;
                us0 a = td0Var.a();
                if (a == null) {
                    W((ig0) obj);
                } else {
                    if (ig0Var.j()) {
                        lg0 lg0Var = td0Var instanceof lg0 ? (lg0) td0Var : null;
                        Throwable c = lg0Var != null ? lg0Var.c() : null;
                        if (c == null) {
                            b = a.b(ig0Var, 5);
                        } else if (z) {
                            ig0Var.k(c);
                            return ws0Var;
                        }
                    } else {
                        b = a.b(ig0Var, 1);
                    }
                    if (b) {
                        break;
                    }
                }
            } else {
                ty tyVar = (ty) obj;
                if (tyVar.p) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, ig0Var)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    break loop0;
                }
                V(tyVar);
            }
        }
        if (z2) {
            return ig0Var;
        }
        if (z) {
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            bk bkVar = obj2 instanceof bk ? (bk) obj2 : null;
            ig0Var.k(bkVar != null ? bkVar.a : null);
        }
        return ws0Var;
    }

    public final boolean M() {
        return !(p.get(this) instanceof td0);
    }

    public boolean N() {
        return this instanceof mc;
    }

    public final boolean O(Object obj) {
        Object Z;
        do {
            Z = Z(p.get(this), obj);
            if (Z == sc.c) {
                return false;
            }
            if (Z == sc.d) {
                return true;
            }
        } while (Z == sc.e);
        n(Z);
        return true;
    }

    public final Object P(Object obj) {
        Object Z;
        do {
            Z = Z(p.get(this), obj);
            if (Z == sc.c) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                bk bkVar = obj instanceof bk ? (bk) obj : null;
                throw new IllegalStateException(str, bkVar != null ? bkVar.a : null);
            }
        } while (Z == sc.e);
        return Z;
    }

    public String Q() {
        return getClass().getSimpleName();
    }

    public final void S(us0 us0Var, Throwable th) {
        us0Var.b(new sk0(4), 4);
        Object obj = xl0.p.get(us0Var);
        obj.getClass();
        ck ckVar = null;
        for (xl0 xl0Var = (xl0) obj; !xl0Var.equals(us0Var); xl0Var = xl0Var.g()) {
            if ((xl0Var instanceof ig0) && ((ig0) xl0Var).j()) {
                try {
                    ((ig0) xl0Var).k(th);
                } catch (Throwable th2) {
                    if (ckVar != null) {
                        sc.e(ckVar, th2);
                    } else {
                        ckVar = new ck("Exception in completion handler " + xl0Var + " for " + this, th2);
                    }
                }
            }
        }
        if (ckVar != null) {
            J(ckVar);
        }
        u(th);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [sd0] */
    public final void V(ty tyVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        us0 us0Var = new us0();
        if (!tyVar.p) {
            us0Var = new sd0(us0Var);
        }
        do {
            atomicReferenceFieldUpdater = p;
            if (atomicReferenceFieldUpdater.compareAndSet(this, tyVar, us0Var)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == tyVar);
    }

    public final void W(ig0 ig0Var) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        us0 us0Var = new us0();
        ig0Var.getClass();
        xl0.q.set(us0Var, ig0Var);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = xl0.p;
        atomicReferenceFieldUpdater2.set(us0Var, ig0Var);
        loop0: while (true) {
            if (atomicReferenceFieldUpdater2.get(ig0Var) == ig0Var) {
                while (!atomicReferenceFieldUpdater2.compareAndSet(ig0Var, ig0Var, us0Var)) {
                    if (atomicReferenceFieldUpdater2.get(ig0Var) != ig0Var) {
                        break;
                    }
                }
                us0Var.f(ig0Var);
                break loop0;
            }
            break;
        }
        xl0 g = ig0Var.g();
        do {
            atomicReferenceFieldUpdater = p;
            if (atomicReferenceFieldUpdater.compareAndSet(this, ig0Var, g)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == ig0Var);
    }

    public final int X(Object obj) {
        boolean z = obj instanceof ty;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = p;
        if (z) {
            if (((ty) obj).p) {
                return 0;
            }
            ty tyVar = sc.i;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, tyVar)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            U();
            return 1;
        }
        if (!(obj instanceof sd0)) {
            return 0;
        }
        us0 us0Var = ((sd0) obj).p;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, us0Var)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        U();
        return 1;
    }

    public final Object Z(Object obj, Object obj2) {
        if (!(obj instanceof td0)) {
            return sc.c;
        }
        if (((obj instanceof ty) || (obj instanceof ig0)) && !(obj instanceof kh) && !(obj2 instanceof bk)) {
            td0 td0Var = (td0) obj;
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = p;
            Object ud0Var = obj2 instanceof td0 ? new ud0((td0) obj2) : obj2;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, td0Var, ud0Var)) {
                if (atomicReferenceFieldUpdater.get(this) != td0Var) {
                    return sc.e;
                }
            }
            T(obj2);
            x(td0Var, obj2);
            return obj2;
        }
        td0 td0Var2 = (td0) obj;
        us0 H = H(td0Var2);
        if (H == null) {
            return sc.e;
        }
        lg0 lg0Var = td0Var2 instanceof lg0 ? (lg0) td0Var2 : null;
        if (lg0Var == null) {
            lg0Var = new lg0(H, null);
        }
        synchronized (lg0Var) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = lg0.q;
            if (atomicIntegerFieldUpdater.get(lg0Var) == 1) {
                return sc.c;
            }
            atomicIntegerFieldUpdater.set(lg0Var, 1);
            if (lg0Var != td0Var2) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = p;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, td0Var2, lg0Var)) {
                    if (atomicReferenceFieldUpdater2.get(this) != td0Var2) {
                        return sc.e;
                    }
                }
            }
            boolean d = lg0Var.d();
            bk bkVar = obj2 instanceof bk ? (bk) obj2 : null;
            if (bkVar != null) {
                lg0Var.b(bkVar.a);
            }
            Throwable c = d ? null : lg0Var.c();
            if (c != null) {
                S(H, c);
            }
            kh R = R(H);
            if (R != null && a0(lg0Var, R, obj2)) {
                return sc.d;
            }
            H.b(new sk0(2), 2);
            kh R2 = R(H);
            return (R2 == null || !a0(lg0Var, R2, obj2)) ? B(lg0Var, obj2) : sc.d;
        }
    }

    public final boolean a0(lg0 lg0Var, kh khVar, Object obj) {
        while (fu1.x(khVar.t, false, new kg0(this, lg0Var, khVar, obj)) == ws0.p) {
            khVar = R(khVar);
            if (khVar == null) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.jo
    public final Object fold(Object obj, s80 s80Var) {
        return s80Var.invoke(obj, this);
    }

    @Override // defpackage.dg0, defpackage.mg
    public void g(CancellationException cancellationException) {
        if (cancellationException == null) {
            cancellationException = new eg0(v(), null, this);
        }
        t(cancellationException);
    }

    @Override // defpackage.jo
    public final ho get(io ioVar) {
        return sc.z(this, ioVar);
    }

    @Override // defpackage.ho
    public final io getKey() {
        return wa.v;
    }

    public Object i() {
        return C();
    }

    @Override // defpackage.dg0
    public boolean isActive() {
        Object obj = p.get(this);
        return (obj instanceof td0) && ((td0) obj).isActive();
    }

    @Override // defpackage.dg0
    public final boolean isCancelled() {
        Object obj = p.get(this);
        if (obj instanceof bk) {
            return true;
        }
        return (obj instanceof lg0) && ((lg0) obj).d();
    }

    @Override // defpackage.dg0
    public final gw j(boolean z, boolean z2, gg0 gg0Var) {
        return L(z2, z ? new mf0(gg0Var) : new hw(gg0Var, 1));
    }

    @Override // defpackage.dg0
    public final CancellationException k() {
        CancellationException cancellationException;
        Object obj = p.get(this);
        if (obj instanceof lg0) {
            Throwable c = ((lg0) obj).c();
            if (c == null) {
                te0.j(this, "Job is still new or active: ");
                return null;
            }
            String concat = getClass().getSimpleName().concat(" is cancelling");
            cancellationException = c instanceof CancellationException ? (CancellationException) c : null;
            return cancellationException == null ? new eg0(concat, c, this) : cancellationException;
        }
        if (obj instanceof td0) {
            te0.j(this, "Job is still new or active: ");
            return null;
        }
        if (!(obj instanceof bk)) {
            return new eg0(getClass().getSimpleName().concat(" has completed normally"), null, this);
        }
        Throwable th = ((bk) obj).a;
        cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
        return cancellationException == null ? new eg0(v(), th, this) : cancellationException;
    }

    @Override // defpackage.jo
    public final jo minusKey(io ioVar) {
        return sc.I(this, ioVar);
    }

    public void o(Object obj) {
        n(obj);
    }

    @Override // defpackage.dg0
    public final Object p(sn snVar) {
        Object obj;
        ak1 ak1Var;
        do {
            obj = p.get(this);
            boolean z = obj instanceof td0;
            ak1Var = ak1.a;
            if (!z) {
                fu1.o(snVar.getContext());
                return ak1Var;
            }
        } while (X(obj) < 0);
        tf tfVar = new tf(1, oi1.D(snVar));
        tfVar.r();
        tfVar.u(new lf(fu1.x(this, true, new ih(tfVar, 1)), 2));
        Object q2 = tfVar.q();
        vo voVar = vo.p;
        if (q2 != voVar) {
            q2 = ak1Var;
        }
        return q2 == voVar ? q2 : ak1Var;
    }

    @Override // defpackage.jo
    public final jo plus(jo joVar) {
        return sc.Q(this, joVar);
    }

    @Override // defpackage.dg0
    public final jh q(pg0 pg0Var) {
        kh khVar = new kh(pg0Var);
        khVar.s = this;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = p;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof ty) {
                ty tyVar = (ty) obj;
                if (tyVar.p) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, khVar)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj) {
                            break;
                        }
                    }
                    break loop0;
                }
                V(tyVar);
            } else {
                boolean z = obj instanceof td0;
                ws0 ws0Var = ws0.p;
                if (!z) {
                    Object obj2 = atomicReferenceFieldUpdater.get(this);
                    bk bkVar = obj2 instanceof bk ? (bk) obj2 : null;
                    khVar.k(bkVar != null ? bkVar.a : null);
                    return ws0Var;
                }
                us0 a = ((td0) obj).a();
                if (a == null) {
                    W((ig0) obj);
                } else if (!a.b(khVar, 7)) {
                    boolean b = a.b(khVar, 3);
                    Object obj3 = atomicReferenceFieldUpdater.get(this);
                    if (obj3 instanceof lg0) {
                        r4 = ((lg0) obj3).c();
                    } else {
                        bk bkVar2 = obj3 instanceof bk ? (bk) obj3 : null;
                        if (bkVar2 != null) {
                            r4 = bkVar2.a;
                        }
                    }
                    khVar.k(r4);
                    if (b) {
                        break loop0;
                    }
                    return ws0Var;
                }
            }
        }
        return khVar;
    }

    public final Object r(rn rnVar) {
        Object obj;
        do {
            obj = p.get(this);
            if (!(obj instanceof td0)) {
                if (obj instanceof bk) {
                    throw ((bk) obj).a;
                }
                return sc.Z(obj);
            }
        } while (X(obj) < 0);
        jg0 jg0Var = new jg0(oi1.D(rnVar), this);
        jg0Var.r();
        int i = 2;
        jg0Var.u(new lf(fu1.x(this, true, new hw(jg0Var, i)), i));
        return jg0Var.q();
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003a, code lost:
    
        if (r0 == defpackage.sc.d) goto L72;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean s(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.pg0.s(java.lang.Object):boolean");
    }

    @Override // defpackage.dg0
    public final boolean start() {
        int X;
        do {
            X = X(p.get(this));
            if (X == 0) {
                return false;
            }
        } while (X != 1);
        return true;
    }

    public void t(CancellationException cancellationException) {
        s(cancellationException);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(Q() + '{' + Y(p.get(this)) + '}');
        sb.append('@');
        sb.append(vs.J(this));
        return sb.toString();
    }

    public final boolean u(Throwable th) {
        if (N()) {
            return true;
        }
        boolean z = th instanceof CancellationException;
        jh jhVar = (jh) q.get(this);
        return (jhVar == null || jhVar == ws0.p) ? z : jhVar.d(th) || z;
    }

    public String v() {
        return "Job was cancelled";
    }

    public boolean w(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return s(th) && E();
    }

    public final void x(td0 td0Var, Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = q;
        jh jhVar = (jh) atomicReferenceFieldUpdater.get(this);
        if (jhVar != null) {
            jhVar.e();
            atomicReferenceFieldUpdater.set(this, ws0.p);
        }
        ck ckVar = null;
        bk bkVar = obj instanceof bk ? (bk) obj : null;
        Throwable th = bkVar != null ? bkVar.a : null;
        if (td0Var instanceof ig0) {
            try {
                ((ig0) td0Var).k(th);
                return;
            } catch (Throwable th2) {
                J(new ck("Exception in completion handler " + td0Var + " for " + this, th2));
                return;
            }
        }
        us0 a = td0Var.a();
        if (a != null) {
            a.b(new sk0(1), 1);
            Object obj2 = xl0.p.get(a);
            obj2.getClass();
            for (xl0 xl0Var = (xl0) obj2; !xl0Var.equals(a); xl0Var = xl0Var.g()) {
                if (xl0Var instanceof ig0) {
                    try {
                        ((ig0) xl0Var).k(th);
                    } catch (Throwable th3) {
                        if (ckVar != null) {
                            sc.e(ckVar, th3);
                        } else {
                            ckVar = new ck("Exception in completion handler " + xl0Var + " for " + this, th3);
                        }
                    }
                }
            }
            if (ckVar != null) {
                J(ckVar);
            }
        }
    }

    @Override // defpackage.dg0
    public final gw y(o80 o80Var) {
        return L(true, new hw(o80Var, 1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v10, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r0v6, types: [java.lang.Throwable] */
    public final Throwable z(Object obj) {
        CancellationException cancellationException;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        pg0 pg0Var = (pg0) obj;
        Object obj2 = p.get(pg0Var);
        if (obj2 instanceof lg0) {
            cancellationException = ((lg0) obj2).c();
        } else if (obj2 instanceof bk) {
            cancellationException = ((bk) obj2).a;
        } else {
            if (obj2 instanceof td0) {
                te0.j(obj2, "Cannot be cancelling child in this state: ");
                return null;
            }
            cancellationException = null;
        }
        CancellationException cancellationException2 = cancellationException instanceof CancellationException ? cancellationException : null;
        return cancellationException2 == null ? new eg0("Parent job is ".concat(Y(obj2)), cancellationException, pg0Var) : cancellationException2;
    }

    public void U() {
    }

    public void J(ck ckVar) {
        throw ckVar;
    }

    public void T(Object obj) {
    }

    public void n(Object obj) {
    }
}
