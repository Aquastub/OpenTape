package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class bp1 implements vu {
    public int a;
    public vm b;
    public g41 c;
    public int d;
    public final rv e = new rv(this);
    public int f = 0;
    public boolean g = false;
    public final cv h = new cv(this);
    public final cv i = new cv(this);
    public int j = 1;

    public bp1(vm vmVar) {
        this.b = vmVar;
    }

    public static void b(cv cvVar, cv cvVar2, int i) {
        cvVar.l.add(cvVar2);
        cvVar.f = i;
        cvVar2.k.add(cvVar);
    }

    public static cv h(wl wlVar) {
        wl wlVar2 = wlVar.f;
        if (wlVar2 == null) {
            return null;
        }
        vm vmVar = wlVar2.d;
        int A = fo.A(wlVar2.e);
        if (A == 1) {
            return vmVar.d.h;
        }
        if (A == 2) {
            return vmVar.e.h;
        }
        if (A == 3) {
            return vmVar.d.i;
        }
        if (A == 4) {
            return vmVar.e.i;
        }
        if (A != 5) {
            return null;
        }
        return vmVar.e.k;
    }

    public static cv i(wl wlVar, int i) {
        wl wlVar2 = wlVar.f;
        if (wlVar2 == null) {
            return null;
        }
        vm vmVar = wlVar2.d;
        bp1 bp1Var = i == 0 ? vmVar.d : vmVar.e;
        int A = fo.A(wlVar2.e);
        if (A == 1 || A == 2) {
            return bp1Var.h;
        }
        if (A == 3 || A == 4) {
            return bp1Var.i;
        }
        return null;
    }

    public final void c(cv cvVar, cv cvVar2, int i, rv rvVar) {
        cvVar.l.add(cvVar2);
        cvVar.l.add(this.e);
        cvVar.h = i;
        cvVar.i = rvVar;
        cvVar2.k.add(cvVar);
        rvVar.k.add(cvVar);
    }

    public abstract void d();

    public abstract void e();

    public abstract void f();

    public final int g(int i, int i2) {
        vm vmVar = this.b;
        if (i2 == 0) {
            int i3 = vmVar.v;
            int max = Math.max(vmVar.u, i);
            if (i3 > 0) {
                max = Math.min(i3, i);
            }
            if (max != i) {
                return max;
            }
        } else {
            int i4 = vmVar.y;
            int max2 = Math.max(vmVar.x, i);
            if (i4 > 0) {
                max2 = Math.min(i4, i);
            }
            if (max2 != i) {
                return max2;
            }
        }
        return i;
    }

    public long j() {
        if (this.e.j) {
            return r2.g;
        }
        return 0L;
    }

    public abstract boolean k();

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0051, code lost:
    
        if (r9.a == 3) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void l(defpackage.wl r12, defpackage.wl r13, int r14) {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bp1.l(wl, wl, int):void");
    }
}
