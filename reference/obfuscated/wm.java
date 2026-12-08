package defpackage;

import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Iterator;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class wm extends vm {
    public int A0;
    public eg[] B0;
    public eg[] C0;
    public int D0;
    public boolean E0;
    public boolean F0;
    public WeakReference G0;
    public WeakReference H0;
    public WeakReference I0;
    public WeakReference J0;
    public final HashSet K0;
    public final qb L0;
    public ArrayList q0 = new ArrayList();
    public final t9 r0;
    public final bv s0;
    public int t0;
    public em u0;
    public boolean v0;
    public final kk0 w0;
    public int x0;
    public int y0;
    public int z0;

    public wm() {
        t9 t9Var = new t9();
        t9Var.a = new ArrayList();
        t9Var.b = new qb();
        t9Var.c = this;
        this.r0 = t9Var;
        bv bvVar = new bv();
        bvVar.b = true;
        bvVar.c = true;
        bvVar.e = new ArrayList();
        new ArrayList();
        bvVar.f = null;
        bvVar.g = new qb();
        bvVar.h = new ArrayList();
        bvVar.a = this;
        bvVar.d = this;
        this.s0 = bvVar;
        this.u0 = null;
        this.v0 = false;
        this.w0 = new kk0();
        this.z0 = 0;
        this.A0 = 0;
        this.B0 = new eg[4];
        this.C0 = new eg[4];
        this.D0 = 257;
        this.E0 = false;
        this.F0 = false;
        this.G0 = null;
        this.H0 = null;
        this.I0 = null;
        this.J0 = null;
        this.K0 = new HashSet();
        this.L0 = new qb();
    }

    public static void V(vm vmVar, em emVar, qb qbVar) {
        int i;
        int i2;
        if (emVar == null) {
            return;
        }
        int i3 = vmVar.g0;
        int[] iArr = vmVar.t;
        if (i3 == 8 || (vmVar instanceof ta0) || (vmVar instanceof mb)) {
            qbVar.e = 0;
            qbVar.f = 0;
            return;
        }
        int[] iArr2 = vmVar.p0;
        qbVar.a = iArr2[0];
        qbVar.b = iArr2[1];
        qbVar.c = vmVar.q();
        qbVar.d = vmVar.k();
        qbVar.i = false;
        qbVar.j = 0;
        boolean z = qbVar.a == 3;
        boolean z2 = qbVar.b == 3;
        boolean z3 = z && vmVar.W > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        boolean z4 = z2 && vmVar.W > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (z && vmVar.t(0) && vmVar.r == 0 && !z3) {
            qbVar.a = 2;
            if (z2 && vmVar.s == 0) {
                qbVar.a = 1;
            }
            z = false;
        }
        if (z2 && vmVar.t(1) && vmVar.s == 0 && !z4) {
            qbVar.b = 2;
            if (z && vmVar.r == 0) {
                qbVar.b = 1;
            }
            z2 = false;
        }
        if (vmVar.A()) {
            qbVar.a = 1;
            z = false;
        }
        if (vmVar.B()) {
            qbVar.b = 1;
            z2 = false;
        }
        if (z3) {
            if (iArr[0] == 4) {
                qbVar.a = 1;
            } else if (!z2) {
                if (qbVar.b == 1) {
                    i2 = qbVar.d;
                } else {
                    qbVar.a = 2;
                    emVar.b(vmVar, qbVar);
                    i2 = qbVar.f;
                }
                qbVar.a = 1;
                qbVar.c = (int) (vmVar.W * i2);
            }
        }
        if (z4) {
            if (iArr[1] == 4) {
                qbVar.b = 1;
            } else if (!z) {
                if (qbVar.a == 1) {
                    i = qbVar.c;
                } else {
                    qbVar.b = 2;
                    emVar.b(vmVar, qbVar);
                    i = qbVar.e;
                }
                qbVar.b = 1;
                int i4 = vmVar.X;
                float f = vmVar.W;
                if (i4 == -1) {
                    qbVar.d = (int) (i / f);
                } else {
                    qbVar.d = (int) (f * i);
                }
            }
        }
        emVar.b(vmVar, qbVar);
        vmVar.O(qbVar.e);
        vmVar.L(qbVar.f);
        vmVar.E = qbVar.h;
        vmVar.I(qbVar.g);
        qbVar.j = 0;
    }

    @Override // defpackage.vm
    public final void C() {
        this.w0.t();
        this.x0 = 0;
        this.y0 = 0;
        this.q0.clear();
        super.C();
    }

    @Override // defpackage.vm
    public final void F(t9 t9Var) {
        super.F(t9Var);
        int size = this.q0.size();
        for (int i = 0; i < size; i++) {
            ((vm) this.q0.get(i)).F(t9Var);
        }
    }

    @Override // defpackage.vm
    public final void P(boolean z, boolean z2) {
        super.P(z, z2);
        int size = this.q0.size();
        for (int i = 0; i < size; i++) {
            ((vm) this.q0.get(i)).P(z, z2);
        }
    }

    public final void R(vm vmVar, int i) {
        if (i == 0) {
            int i2 = this.z0 + 1;
            eg[] egVarArr = this.C0;
            if (i2 >= egVarArr.length) {
                this.C0 = (eg[]) Arrays.copyOf(egVarArr, egVarArr.length * 2);
            }
            eg[] egVarArr2 = this.C0;
            int i3 = this.z0;
            egVarArr2[i3] = new eg(vmVar, 0, this.v0);
            this.z0 = i3 + 1;
            return;
        }
        if (i == 1) {
            int i4 = this.A0 + 1;
            eg[] egVarArr3 = this.B0;
            if (i4 >= egVarArr3.length) {
                this.B0 = (eg[]) Arrays.copyOf(egVarArr3, egVarArr3.length * 2);
            }
            eg[] egVarArr4 = this.B0;
            int i5 = this.A0;
            egVarArr4[i5] = new eg(vmVar, 1, this.v0);
            this.A0 = i5 + 1;
        }
    }

    public final void S(kk0 kk0Var) {
        wm wmVar;
        kk0 kk0Var2;
        boolean W = W(64);
        b(kk0Var, W);
        int size = this.q0.size();
        boolean z = false;
        for (int i = 0; i < size; i++) {
            vm vmVar = (vm) this.q0.get(i);
            boolean[] zArr = vmVar.S;
            zArr[0] = false;
            zArr[1] = false;
            if (vmVar instanceof mb) {
                z = true;
            }
        }
        if (z) {
            for (int i2 = 0; i2 < size; i2++) {
                vm vmVar2 = (vm) this.q0.get(i2);
                if (vmVar2 instanceof mb) {
                    mb mbVar = (mb) vmVar2;
                    for (int i3 = 0; i3 < mbVar.r0; i3++) {
                        vm vmVar3 = mbVar.q0[i3];
                        if (mbVar.t0 || vmVar3.c()) {
                            int i4 = mbVar.s0;
                            if (i4 == 0 || i4 == 1) {
                                vmVar3.S[0] = true;
                            } else if (i4 == 2 || i4 == 3) {
                                vmVar3.S[1] = true;
                            }
                        }
                    }
                }
            }
        }
        HashSet hashSet = this.K0;
        hashSet.clear();
        for (int i5 = 0; i5 < size; i5++) {
            vm vmVar4 = (vm) this.q0.get(i5);
            vmVar4.getClass();
            boolean z2 = vmVar4 instanceof u30;
            if (z2 || (vmVar4 instanceof ta0)) {
                if (z2) {
                    hashSet.add(vmVar4);
                } else {
                    vmVar4.b(kk0Var, W);
                }
            }
        }
        while (hashSet.size() > 0) {
            int size2 = hashSet.size();
            Iterator it = hashSet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                u30 u30Var = (u30) ((vm) it.next());
                for (int i6 = 0; i6 < u30Var.r0; i6++) {
                    if (hashSet.contains(u30Var.q0[i6])) {
                        u30Var.b(kk0Var, W);
                        hashSet.remove(u30Var);
                        break;
                    }
                }
            }
            if (size2 == hashSet.size()) {
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    ((vm) it2.next()).b(kk0Var, W);
                }
                hashSet.clear();
            }
        }
        if (kk0.q) {
            HashSet hashSet2 = new HashSet();
            for (int i7 = 0; i7 < size; i7++) {
                vm vmVar5 = (vm) this.q0.get(i7);
                vmVar5.getClass();
                if (!(vmVar5 instanceof u30) && !(vmVar5 instanceof ta0)) {
                    hashSet2.add(vmVar5);
                }
            }
            wmVar = this;
            kk0Var2 = kk0Var;
            wmVar.a(this, kk0Var2, hashSet2, this.p0[0] == 2 ? 0 : 1, false);
            Iterator it3 = hashSet2.iterator();
            while (it3.hasNext()) {
                vm vmVar6 = (vm) it3.next();
                kr1.h(wmVar, kk0Var2, vmVar6);
                vmVar6.b(kk0Var2, W);
            }
        } else {
            wmVar = this;
            kk0Var2 = kk0Var;
            for (int i8 = 0; i8 < size; i8++) {
                vm vmVar7 = (vm) wmVar.q0.get(i8);
                if (vmVar7 instanceof wm) {
                    int[] iArr = vmVar7.p0;
                    int i9 = iArr[0];
                    int i10 = iArr[1];
                    if (i9 == 2) {
                        vmVar7.M(1);
                    }
                    if (i10 == 2) {
                        vmVar7.N(1);
                    }
                    vmVar7.b(kk0Var2, W);
                    if (i9 == 2) {
                        vmVar7.M(i9);
                    }
                    if (i10 == 2) {
                        vmVar7.N(i10);
                    }
                } else {
                    kr1.h(wmVar, kk0Var2, vmVar7);
                    if (!(vmVar7 instanceof u30) && !(vmVar7 instanceof ta0)) {
                        vmVar7.b(kk0Var2, W);
                    }
                }
            }
        }
        if (wmVar.z0 > 0) {
            qd.d(wmVar, kk0Var2, null, 0);
        }
        if (wmVar.A0 > 0) {
            qd.d(wmVar, kk0Var2, null, 1);
        }
    }

    public final boolean T(int i, boolean z) {
        boolean z2;
        bv bvVar = this.s0;
        ArrayList arrayList = bvVar.e;
        wm wmVar = bvVar.a;
        boolean z3 = false;
        int j = wmVar.j(0);
        int j2 = wmVar.j(1);
        int r = wmVar.r();
        int s = wmVar.s();
        if (z && (j == 2 || j2 == 2)) {
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 >= size) {
                    break;
                }
                Object obj = arrayList.get(i2);
                i2++;
                bp1 bp1Var = (bp1) obj;
                if (bp1Var.f == i && !bp1Var.k()) {
                    z = false;
                    break;
                }
            }
            if (i == 0) {
                if (z && j == 2) {
                    wmVar.M(1);
                    wmVar.O(bvVar.d(wmVar, 0));
                    wmVar.d.e.d(wmVar.q());
                }
            } else if (z && j2 == 2) {
                wmVar.N(1);
                wmVar.L(bvVar.d(wmVar, 1));
                wmVar.e.e.d(wmVar.k());
            }
        }
        int[] iArr = wmVar.p0;
        if (i == 0) {
            int i3 = iArr[0];
            if (i3 == 1 || i3 == 4) {
                int q = wmVar.q() + r;
                wmVar.d.i.d(q);
                wmVar.d.e.d(q - r);
                z2 = true;
            }
            z2 = false;
        } else {
            int i4 = iArr[1];
            if (i4 == 1 || i4 == 4) {
                int k = wmVar.k() + s;
                wmVar.e.i.d(k);
                wmVar.e.e.d(k - s);
                z2 = true;
            }
            z2 = false;
        }
        bvVar.g();
        int size2 = arrayList.size();
        int i5 = 0;
        while (i5 < size2) {
            Object obj2 = arrayList.get(i5);
            i5++;
            bp1 bp1Var2 = (bp1) obj2;
            if (bp1Var2.f == i && (bp1Var2.b != wmVar || bp1Var2.g)) {
                bp1Var2.e();
            }
        }
        int size3 = arrayList.size();
        int i6 = 0;
        while (true) {
            if (i6 >= size3) {
                z3 = true;
                break;
            }
            Object obj3 = arrayList.get(i6);
            i6++;
            bp1 bp1Var3 = (bp1) obj3;
            if (bp1Var3.f == i && (z2 || bp1Var3.b != wmVar)) {
                if (!bp1Var3.h.j) {
                    break;
                }
                if (!bp1Var3.i.j) {
                    break;
                }
                if (!(bp1Var3 instanceof fg) && !bp1Var3.e.j) {
                    break;
                }
            }
        }
        wmVar.M(j);
        wmVar.N(j2);
        return z3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0661  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0677 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:212:0x0685  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0696  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x06b3  */
    /* JADX WARN: Removed duplicated region for block: B:260:0x07c3  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x081a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:279:0x0827 A[LOOP:14: B:278:0x0825->B:279:0x0827, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:292:0x088e  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x08ad  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x08b9  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x08f1  */
    /* JADX WARN: Removed duplicated region for block: B:313:0x08f2 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:315:0x08ed  */
    /* JADX WARN: Removed duplicated region for block: B:316:0x08b5  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x089a  */
    /* JADX WARN: Removed duplicated region for block: B:318:0x0800  */
    /* JADX WARN: Removed duplicated region for block: B:380:0x0902  */
    /* JADX WARN: Removed duplicated region for block: B:592:0x05e0  */
    /* JADX WARN: Removed duplicated region for block: B:610:0x060d A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:613:0x061e  */
    /* JADX WARN: Removed duplicated region for block: B:620:0x063d  */
    /* JADX WARN: Removed duplicated region for block: B:626:0x0653  */
    /* JADX WARN: Removed duplicated region for block: B:628:0x0637  */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v14 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U() {
        /*
            Method dump skipped, instructions count: 2320
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wm.U():void");
    }

    public final boolean W(int i) {
        return (this.D0 & i) == i;
    }

    @Override // defpackage.vm
    public final void n(StringBuilder sb) {
        sb.append(this.j + ":{\n");
        StringBuilder sb2 = new StringBuilder("  actualWidth:");
        sb2.append(this.U);
        sb.append(sb2.toString());
        sb.append("\n");
        sb.append("  actualHeight:" + this.V);
        sb.append("\n");
        ArrayList arrayList = this.q0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((vm) obj).n(sb);
            sb.append(",\n");
        }
        sb.append("}");
    }
}
