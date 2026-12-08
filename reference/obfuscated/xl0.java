package defpackage;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class xl0 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater p = AtomicReferenceFieldUpdater.newUpdater(xl0.class, Object.class, "_next$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater q = AtomicReferenceFieldUpdater.newUpdater(xl0.class, Object.class, "_prev$volatile");
    public static final /* synthetic */ AtomicReferenceFieldUpdater r = AtomicReferenceFieldUpdater.newUpdater(xl0.class, Object.class, "_removedRef$volatile");
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    public final boolean b(xl0 xl0Var, int i) {
        while (true) {
            xl0 c = c();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = q;
            if (c == null) {
                Object obj = atomicReferenceFieldUpdater.get(this);
                while (true) {
                    c = (xl0) obj;
                    if (!c.h()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(c);
                }
            }
            if (c instanceof sk0) {
                return (((sk0) c).s & i) == 0 && c.b(xl0Var, i);
            }
            atomicReferenceFieldUpdater.set(xl0Var, c);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = p;
            atomicReferenceFieldUpdater2.set(xl0Var, this);
            while (!atomicReferenceFieldUpdater2.compareAndSet(c, this, xl0Var)) {
                if (atomicReferenceFieldUpdater2.get(c) != this) {
                    break;
                }
            }
            xl0Var.f(this);
            return true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0031, code lost:
    
        r6 = ((defpackage.c21) r6).a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0039, code lost:
    
        if (r5.compareAndSet(r4, r3, r6) == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0041, code lost:
    
        if (r5.get(r4) == r3) goto L43;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x001c, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.xl0 c() {
        /*
            r9 = this;
        L0:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = defpackage.xl0.q
            java.lang.Object r1 = r0.get(r9)
            xl0 r1 = (defpackage.xl0) r1
            r2 = 0
            r3 = r1
        La:
            r4 = r2
        Lb:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r5 = defpackage.xl0.p
            java.lang.Object r6 = r5.get(r3)
            if (r6 != r9) goto L24
            if (r1 != r3) goto L16
            goto L1c
        L16:
            boolean r2 = r0.compareAndSet(r9, r1, r3)
            if (r2 == 0) goto L1d
        L1c:
            return r3
        L1d:
            java.lang.Object r2 = r0.get(r9)
            if (r2 == r1) goto L16
            goto L0
        L24:
            boolean r7 = r9.h()
            if (r7 == 0) goto L2b
            return r2
        L2b:
            boolean r7 = r6 instanceof defpackage.c21
            if (r7 == 0) goto L4b
            if (r4 == 0) goto L44
            c21 r6 = (defpackage.c21) r6
            xl0 r6 = r6.a
        L35:
            boolean r7 = r5.compareAndSet(r4, r3, r6)
            if (r7 == 0) goto L3d
            r3 = r4
            goto La
        L3d:
            java.lang.Object r7 = r5.get(r4)
            if (r7 == r3) goto L35
            goto L0
        L44:
            java.lang.Object r3 = r0.get(r3)
            xl0 r3 = (defpackage.xl0) r3
            goto Lb
        L4b:
            r6.getClass()
            r4 = r6
            xl0 r4 = (defpackage.xl0) r4
            r8 = r4
            r4 = r3
            r3 = r8
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.xl0.c():xl0");
    }

    public final void f(xl0 xl0Var) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = q;
            xl0 xl0Var2 = (xl0) atomicReferenceFieldUpdater.get(xl0Var);
            if (p.get(this) != xl0Var) {
                return;
            }
            while (!atomicReferenceFieldUpdater.compareAndSet(xl0Var, xl0Var2, this)) {
                if (atomicReferenceFieldUpdater.get(xl0Var) != xl0Var2) {
                    break;
                }
            }
            if (h()) {
                xl0Var.c();
                return;
            }
            return;
        }
    }

    public final xl0 g() {
        Object obj = p.get(this);
        c21 c21Var = obj instanceof c21 ? (c21) obj : null;
        if (c21Var != null) {
            return c21Var.a;
        }
        obj.getClass();
        return (xl0) obj;
    }

    public boolean h() {
        return p.get(this) instanceof c21;
    }

    public String toString() {
        return new wl0(this, vs.class, "classSimpleName", "getClassSimpleName(Ljava/lang/Object;)Ljava/lang/String;", 1) + '@' + vs.J(this);
    }
}
