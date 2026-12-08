package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ob0 extends bp1 {
    public static final int[] k = new int[2];

    public static void m(int[] iArr, int i, int i2, int i3, int i4, float f, int i5) {
        int i6 = i2 - i;
        int i7 = i4 - i3;
        if (i5 != -1) {
            if (i5 == 0) {
                iArr[0] = (int) ((i7 * f) + 0.5f);
                iArr[1] = i7;
                return;
            } else {
                if (i5 != 1) {
                    return;
                }
                iArr[0] = i6;
                iArr[1] = (int) ((i6 * f) + 0.5f);
                return;
            }
        }
        int i8 = (int) ((i7 * f) + 0.5f);
        int i9 = (int) ((i6 / f) + 0.5f);
        if (i8 <= i6) {
            iArr[0] = i8;
            iArr[1] = i7;
        } else if (i9 <= i7) {
            iArr[0] = i6;
            iArr[1] = i9;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:154:0x0243, code lost:
    
        if (r5 != 1) goto L125;
     */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x02aa  */
    @Override // defpackage.vu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(defpackage.vu r24) {
        /*
            Method dump skipped, instructions count: 901
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ob0.a(vu):void");
    }

    @Override // defpackage.bp1
    public final void d() {
        vm vmVar;
        vm vmVar2;
        int i;
        vm vmVar3;
        vm vmVar4;
        int i2;
        vm vmVar5 = this.b;
        boolean z = vmVar5.a;
        rv rvVar = this.e;
        if (z) {
            rvVar.d(vmVar5.q());
        }
        boolean z2 = rvVar.j;
        ArrayList arrayList = rvVar.k;
        ArrayList arrayList2 = rvVar.l;
        cv cvVar = this.i;
        cv cvVar2 = this.h;
        if (!z2) {
            vm vmVar6 = this.b;
            int i3 = vmVar6.p0[0];
            this.d = i3;
            if (i3 != 3) {
                if (i3 == 4 && (vmVar4 = vmVar6.T) != null && ((i2 = vmVar4.p0[0]) == 1 || i2 == 4)) {
                    int q = (vmVar4.q() - this.b.I.e()) - this.b.K.e();
                    bp1.b(cvVar2, vmVar4.d.h, this.b.I.e());
                    bp1.b(cvVar, vmVar4.d.i, -this.b.K.e());
                    rvVar.d(q);
                    return;
                }
                if (i3 == 1) {
                    rvVar.d(vmVar6.q());
                }
            }
        } else if (this.d == 4 && (vmVar2 = (vmVar = this.b).T) != null && ((i = vmVar2.p0[0]) == 1 || i == 4)) {
            bp1.b(cvVar2, vmVar2.d.h, vmVar.I.e());
            bp1.b(cvVar, vmVar2.d.i, -this.b.K.e());
            return;
        }
        if (rvVar.j) {
            vm vmVar7 = this.b;
            if (vmVar7.a) {
                wl[] wlVarArr = vmVar7.Q;
                wl wlVar = wlVarArr[0];
                wl wlVar2 = wlVar.f;
                if (wlVar2 != null && wlVarArr[1].f != null) {
                    boolean x = vmVar7.x();
                    vm vmVar8 = this.b;
                    if (x) {
                        cvVar2.f = vmVar8.Q[0].e();
                        cvVar.f = -this.b.Q[1].e();
                        return;
                    }
                    cv h = bp1.h(vmVar8.Q[0]);
                    if (h != null) {
                        bp1.b(cvVar2, h, this.b.Q[0].e());
                    }
                    cv h2 = bp1.h(this.b.Q[1]);
                    if (h2 != null) {
                        bp1.b(cvVar, h2, -this.b.Q[1].e());
                    }
                    cvVar2.b = true;
                    cvVar.b = true;
                    return;
                }
                if (wlVar2 != null) {
                    cv h3 = bp1.h(wlVar);
                    if (h3 != null) {
                        bp1.b(cvVar2, h3, this.b.Q[0].e());
                        bp1.b(cvVar, cvVar2, rvVar.g);
                        return;
                    }
                    return;
                }
                wl wlVar3 = wlVarArr[1];
                if (wlVar3.f != null) {
                    cv h4 = bp1.h(wlVar3);
                    if (h4 != null) {
                        bp1.b(cvVar, h4, -this.b.Q[1].e());
                        bp1.b(cvVar2, cvVar, -rvVar.g);
                        return;
                    }
                    return;
                }
                if ((vmVar7 instanceof jb0) || vmVar7.T == null || vmVar7.i(7).f != null) {
                    return;
                }
                vm vmVar9 = this.b;
                bp1.b(cvVar2, vmVar9.T.d.h, vmVar9.r());
                bp1.b(cvVar, cvVar2, rvVar.g);
                return;
            }
        }
        if (this.d == 3) {
            vm vmVar10 = this.b;
            int i4 = vmVar10.r;
            if (i4 == 2) {
                vm vmVar11 = vmVar10.T;
                if (vmVar11 != null) {
                    rv rvVar2 = vmVar11.e.e;
                    arrayList2.add(rvVar2);
                    rvVar2.k.add(rvVar);
                    rvVar.b = true;
                    arrayList.add(cvVar2);
                    arrayList.add(cvVar);
                }
            } else if (i4 == 3) {
                if (vmVar10.s == 3) {
                    cvVar2.a = this;
                    cvVar.a = this;
                    xl1 xl1Var = vmVar10.e;
                    xl1Var.h.a = this;
                    xl1Var.i.a = this;
                    rvVar.a = this;
                    if (vmVar10.y()) {
                        arrayList2.add(this.b.e.e);
                        this.b.e.e.k.add(rvVar);
                        xl1 xl1Var2 = this.b.e;
                        xl1Var2.e.a = this;
                        arrayList2.add(xl1Var2.h);
                        arrayList2.add(this.b.e.i);
                        this.b.e.h.k.add(rvVar);
                        this.b.e.i.k.add(rvVar);
                    } else {
                        boolean x2 = this.b.x();
                        vm vmVar12 = this.b;
                        if (x2) {
                            vmVar12.e.e.l.add(rvVar);
                            arrayList.add(this.b.e.e);
                        } else {
                            vmVar12.e.e.l.add(rvVar);
                        }
                    }
                } else {
                    rv rvVar3 = vmVar10.e.e;
                    arrayList2.add(rvVar3);
                    rvVar3.k.add(rvVar);
                    this.b.e.h.k.add(rvVar);
                    this.b.e.i.k.add(rvVar);
                    rvVar.b = true;
                    arrayList.add(cvVar2);
                    arrayList.add(cvVar);
                    cvVar2.l.add(rvVar);
                    cvVar.l.add(rvVar);
                }
            }
        }
        vm vmVar13 = this.b;
        wl[] wlVarArr2 = vmVar13.Q;
        wl wlVar4 = wlVarArr2[0];
        wl wlVar5 = wlVar4.f;
        if (wlVar5 != null && wlVarArr2[1].f != null) {
            boolean x3 = vmVar13.x();
            vm vmVar14 = this.b;
            if (x3) {
                cvVar2.f = vmVar14.Q[0].e();
                cvVar.f = -this.b.Q[1].e();
                return;
            }
            cv h5 = bp1.h(vmVar14.Q[0]);
            cv h6 = bp1.h(this.b.Q[1]);
            if (h5 != null) {
                h5.b(this);
            }
            if (h6 != null) {
                h6.b(this);
            }
            this.j = 4;
            return;
        }
        if (wlVar5 != null) {
            cv h7 = bp1.h(wlVar4);
            if (h7 != null) {
                bp1.b(cvVar2, h7, this.b.Q[0].e());
                c(cvVar, cvVar2, 1, rvVar);
                return;
            }
            return;
        }
        wl wlVar6 = wlVarArr2[1];
        if (wlVar6.f != null) {
            cv h8 = bp1.h(wlVar6);
            if (h8 != null) {
                bp1.b(cvVar, h8, -this.b.Q[1].e());
                c(cvVar2, cvVar, -1, rvVar);
                return;
            }
            return;
        }
        if ((vmVar13 instanceof jb0) || (vmVar3 = vmVar13.T) == null) {
            return;
        }
        bp1.b(cvVar2, vmVar3.d.h, vmVar13.r());
        c(cvVar, cvVar2, 1, rvVar);
    }

    @Override // defpackage.bp1
    public final void e() {
        cv cvVar = this.h;
        if (cvVar.j) {
            this.b.Y = cvVar.g;
        }
    }

    @Override // defpackage.bp1
    public final void f() {
        this.c = null;
        this.h.c();
        this.i.c();
        this.e.c();
        this.g = false;
    }

    @Override // defpackage.bp1
    public final boolean k() {
        return this.d != 3 || this.b.r == 0;
    }

    public final void n() {
        this.g = false;
        cv cvVar = this.h;
        cvVar.c();
        cvVar.j = false;
        cv cvVar2 = this.i;
        cvVar2.c();
        cvVar2.j = false;
        this.e.j = false;
    }

    public final String toString() {
        return "HorizontalRun " + this.b.h0;
    }
}
