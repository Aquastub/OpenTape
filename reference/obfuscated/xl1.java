package defpackage;

import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class xl1 extends bp1 {
    public cv k;
    public ob l;

    @Override // defpackage.vu
    public final void a(vu vuVar) {
        float f;
        float f2;
        float f3;
        int i;
        if (fo.A(this.j) == 3) {
            vm vmVar = this.b;
            l(vmVar.J, vmVar.L, 1);
            return;
        }
        rv rvVar = this.e;
        if (rvVar.c && !rvVar.j && this.d == 3) {
            vm vmVar2 = this.b;
            int i2 = vmVar2.s;
            if (i2 == 2) {
                vm vmVar3 = vmVar2.T;
                if (vmVar3 != null) {
                    if (vmVar3.e.e.j) {
                        rvVar.d((int) ((r5.g * vmVar2.z) + 0.5f));
                    }
                }
            } else if (i2 == 3) {
                rv rvVar2 = vmVar2.d.e;
                if (rvVar2.j) {
                    int i3 = vmVar2.X;
                    if (i3 == -1) {
                        f = rvVar2.g;
                        f2 = vmVar2.W;
                    } else if (i3 == 0) {
                        f3 = rvVar2.g * vmVar2.W;
                        i = (int) (f3 + 0.5f);
                        rvVar.d(i);
                    } else if (i3 != 1) {
                        i = 0;
                        rvVar.d(i);
                    } else {
                        f = rvVar2.g;
                        f2 = vmVar2.W;
                    }
                    f3 = f / f2;
                    i = (int) (f3 + 0.5f);
                    rvVar.d(i);
                }
            }
        }
        cv cvVar = this.h;
        boolean z = cvVar.c;
        ArrayList arrayList = cvVar.l;
        if (z) {
            cv cvVar2 = this.i;
            boolean z2 = cvVar2.c;
            ArrayList arrayList2 = cvVar2.l;
            if (z2) {
                if (cvVar.j && cvVar2.j && rvVar.j) {
                    return;
                }
                if (!rvVar.j && this.d == 3) {
                    vm vmVar4 = this.b;
                    if (vmVar4.r == 0 && !vmVar4.y()) {
                        cv cvVar3 = (cv) arrayList.get(0);
                        cv cvVar4 = (cv) arrayList2.get(0);
                        int i4 = cvVar3.g + cvVar.f;
                        int i5 = cvVar4.g + cvVar2.f;
                        cvVar.d(i4);
                        cvVar2.d(i5);
                        rvVar.d(i5 - i4);
                        return;
                    }
                }
                if (!rvVar.j && this.d == 3 && this.a == 1 && arrayList.size() > 0 && arrayList2.size() > 0) {
                    cv cvVar5 = (cv) arrayList.get(0);
                    int i6 = (((cv) arrayList2.get(0)).g + cvVar2.f) - (cvVar5.g + cvVar.f);
                    int i7 = rvVar.m;
                    if (i6 < i7) {
                        rvVar.d(i6);
                    } else {
                        rvVar.d(i7);
                    }
                }
                if (rvVar.j && arrayList.size() > 0 && arrayList2.size() > 0) {
                    cv cvVar6 = (cv) arrayList.get(0);
                    cv cvVar7 = (cv) arrayList2.get(0);
                    int i8 = cvVar6.g;
                    int i9 = cvVar.f + i8;
                    int i10 = cvVar7.g;
                    int i11 = cvVar2.f + i10;
                    float f4 = this.b.e0;
                    if (cvVar6 == cvVar7) {
                        f4 = 0.5f;
                    } else {
                        i8 = i9;
                        i10 = i11;
                    }
                    cvVar.d((int) ((((i10 - i8) - rvVar.g) * f4) + i8 + 0.5f));
                    cvVar2.d(cvVar.g + rvVar.g);
                }
            }
        }
    }

    @Override // defpackage.bp1
    public final void d() {
        vm vmVar;
        vm vmVar2;
        vm vmVar3;
        vm vmVar4;
        cv cvVar = this.k;
        vm vmVar5 = this.b;
        boolean z = vmVar5.a;
        rv rvVar = this.e;
        if (z) {
            rvVar.d(vmVar5.k());
        }
        boolean z2 = rvVar.j;
        ArrayList arrayList = rvVar.k;
        ArrayList arrayList2 = rvVar.l;
        cv cvVar2 = this.i;
        cv cvVar3 = this.h;
        if (!z2) {
            vm vmVar6 = this.b;
            this.d = vmVar6.p0[1];
            if (vmVar6.E) {
                this.l = new ob(this);
            }
            int i = this.d;
            if (i != 3) {
                if (i == 4 && (vmVar4 = this.b.T) != null && vmVar4.p0[1] == 1) {
                    int k = (vmVar4.k() - this.b.J.e()) - this.b.L.e();
                    bp1.b(cvVar3, vmVar4.e.h, this.b.J.e());
                    bp1.b(cvVar2, vmVar4.e.i, -this.b.L.e());
                    rvVar.d(k);
                    return;
                }
                if (i == 1) {
                    rvVar.d(this.b.k());
                }
            }
        } else if (this.d == 4 && (vmVar2 = (vmVar = this.b).T) != null && vmVar2.p0[1] == 1) {
            bp1.b(cvVar3, vmVar2.e.h, vmVar.J.e());
            bp1.b(cvVar2, vmVar2.e.i, -this.b.L.e());
            return;
        }
        boolean z3 = rvVar.j;
        if (z3) {
            vm vmVar7 = this.b;
            if (vmVar7.a) {
                wl[] wlVarArr = vmVar7.Q;
                wl wlVar = wlVarArr[2];
                wl wlVar2 = wlVar.f;
                if (wlVar2 != null && wlVarArr[3].f != null) {
                    boolean y = vmVar7.y();
                    vm vmVar8 = this.b;
                    if (y) {
                        cvVar3.f = vmVar8.Q[2].e();
                        cvVar2.f = -this.b.Q[3].e();
                    } else {
                        cv h = bp1.h(vmVar8.Q[2]);
                        if (h != null) {
                            bp1.b(cvVar3, h, this.b.Q[2].e());
                        }
                        cv h2 = bp1.h(this.b.Q[3]);
                        if (h2 != null) {
                            bp1.b(cvVar2, h2, -this.b.Q[3].e());
                        }
                        cvVar3.b = true;
                        cvVar2.b = true;
                    }
                    vm vmVar9 = this.b;
                    if (vmVar9.E) {
                        bp1.b(cvVar, cvVar3, vmVar9.a0);
                        return;
                    }
                    return;
                }
                if (wlVar2 != null) {
                    cv h3 = bp1.h(wlVar);
                    if (h3 != null) {
                        bp1.b(cvVar3, h3, this.b.Q[2].e());
                        bp1.b(cvVar2, cvVar3, rvVar.g);
                        vm vmVar10 = this.b;
                        if (vmVar10.E) {
                            bp1.b(cvVar, cvVar3, vmVar10.a0);
                            return;
                        }
                        return;
                    }
                    return;
                }
                wl wlVar3 = wlVarArr[3];
                if (wlVar3.f != null) {
                    cv h4 = bp1.h(wlVar3);
                    if (h4 != null) {
                        bp1.b(cvVar2, h4, -this.b.Q[3].e());
                        bp1.b(cvVar3, cvVar2, -rvVar.g);
                    }
                    vm vmVar11 = this.b;
                    if (vmVar11.E) {
                        bp1.b(cvVar, cvVar3, vmVar11.a0);
                        return;
                    }
                    return;
                }
                wl wlVar4 = wlVarArr[4];
                if (wlVar4.f != null) {
                    cv h5 = bp1.h(wlVar4);
                    if (h5 != null) {
                        bp1.b(cvVar, h5, 0);
                        bp1.b(cvVar3, cvVar, -this.b.a0);
                        bp1.b(cvVar2, cvVar3, rvVar.g);
                        return;
                    }
                    return;
                }
                if ((vmVar7 instanceof jb0) || vmVar7.T == null || vmVar7.i(7).f != null) {
                    return;
                }
                vm vmVar12 = this.b;
                bp1.b(cvVar3, vmVar12.T.e.h, vmVar12.s());
                bp1.b(cvVar2, cvVar3, rvVar.g);
                vm vmVar13 = this.b;
                if (vmVar13.E) {
                    bp1.b(cvVar, cvVar3, vmVar13.a0);
                    return;
                }
                return;
            }
        }
        if (z3 || this.d != 3) {
            rvVar.b(this);
        } else {
            vm vmVar14 = this.b;
            int i2 = vmVar14.s;
            if (i2 == 2) {
                vm vmVar15 = vmVar14.T;
                if (vmVar15 != null) {
                    rv rvVar2 = vmVar15.e.e;
                    arrayList2.add(rvVar2);
                    rvVar2.k.add(rvVar);
                    rvVar.b = true;
                    arrayList.add(cvVar3);
                    arrayList.add(cvVar2);
                }
            } else if (i2 == 3 && !vmVar14.y()) {
                vm vmVar16 = this.b;
                if (vmVar16.r != 3) {
                    rv rvVar3 = vmVar16.d.e;
                    arrayList2.add(rvVar3);
                    rvVar3.k.add(rvVar);
                    rvVar.b = true;
                    arrayList.add(cvVar3);
                    arrayList.add(cvVar2);
                }
            }
        }
        vm vmVar17 = this.b;
        wl[] wlVarArr2 = vmVar17.Q;
        wl wlVar5 = wlVarArr2[2];
        wl wlVar6 = wlVar5.f;
        if (wlVar6 != null && wlVarArr2[3].f != null) {
            boolean y2 = vmVar17.y();
            vm vmVar18 = this.b;
            if (y2) {
                cvVar3.f = vmVar18.Q[2].e();
                cvVar2.f = -this.b.Q[3].e();
            } else {
                cv h6 = bp1.h(vmVar18.Q[2]);
                cv h7 = bp1.h(this.b.Q[3]);
                if (h6 != null) {
                    h6.b(this);
                }
                if (h7 != null) {
                    h7.b(this);
                }
                this.j = 4;
            }
            if (this.b.E) {
                c(cvVar, cvVar3, 1, this.l);
            }
        } else if (wlVar6 != null) {
            cv h8 = bp1.h(wlVar5);
            if (h8 != null) {
                bp1.b(cvVar3, h8, this.b.Q[2].e());
                c(cvVar2, cvVar3, 1, rvVar);
                if (this.b.E) {
                    c(cvVar, cvVar3, 1, this.l);
                }
                if (this.d == 3) {
                    vm vmVar19 = this.b;
                    if (vmVar19.W > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        ob0 ob0Var = vmVar19.d;
                        if (ob0Var.d == 3) {
                            ob0Var.e.k.add(rvVar);
                            arrayList2.add(this.b.d.e);
                            rvVar.a = this;
                        }
                    }
                }
            }
        } else {
            wl wlVar7 = wlVarArr2[3];
            if (wlVar7.f != null) {
                cv h9 = bp1.h(wlVar7);
                if (h9 != null) {
                    bp1.b(cvVar2, h9, -this.b.Q[3].e());
                    c(cvVar3, cvVar2, -1, rvVar);
                    if (this.b.E) {
                        c(cvVar, cvVar3, 1, this.l);
                    }
                }
            } else {
                wl wlVar8 = wlVarArr2[4];
                if (wlVar8.f != null) {
                    cv h10 = bp1.h(wlVar8);
                    if (h10 != null) {
                        bp1.b(cvVar, h10, 0);
                        c(cvVar3, cvVar, -1, this.l);
                        c(cvVar2, cvVar3, 1, rvVar);
                    }
                } else if (!(vmVar17 instanceof jb0) && (vmVar3 = vmVar17.T) != null) {
                    bp1.b(cvVar3, vmVar3.e.h, vmVar17.s());
                    c(cvVar2, cvVar3, 1, rvVar);
                    if (this.b.E) {
                        c(cvVar, cvVar3, 1, this.l);
                    }
                    if (this.d == 3) {
                        vm vmVar20 = this.b;
                        if (vmVar20.W > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                            ob0 ob0Var2 = vmVar20.d;
                            if (ob0Var2.d == 3) {
                                ob0Var2.e.k.add(rvVar);
                                arrayList2.add(this.b.d.e);
                                rvVar.a = this;
                            }
                        }
                    }
                }
            }
        }
        if (arrayList2.size() == 0) {
            rvVar.c = true;
        }
    }

    @Override // defpackage.bp1
    public final void e() {
        cv cvVar = this.h;
        if (cvVar.j) {
            this.b.Z = cvVar.g;
        }
    }

    @Override // defpackage.bp1
    public final void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.k.c();
        this.e.c();
        this.g = false;
    }

    @Override // defpackage.bp1
    public final boolean k() {
        return this.d != 3 || this.b.s == 0;
    }

    public final void m() {
        this.g = false;
        cv cvVar = this.h;
        cvVar.c();
        cvVar.j = false;
        cv cvVar2 = this.i;
        cvVar2.c();
        cvVar2.j = false;
        cv cvVar3 = this.k;
        cvVar3.c();
        cvVar3.j = false;
        this.e.j = false;
    }

    public final String toString() {
        return "VerticalRun " + this.b.h0;
    }
}
