package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class u30 extends jb0 {
    public int A0;
    public qb B0;
    public em C0;
    public int D0;
    public int E0;
    public int F0;
    public int G0;
    public int H0;
    public int I0;
    public float J0;
    public float K0;
    public float L0;
    public float M0;
    public float N0;
    public float O0;
    public int P0;
    public int Q0;
    public int R0;
    public int S0;
    public int T0;
    public int U0;
    public int V0;
    public ArrayList W0;
    public vm[] X0;
    public vm[] Y0;
    public int[] Z0;
    public vm[] a1;
    public int b1;
    public int s0;
    public int t0;
    public int u0;
    public int v0;
    public int w0;
    public int x0;
    public boolean y0;
    public int z0;

    @Override // defpackage.jb0
    public final void S() {
        for (int i = 0; i < this.r0; i++) {
            vm vmVar = this.q0[i];
            if (vmVar != null) {
                vmVar.F = true;
            }
        }
    }

    public final int T(vm vmVar, int i) {
        vm vmVar2;
        if (vmVar != null) {
            int[] iArr = vmVar.p0;
            if (iArr[1] == 3) {
                int i2 = vmVar.s;
                if (i2 != 0) {
                    if (i2 == 2) {
                        int i3 = (int) (vmVar.z * i);
                        if (i3 != vmVar.k()) {
                            vmVar.g = true;
                            V(iArr[0], vmVar.q(), 1, i3, vmVar);
                        }
                        return i3;
                    }
                    vmVar2 = vmVar;
                    if (i2 == 1) {
                        return vmVar2.k();
                    }
                    if (i2 == 3) {
                        return (int) ((vmVar2.q() * vmVar2.W) + 0.5f);
                    }
                }
            } else {
                vmVar2 = vmVar;
            }
            return vmVar2.k();
        }
        return 0;
    }

    public final int U(vm vmVar, int i) {
        vm vmVar2;
        if (vmVar != null) {
            int[] iArr = vmVar.p0;
            if (iArr[0] == 3) {
                int i2 = vmVar.r;
                if (i2 != 0) {
                    if (i2 == 2) {
                        int i3 = (int) (vmVar.w * i);
                        if (i3 != vmVar.q()) {
                            vmVar.g = true;
                            V(1, i3, iArr[1], vmVar.k(), vmVar);
                        }
                        return i3;
                    }
                    vmVar2 = vmVar;
                    if (i2 == 1) {
                        return vmVar2.q();
                    }
                    if (i2 == 3) {
                        return (int) ((vmVar2.k() * vmVar2.W) + 0.5f);
                    }
                }
            } else {
                vmVar2 = vmVar;
            }
            return vmVar2.q();
        }
        return 0;
    }

    public final void V(int i, int i2, int i3, int i4, vm vmVar) {
        em emVar;
        vm vmVar2;
        qb qbVar = this.B0;
        while (true) {
            emVar = this.C0;
            if (emVar != null || (vmVar2 = this.T) == null) {
                break;
            } else {
                this.C0 = ((wm) vmVar2).u0;
            }
        }
        qbVar.a = i;
        qbVar.b = i3;
        qbVar.c = i2;
        qbVar.d = i4;
        emVar.b(vmVar, qbVar);
        vmVar.O(qbVar.e);
        vmVar.L(qbVar.f);
        vmVar.E = qbVar.h;
        vmVar.I(qbVar.g);
    }

    @Override // defpackage.vm
    public final void b(kk0 kk0Var, boolean z) {
        vm vmVar;
        float f;
        int i;
        ArrayList arrayList = this.W0;
        super.b(kk0Var, z);
        vm vmVar2 = this.T;
        boolean z2 = vmVar2 != null && ((wm) vmVar2).v0;
        int i2 = this.T0;
        if (i2 != 0) {
            if (i2 == 1) {
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    ((s30) arrayList.get(i3)).b(i3, z2, i3 == size + (-1));
                    i3++;
                }
            } else if (i2 != 2) {
                if (i2 == 3) {
                    int size2 = arrayList.size();
                    int i4 = 0;
                    while (i4 < size2) {
                        ((s30) arrayList.get(i4)).b(i4, z2, i4 == size2 + (-1));
                        i4++;
                    }
                }
            } else if (this.Z0 != null && this.Y0 != null && this.X0 != null) {
                for (int i5 = 0; i5 < this.b1; i5++) {
                    this.a1[i5].D();
                }
                int[] iArr = this.Z0;
                int i6 = iArr[0];
                int i7 = iArr[1];
                float f2 = this.J0;
                vm vmVar3 = null;
                int i8 = 0;
                while (i8 < i6) {
                    if (z2) {
                        i = (i6 - i8) - 1;
                        f = 1.0f - this.J0;
                    } else {
                        f = f2;
                        i = i8;
                    }
                    vm vmVar4 = this.Y0[i];
                    if (vmVar4 != null) {
                        wl wlVar = vmVar4.I;
                        if (vmVar4.g0 != 8) {
                            if (i8 == 0) {
                                vmVar4.f(wlVar, this.I, this.w0);
                                vmVar4.i0 = this.D0;
                                vmVar4.d0 = f;
                            }
                            if (i8 == i6 - 1) {
                                vmVar4.f(vmVar4.K, this.K, this.x0);
                            }
                            if (i8 > 0 && vmVar3 != null) {
                                wl wlVar2 = vmVar3.K;
                                vmVar4.f(wlVar, wlVar2, this.P0);
                                vmVar3.f(wlVar2, wlVar, 0);
                            }
                            vmVar3 = vmVar4;
                        }
                    }
                    i8++;
                    f2 = f;
                }
                for (int i9 = 0; i9 < i7; i9++) {
                    vm vmVar5 = this.X0[i9];
                    if (vmVar5 != null) {
                        wl wlVar3 = vmVar5.J;
                        if (vmVar5.g0 != 8) {
                            if (i9 == 0) {
                                vmVar5.f(wlVar3, this.J, this.s0);
                                vmVar5.j0 = this.E0;
                                vmVar5.e0 = this.K0;
                            }
                            if (i9 == i7 - 1) {
                                vmVar5.f(vmVar5.L, this.L, this.t0);
                            }
                            if (i9 > 0 && vmVar3 != null) {
                                wl wlVar4 = vmVar3.L;
                                vmVar5.f(wlVar3, wlVar4, this.Q0);
                                vmVar3.f(wlVar4, wlVar3, 0);
                            }
                            vmVar3 = vmVar5;
                        }
                    }
                }
                for (int i10 = 0; i10 < i6; i10++) {
                    for (int i11 = 0; i11 < i7; i11++) {
                        int i12 = (i11 * i6) + i10;
                        if (this.V0 == 1) {
                            i12 = (i10 * i7) + i11;
                        }
                        vm[] vmVarArr = this.a1;
                        if (i12 < vmVarArr.length && (vmVar = vmVarArr[i12]) != null && vmVar.g0 != 8) {
                            vm vmVar6 = this.Y0[i10];
                            vm vmVar7 = this.X0[i11];
                            if (vmVar != vmVar6) {
                                vmVar.f(vmVar.I, vmVar6.I, 0);
                                vmVar.f(vmVar.K, vmVar6.K, 0);
                            }
                            if (vmVar != vmVar7) {
                                vmVar.f(vmVar.J, vmVar7.J, 0);
                                vmVar.f(vmVar.L, vmVar7.L, 0);
                            }
                        }
                    }
                }
            }
        } else if (arrayList.size() > 0) {
            ((s30) arrayList.get(0)).b(0, z2, true);
        }
        this.y0 = false;
    }
}
