package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ta0 extends vm {
    public float q0 = -1.0f;
    public int r0 = -1;
    public int s0 = -1;
    public wl t0 = this.J;
    public int u0 = 0;
    public boolean v0;

    public ta0() {
        this.R.clear();
        this.R.add(this.t0);
        int length = this.Q.length;
        for (int i = 0; i < length; i++) {
            this.Q[i] = this.t0;
        }
    }

    @Override // defpackage.vm
    public final boolean A() {
        return this.v0;
    }

    @Override // defpackage.vm
    public final boolean B() {
        return this.v0;
    }

    @Override // defpackage.vm
    public final void Q(kk0 kk0Var, boolean z) {
        if (this.T == null) {
            return;
        }
        wl wlVar = this.t0;
        kk0Var.getClass();
        int n = kk0.n(wlVar);
        if (this.u0 == 1) {
            this.Y = n;
            this.Z = 0;
            L(this.T.k());
            O(0);
            return;
        }
        this.Y = 0;
        this.Z = n;
        O(this.T.q());
        L(0);
    }

    public final void R(int i) {
        this.t0.l(i);
        this.v0 = true;
    }

    public final void S(int i) {
        if (this.u0 == i) {
            return;
        }
        this.u0 = i;
        ArrayList arrayList = this.R;
        arrayList.clear();
        if (this.u0 == 1) {
            this.t0 = this.I;
        } else {
            this.t0 = this.J;
        }
        arrayList.add(this.t0);
        wl[] wlVarArr = this.Q;
        int length = wlVarArr.length;
        for (int i2 = 0; i2 < length; i2++) {
            wlVarArr[i2] = this.t0;
        }
    }

    @Override // defpackage.vm
    public final void b(kk0 kk0Var, boolean z) {
        wm wmVar = (wm) this.T;
        if (wmVar == null) {
            return;
        }
        Object i = wmVar.i(2);
        Object i2 = wmVar.i(4);
        vm vmVar = this.T;
        boolean z2 = vmVar != null && vmVar.p0[0] == 2;
        if (this.u0 == 0) {
            i = wmVar.i(3);
            i2 = wmVar.i(5);
            vm vmVar2 = this.T;
            z2 = vmVar2 != null && vmVar2.p0[1] == 2;
        }
        if (this.v0) {
            wl wlVar = this.t0;
            if (wlVar.c) {
                ba1 k = kk0Var.k(wlVar);
                kk0Var.d(k, this.t0.d());
                if (this.r0 != -1) {
                    if (z2) {
                        kk0Var.f(kk0Var.k(i2), k, 0, 5);
                    }
                } else if (this.s0 != -1 && z2) {
                    ba1 k2 = kk0Var.k(i2);
                    kk0Var.f(k, kk0Var.k(i), 0, 5);
                    kk0Var.f(k2, k, 0, 5);
                }
                this.v0 = false;
                return;
            }
        }
        if (this.r0 != -1) {
            ba1 k3 = kk0Var.k(this.t0);
            kk0Var.e(k3, kk0Var.k(i), this.r0, 8);
            if (z2) {
                kk0Var.f(kk0Var.k(i2), k3, 0, 5);
                return;
            }
            return;
        }
        if (this.s0 != -1) {
            ba1 k4 = kk0Var.k(this.t0);
            ba1 k5 = kk0Var.k(i2);
            kk0Var.e(k4, k5, -this.s0, 8);
            if (z2) {
                kk0Var.f(k4, kk0Var.k(i), 0, 5);
                kk0Var.f(k5, k4, 0, 5);
                return;
            }
            return;
        }
        if (this.q0 != -1.0f) {
            ba1 k6 = kk0Var.k(this.t0);
            ba1 k7 = kk0Var.k(i2);
            float f = this.q0;
            la l = kk0Var.l();
            l.d.g(k6, -1.0f);
            l.d.g(k7, f);
            kk0Var.c(l);
        }
    }

    @Override // defpackage.vm
    public final boolean c() {
        return true;
    }

    @Override // defpackage.vm
    public final wl i(int i) {
        int A = fo.A(i);
        if (A != 1) {
            if (A != 2) {
                if (A != 3) {
                    if (A != 4) {
                        return null;
                    }
                }
            }
            if (this.u0 == 0) {
                return this.t0;
            }
            return null;
        }
        if (this.u0 == 1) {
            return this.t0;
        }
        return null;
    }
}
