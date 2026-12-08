package defpackage;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class l61 implements mf, do1 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater u = AtomicReferenceFieldUpdater.newUpdater(l61.class, Object.class, "state$volatile");
    public final jo p;
    public Object r;
    private volatile /* synthetic */ Object state$volatile = zu0.i;
    public ArrayList q = new ArrayList(2);
    public int s = -1;
    public Object t = zu0.l;

    public l61(jo joVar) {
        this.p = joVar;
    }

    @Override // defpackage.mf
    public final void a(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = u;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == zu0.j) {
                return;
            }
            my myVar = zu0.k;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, myVar)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    break;
                }
            }
            ArrayList arrayList = this.q;
            if (arrayList == null) {
                return;
            }
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                ((j61) obj2).a();
            }
            this.t = zu0.l;
            this.q = null;
            return;
        }
    }

    @Override // defpackage.do1
    public final void b(g61 g61Var, int i) {
        this.r = g61Var;
        this.s = i;
    }

    public final Object c(sn snVar) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = u;
        Object obj = atomicReferenceFieldUpdater.get(this);
        obj.getClass();
        j61 j61Var = (j61) obj;
        Object obj2 = j61Var.d;
        Object obj3 = this.t;
        ArrayList arrayList = this.q;
        if (arrayList != null) {
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj4 = arrayList.get(i);
                i++;
                j61 j61Var2 = (j61) obj4;
                if (j61Var2 != j61Var) {
                    j61Var2.a();
                }
            }
            atomicReferenceFieldUpdater.set(this, zu0.j);
            this.t = zu0.l;
            this.q = null;
        }
        Object invoke = j61Var.c.invoke(j61Var.a, obj2, obj3);
        wo woVar = j61Var.e;
        return obj2 == zu0.m ? ((o80) woVar).invoke(snVar) : ((s80) woVar).invoke(invoke, snVar);
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00b9, code lost:
    
        if (r8 == r2) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00c6 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x00c7 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object d(defpackage.sn r11) {
        /*
            r10 = this;
            boolean r0 = r11 instanceof defpackage.k61
            if (r0 == 0) goto L13
            r0 = r11
            k61 r0 = (defpackage.k61) r0
            int r1 = r0.s
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.s = r1
            goto L18
        L13:
            k61 r0 = new k61
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.q
            int r1 = r0.s
            vo r2 = defpackage.vo.p
            r3 = 0
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L38
            if (r1 == r5) goto L31
            if (r1 != r4) goto L2b
            defpackage.kr1.K(r11)
            return r11
        L2b:
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.t0.o(r10)
            return r3
        L31:
            l61 r10 = r0.p
            defpackage.kr1.K(r11)
            goto Lbc
        L38:
            defpackage.kr1.K(r11)
            r0.p = r10
            r0.s = r5
            tf r11 = new tf
            rn r1 = defpackage.oi1.D(r0)
            r11.<init>(r5, r1)
            r11.r()
        L4b:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = defpackage.l61.u
            java.lang.Object r6 = r1.get(r10)
            my r7 = defpackage.zu0.i
            ak1 r8 = defpackage.ak1.a
            if (r6 != r7) goto L68
        L57:
            boolean r7 = r1.compareAndSet(r10, r6, r11)
            if (r7 == 0) goto L61
            r11.u(r10)
            goto Lb2
        L61:
            java.lang.Object r7 = r1.get(r10)
            if (r7 == r6) goto L57
            goto L4b
        L68:
            boolean r9 = r6 instanceof java.util.List
            if (r9 == 0) goto L99
        L6c:
            boolean r8 = r1.compareAndSet(r10, r6, r7)
            if (r8 == 0) goto L92
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r1 = r6.iterator()
        L78:
            boolean r6 = r1.hasNext()
            if (r6 == 0) goto L4b
            java.lang.Object r6 = r1.next()
            j61 r6 = r10.e(r6)
            r6.getClass()
            r6.g = r3
            r7 = -1
            r6.h = r7
            r10.g(r6, r5)
            goto L78
        L92:
            java.lang.Object r8 = r1.get(r10)
            if (r8 == r6) goto L6c
            goto L4b
        L99:
            boolean r1 = r6 instanceof defpackage.j61
            if (r1 == 0) goto Lc8
            j61 r6 = (defpackage.j61) r6
            java.lang.Object r1 = r10.t
            t80 r5 = r6.f
            if (r5 == 0) goto Lae
            java.lang.Object r6 = r6.d
            java.lang.Object r1 = r5.invoke(r10, r6, r1)
            t80 r1 = (defpackage.t80) r1
            goto Laf
        Lae:
            r1 = r3
        Laf:
            r11.z(r8, r1)
        Lb2:
            java.lang.Object r11 = r11.q()
            if (r11 != r2) goto Lb9
            r8 = r11
        Lb9:
            if (r8 != r2) goto Lbc
            goto Lc6
        Lbc:
            r0.p = r3
            r0.s = r4
            java.lang.Object r10 = r10.c(r0)
            if (r10 != r2) goto Lc7
        Lc6:
            return r2
        Lc7:
            return r10
        Lc8:
            java.lang.String r10 = "unexpected state: "
            defpackage.te0.j(r6, r10)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.l61.d(sn):java.lang.Object");
    }

    public final j61 e(Object obj) {
        ArrayList arrayList = this.q;
        Object obj2 = null;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            Object obj3 = arrayList.get(i);
            i++;
            if (((j61) obj3).a == obj) {
                obj2 = obj3;
                break;
            }
        }
        j61 j61Var = (j61) obj2;
        if (j61Var != null) {
            return j61Var;
        }
        throw new IllegalStateException(("Clause with object " + obj + " is not found").toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void f(y4 y4Var, s80 s80Var) {
        g(new j61(this, y4Var.p, (t80) y4Var.q, (t80) y4Var.r, null, (hd1) s80Var, (t80) y4Var.s), false);
    }

    public final void g(j61 j61Var, boolean z) {
        Object obj = j61Var.a;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = u;
        if (atomicReferenceFieldUpdater.get(this) instanceof j61) {
            return;
        }
        if (!z) {
            ArrayList arrayList = this.q;
            arrayList.getClass();
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj2 = arrayList.get(i);
                    i++;
                    if (((j61) obj2).a == obj) {
                        te0.A(obj, "Cannot use select clauses on the same object: ");
                        return;
                    }
                }
            }
        }
        j61Var.b.invoke(obj, this, j61Var.d);
        if (this.t != zu0.l) {
            atomicReferenceFieldUpdater.set(this, j61Var);
            return;
        }
        if (!z) {
            ArrayList arrayList2 = this.q;
            arrayList2.getClass();
            arrayList2.add(j61Var);
        }
        j61Var.g = this.r;
        j61Var.h = this.s;
        this.r = null;
        this.s = -1;
    }

    public final int h(Object obj, Object obj2) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = u;
            Object obj3 = atomicReferenceFieldUpdater.get(this);
            if (!(obj3 instanceof rf)) {
                if (ef0.J(obj3, zu0.j) || (obj3 instanceof j61)) {
                    return 3;
                }
                if (ef0.J(obj3, zu0.k)) {
                    return 2;
                }
                if (ef0.J(obj3, zu0.i)) {
                    List I = xc.I(obj);
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, I)) {
                        if (atomicReferenceFieldUpdater.get(this) != obj3) {
                            break;
                        }
                    }
                    return 1;
                }
                if (!(obj3 instanceof List)) {
                    te0.j(obj3, "Unexpected state: ");
                    return 0;
                }
                ArrayList S0 = fj.S0(obj, (Collection) obj3);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, S0)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj3) {
                        break;
                    }
                }
                return 1;
            }
            j61 e = e(obj);
            if (e != null) {
                t80 t80Var = e.f;
                t80 t80Var2 = t80Var != null ? (t80) t80Var.invoke(this, e.d, obj2) : null;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj3, e)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj3) {
                        break;
                    }
                }
                rf rfVar = (rf) obj3;
                this.t = obj2;
                my a = rfVar.a(ak1.a, t80Var2);
                if (a == null) {
                    this.t = zu0.l;
                    return 2;
                }
                rfVar.f(a);
                return 0;
            }
            continue;
        }
    }
}
