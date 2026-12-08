package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class mb extends jb0 {
    public int s0;
    public boolean t0;
    public int u0;
    public boolean v0;

    @Override // defpackage.vm
    public final boolean A() {
        return this.v0;
    }

    @Override // defpackage.vm
    public final boolean B() {
        return this.v0;
    }

    public final boolean T() {
        int i;
        int i2;
        int i3;
        boolean z = true;
        int i4 = 0;
        while (true) {
            i = this.r0;
            if (i4 >= i) {
                break;
            }
            vm vmVar = this.q0[i4];
            if ((this.t0 || vmVar.c()) && ((((i2 = this.s0) == 0 || i2 == 1) && !vmVar.A()) || (((i3 = this.s0) == 2 || i3 == 3) && !vmVar.B()))) {
                z = false;
            }
            i4++;
        }
        if (!z || i <= 0) {
            return false;
        }
        int i5 = 0;
        boolean z2 = false;
        for (int i6 = 0; i6 < this.r0; i6++) {
            vm vmVar2 = this.q0[i6];
            if (this.t0 || vmVar2.c()) {
                if (!z2) {
                    int i7 = this.s0;
                    if (i7 == 0) {
                        i5 = vmVar2.i(2).d();
                    } else if (i7 == 1) {
                        i5 = vmVar2.i(4).d();
                    } else if (i7 == 2) {
                        i5 = vmVar2.i(3).d();
                    } else if (i7 == 3) {
                        i5 = vmVar2.i(5).d();
                    }
                    z2 = true;
                }
                int i8 = this.s0;
                if (i8 == 0) {
                    i5 = Math.min(i5, vmVar2.i(2).d());
                } else if (i8 == 1) {
                    i5 = Math.max(i5, vmVar2.i(4).d());
                } else if (i8 == 2) {
                    i5 = Math.min(i5, vmVar2.i(3).d());
                } else if (i8 == 3) {
                    i5 = Math.max(i5, vmVar2.i(5).d());
                }
            }
        }
        int i9 = i5 + this.u0;
        int i10 = this.s0;
        if (i10 == 0 || i10 == 1) {
            J(i9, i9);
        } else {
            K(i9, i9);
        }
        this.v0 = true;
        return true;
    }

    public final int U() {
        int i = this.s0;
        if (i == 0 || i == 1) {
            return 0;
        }
        return (i == 2 || i == 3) ? 1 : -1;
    }

    @Override // defpackage.vm
    public final void b(kk0 kk0Var, boolean z) {
        boolean z2;
        int i;
        int i2;
        wl[] wlVarArr = this.Q;
        wl wlVar = this.I;
        wlVarArr[0] = wlVar;
        int i3 = 2;
        wl wlVar2 = this.J;
        wlVarArr[2] = wlVar2;
        wl wlVar3 = this.K;
        wlVarArr[1] = wlVar3;
        wl wlVar4 = this.L;
        wlVarArr[3] = wlVar4;
        for (wl wlVar5 : wlVarArr) {
            wlVar5.i = kk0Var.k(wlVar5);
        }
        int i4 = this.s0;
        if (i4 < 0 || i4 >= 4) {
            return;
        }
        wl wlVar6 = wlVarArr[i4];
        if (!this.v0) {
            T();
        }
        if (this.v0) {
            this.v0 = false;
            int i5 = this.s0;
            if (i5 == 0 || i5 == 1) {
                kk0Var.d(wlVar.i, this.Y);
                kk0Var.d(wlVar3.i, this.Y);
                return;
            } else {
                if (i5 == 2 || i5 == 3) {
                    kk0Var.d(wlVar2.i, this.Z);
                    kk0Var.d(wlVar4.i, this.Z);
                    return;
                }
                return;
            }
        }
        for (int i6 = 0; i6 < this.r0; i6++) {
            vm vmVar = this.q0[i6];
            if ((this.t0 || vmVar.c()) && ((((i2 = this.s0) == 0 || i2 == 1) && vmVar.p0[0] == 3 && vmVar.I.f != null && vmVar.K.f != null) || ((i2 == 2 || i2 == 3) && vmVar.p0[1] == 3 && vmVar.J.f != null && vmVar.L.f != null))) {
                z2 = true;
                break;
            }
        }
        z2 = false;
        boolean z3 = wlVar.g() || wlVar3.g();
        boolean z4 = wlVar2.g() || wlVar4.g();
        int i7 = !(!z2 && (((i = this.s0) == 0 && z3) || ((i == 2 && z4) || ((i == 1 && z3) || (i == 3 && z4))))) ? 4 : 5;
        int i8 = 0;
        while (i8 < this.r0) {
            vm vmVar2 = this.q0[i8];
            if (this.t0 || vmVar2.c()) {
                ba1 k = kk0Var.k(vmVar2.Q[this.s0]);
                wl[] wlVarArr2 = vmVar2.Q;
                int i9 = this.s0;
                wl wlVar7 = wlVarArr2[i9];
                wlVar7.i = k;
                wl wlVar8 = wlVar7.f;
                int i10 = (wlVar8 == null || wlVar8.d != this) ? 0 : wlVar7.g;
                if (i9 == 0 || i9 == i3) {
                    ba1 ba1Var = wlVar6.i;
                    int i11 = this.u0 - i10;
                    la l = kk0Var.l();
                    ba1 m = kk0Var.m();
                    m.s = 0;
                    l.c(ba1Var, k, m, i11);
                    kk0Var.c(l);
                } else {
                    ba1 ba1Var2 = wlVar6.i;
                    int i12 = this.u0 + i10;
                    la l2 = kk0Var.l();
                    ba1 m2 = kk0Var.m();
                    m2.s = 0;
                    l2.b(ba1Var2, k, m2, i12);
                    kk0Var.c(l2);
                }
                kk0Var.e(wlVar6.i, k, this.u0 + i10, i7);
            }
            i8++;
            i3 = 2;
        }
        int i13 = this.s0;
        if (i13 == 0) {
            kk0Var.e(wlVar3.i, wlVar.i, 0, 8);
            kk0Var.e(wlVar.i, this.T.K.i, 0, 4);
            kk0Var.e(wlVar.i, this.T.I.i, 0, 0);
            return;
        }
        if (i13 == 1) {
            kk0Var.e(wlVar.i, wlVar3.i, 0, 8);
            kk0Var.e(wlVar.i, this.T.I.i, 0, 4);
            kk0Var.e(wlVar.i, this.T.K.i, 0, 0);
        } else if (i13 == 2) {
            kk0Var.e(wlVar4.i, wlVar2.i, 0, 8);
            kk0Var.e(wlVar2.i, this.T.L.i, 0, 4);
            kk0Var.e(wlVar2.i, this.T.J.i, 0, 0);
        } else if (i13 == 3) {
            kk0Var.e(wlVar2.i, wlVar4.i, 0, 8);
            kk0Var.e(wlVar2.i, this.T.J.i, 0, 4);
            kk0Var.e(wlVar2.i, this.T.L.i, 0, 0);
        }
    }

    @Override // defpackage.vm
    public final boolean c() {
        return true;
    }

    @Override // defpackage.vm
    public final String toString() {
        String s = fo.s(new StringBuilder("[Barrier] "), this.h0, " {");
        for (int i = 0; i < this.r0; i++) {
            vm vmVar = this.q0[i];
            if (i > 0) {
                s = s.concat(", ");
            }
            StringBuilder u = fo.u(s);
            u.append(vmVar.h0);
            s = u.toString();
        }
        return s.concat("}");
    }
}
