package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class ig0 extends xl0 implements gw, td0 {
    public pg0 s;

    @Override // defpackage.td0
    public final us0 a() {
        return null;
    }

    @Override // defpackage.gw
    public final void e() {
        pg0 i = i();
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = pg0.p;
            Object obj = atomicReferenceFieldUpdater.get(i);
            if (obj instanceof ig0) {
                if (obj != this) {
                    return;
                }
                ty tyVar = sc.i;
                while (!atomicReferenceFieldUpdater.compareAndSet(i, obj, tyVar)) {
                    if (atomicReferenceFieldUpdater.get(i) != obj) {
                        break;
                    }
                }
                return;
            }
            if (!(obj instanceof td0) || ((td0) obj).a() == null) {
                return;
            }
            while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = xl0.p;
                Object obj2 = atomicReferenceFieldUpdater2.get(this);
                if (obj2 instanceof c21) {
                    return;
                }
                if (obj2 == this) {
                    return;
                }
                obj2.getClass();
                xl0 xl0Var = (xl0) obj2;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = xl0.r;
                c21 c21Var = (c21) atomicReferenceFieldUpdater3.get(xl0Var);
                if (c21Var == null) {
                    c21Var = new c21(xl0Var);
                    atomicReferenceFieldUpdater3.set(xl0Var, c21Var);
                }
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, obj2, c21Var)) {
                    if (atomicReferenceFieldUpdater2.get(this) != obj2) {
                        break;
                    }
                }
                xl0Var.c();
                return;
            }
        }
    }

    public dg0 getParent() {
        return i();
    }

    public final pg0 i() {
        pg0 pg0Var = this.s;
        if (pg0Var != null) {
            return pg0Var;
        }
        ef0.J0("job");
        throw null;
    }

    @Override // defpackage.td0
    public final boolean isActive() {
        return true;
    }

    public abstract boolean j();

    public abstract void k(Throwable th);

    @Override // defpackage.xl0
    public final String toString() {
        return getClass().getSimpleName() + '@' + vs.J(this) + "[job@" + vs.J(i()) + ']';
    }
}
