package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ib0 extends bp1 {
    @Override // defpackage.vu
    public final void a(vu vuVar) {
        mb mbVar = (mb) this.b;
        int i = mbVar.s0;
        cv cvVar = this.h;
        ArrayList arrayList = cvVar.l;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = -1;
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            int i5 = ((cv) obj).g;
            if (i3 == -1 || i5 < i3) {
                i3 = i5;
            }
            if (i2 < i5) {
                i2 = i5;
            }
        }
        if (i == 0 || i == 2) {
            cvVar.d(i3 + mbVar.u0);
        } else {
            cvVar.d(i2 + mbVar.u0);
        }
    }

    @Override // defpackage.bp1
    public final void d() {
        vm vmVar = this.b;
        if (vmVar instanceof mb) {
            cv cvVar = this.h;
            cvVar.b = true;
            ArrayList arrayList = cvVar.l;
            mb mbVar = (mb) vmVar;
            int i = mbVar.s0;
            boolean z = mbVar.t0;
            int i2 = 0;
            if (i == 0) {
                cvVar.e = 4;
                while (i2 < mbVar.r0) {
                    vm vmVar2 = mbVar.q0[i2];
                    if (z || vmVar2.g0 != 8) {
                        cv cvVar2 = vmVar2.d.h;
                        cvVar2.k.add(cvVar);
                        arrayList.add(cvVar2);
                    }
                    i2++;
                }
                m(this.b.d.h);
                m(this.b.d.i);
                return;
            }
            if (i == 1) {
                cvVar.e = 5;
                while (i2 < mbVar.r0) {
                    vm vmVar3 = mbVar.q0[i2];
                    if (z || vmVar3.g0 != 8) {
                        cv cvVar3 = vmVar3.d.i;
                        cvVar3.k.add(cvVar);
                        arrayList.add(cvVar3);
                    }
                    i2++;
                }
                m(this.b.d.h);
                m(this.b.d.i);
                return;
            }
            if (i == 2) {
                cvVar.e = 6;
                while (i2 < mbVar.r0) {
                    vm vmVar4 = mbVar.q0[i2];
                    if (z || vmVar4.g0 != 8) {
                        cv cvVar4 = vmVar4.e.h;
                        cvVar4.k.add(cvVar);
                        arrayList.add(cvVar4);
                    }
                    i2++;
                }
                m(this.b.e.h);
                m(this.b.e.i);
                return;
            }
            if (i != 3) {
                return;
            }
            cvVar.e = 7;
            while (i2 < mbVar.r0) {
                vm vmVar5 = mbVar.q0[i2];
                if (z || vmVar5.g0 != 8) {
                    cv cvVar5 = vmVar5.e.i;
                    cvVar5.k.add(cvVar);
                    arrayList.add(cvVar5);
                }
                i2++;
            }
            m(this.b.e.h);
            m(this.b.e.i);
        }
    }

    @Override // defpackage.bp1
    public final void e() {
        vm vmVar = this.b;
        if (vmVar instanceof mb) {
            int i = ((mb) vmVar).s0;
            cv cvVar = this.h;
            if (i == 0 || i == 1) {
                vmVar.Y = cvVar.g;
            } else {
                vmVar.Z = cvVar.g;
            }
        }
    }

    @Override // defpackage.bp1
    public final void f() {
        this.c = null;
        this.h.c();
    }

    @Override // defpackage.bp1
    public final boolean k() {
        return false;
    }

    public final void m(cv cvVar) {
        cv cvVar2 = this.h;
        cvVar2.k.add(cvVar);
        cvVar.l.add(cvVar2);
    }
}
