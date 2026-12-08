package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class fg extends bp1 {
    public final ArrayList k;
    public int l;

    public fg(vm vmVar, int i) {
        super(vmVar);
        vm vmVar2;
        ArrayList arrayList = new ArrayList();
        this.k = arrayList;
        this.f = i;
        vm vmVar3 = this.b;
        vm m = vmVar3.m(i);
        while (true) {
            vmVar2 = vmVar3;
            vmVar3 = m;
            if (vmVar3 == null) {
                break;
            } else {
                m = vmVar3.m(this.f);
            }
        }
        this.b = vmVar2;
        int i2 = this.f;
        arrayList.add(i2 == 0 ? vmVar2.d : i2 == 1 ? vmVar2.e : null);
        vm l = vmVar2.l(this.f);
        while (l != null) {
            int i3 = this.f;
            arrayList.add(i3 == 0 ? l.d : i3 == 1 ? l.e : null);
            l = l.l(this.f);
        }
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            bp1 bp1Var = (bp1) obj;
            int i5 = this.f;
            if (i5 == 0) {
                bp1Var.b.b = this;
            } else if (i5 == 1) {
                bp1Var.b.c = this;
            }
        }
        if (this.f == 0 && ((wm) this.b.T).v0 && arrayList.size() > 1) {
            this.b = ((bp1) fo.g(1, arrayList)).b;
        }
        int i6 = this.f;
        vm vmVar4 = this.b;
        this.l = i6 == 0 ? vmVar4.i0 : vmVar4.j0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:288:0x0390, code lost:
    
        r0 = r0 - r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00dd  */
    @Override // defpackage.vu
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(defpackage.vu r28) {
        /*
            Method dump skipped, instructions count: 943
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fg.a(vu):void");
    }

    @Override // defpackage.bp1
    public final void d() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((bp1) obj).d();
        }
        int size2 = arrayList.size();
        if (size2 < 1) {
            return;
        }
        vm vmVar = ((bp1) arrayList.get(0)).b;
        vm vmVar2 = ((bp1) arrayList.get(size2 - 1)).b;
        int i2 = this.f;
        cv cvVar = this.i;
        cv cvVar2 = this.h;
        if (i2 == 0) {
            wl wlVar = vmVar.I;
            wl wlVar2 = vmVar2.K;
            cv i3 = bp1.i(wlVar, 0);
            int e = wlVar.e();
            vm m = m();
            if (m != null) {
                e = m.I.e();
            }
            if (i3 != null) {
                bp1.b(cvVar2, i3, e);
            }
            cv i4 = bp1.i(wlVar2, 0);
            int e2 = wlVar2.e();
            vm n = n();
            if (n != null) {
                e2 = n.K.e();
            }
            if (i4 != null) {
                bp1.b(cvVar, i4, -e2);
            }
        } else {
            wl wlVar3 = vmVar.J;
            wl wlVar4 = vmVar2.L;
            cv i5 = bp1.i(wlVar3, 1);
            int e3 = wlVar3.e();
            vm m2 = m();
            if (m2 != null) {
                e3 = m2.J.e();
            }
            if (i5 != null) {
                bp1.b(cvVar2, i5, e3);
            }
            cv i6 = bp1.i(wlVar4, 1);
            int e4 = wlVar4.e();
            vm n2 = n();
            if (n2 != null) {
                e4 = n2.L.e();
            }
            if (i6 != null) {
                bp1.b(cvVar, i6, -e4);
            }
        }
        cvVar2.a = this;
        cvVar.a = this;
    }

    @Override // defpackage.bp1
    public final void e() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.k;
            if (i >= arrayList.size()) {
                return;
            }
            ((bp1) arrayList.get(i)).e();
            i++;
        }
    }

    @Override // defpackage.bp1
    public final void f() {
        this.c = null;
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((bp1) obj).f();
        }
    }

    @Override // defpackage.bp1
    public final long j() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        long j = 0;
        for (int i = 0; i < size; i++) {
            j = r4.i.f + ((bp1) arrayList.get(i)).j() + j + r4.h.f;
        }
        return j;
    }

    @Override // defpackage.bp1
    public final boolean k() {
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            if (!((bp1) arrayList.get(i)).k()) {
                return false;
            }
        }
        return true;
    }

    public final vm m() {
        int i = 0;
        while (true) {
            ArrayList arrayList = this.k;
            if (i >= arrayList.size()) {
                return null;
            }
            vm vmVar = ((bp1) arrayList.get(i)).b;
            if (vmVar.g0 != 8) {
                return vmVar;
            }
            i++;
        }
    }

    public final vm n() {
        ArrayList arrayList = this.k;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            vm vmVar = ((bp1) arrayList.get(size)).b;
            if (vmVar.g0 != 8) {
                return vmVar;
            }
        }
        return null;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.f == 0 ? "horizontal : " : "vertical : ");
        ArrayList arrayList = this.k;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sb.append("<");
            sb.append((bp1) obj);
            sb.append("> ");
        }
        return sb.toString();
    }
}
