package defpackage;

import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import java.util.HashSet;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class bv {
    public wm a;
    public boolean b;
    public boolean c;
    public wm d;
    public ArrayList e;
    public em f;
    public qb g;
    public ArrayList h;

    public final void a(cv cvVar, int i, ArrayList arrayList, g41 g41Var) {
        bp1 bp1Var = cvVar.d;
        g41 g41Var2 = bp1Var.c;
        cv cvVar2 = bp1Var.i;
        cv cvVar3 = bp1Var.h;
        if (g41Var2 == null) {
            wm wmVar = this.a;
            if (bp1Var == wmVar.d || bp1Var == wmVar.e) {
                return;
            }
            if (g41Var == null) {
                g41Var = new g41();
                g41Var.a = null;
                g41Var.b = new ArrayList();
                g41Var.a = bp1Var;
                arrayList.add(g41Var);
            }
            bp1Var.c = g41Var;
            g41Var.b.add(bp1Var);
            ArrayList arrayList2 = cvVar3.k;
            int size = arrayList2.size();
            int i2 = 0;
            int i3 = 0;
            while (i3 < size) {
                Object obj = arrayList2.get(i3);
                i3++;
                vu vuVar = (vu) obj;
                if (vuVar instanceof cv) {
                    a((cv) vuVar, i, arrayList, g41Var);
                }
            }
            ArrayList arrayList3 = cvVar2.k;
            int size2 = arrayList3.size();
            int i4 = 0;
            while (i4 < size2) {
                Object obj2 = arrayList3.get(i4);
                i4++;
                vu vuVar2 = (vu) obj2;
                if (vuVar2 instanceof cv) {
                    a((cv) vuVar2, i, arrayList, g41Var);
                }
            }
            if (i == 1 && (bp1Var instanceof xl1)) {
                ArrayList arrayList4 = ((xl1) bp1Var).k.k;
                int size3 = arrayList4.size();
                int i5 = 0;
                while (i5 < size3) {
                    Object obj3 = arrayList4.get(i5);
                    i5++;
                    vu vuVar3 = (vu) obj3;
                    if (vuVar3 instanceof cv) {
                        a((cv) vuVar3, i, arrayList, g41Var);
                    }
                }
            }
            ArrayList arrayList5 = cvVar3.l;
            int size4 = arrayList5.size();
            int i6 = 0;
            while (i6 < size4) {
                Object obj4 = arrayList5.get(i6);
                i6++;
                a((cv) obj4, i, arrayList, g41Var);
            }
            ArrayList arrayList6 = cvVar2.l;
            int size5 = arrayList6.size();
            int i7 = 0;
            while (i7 < size5) {
                Object obj5 = arrayList6.get(i7);
                i7++;
                a((cv) obj5, i, arrayList, g41Var);
            }
            if (i == 1 && (bp1Var instanceof xl1)) {
                ArrayList arrayList7 = ((xl1) bp1Var).k.l;
                int size6 = arrayList7.size();
                while (i2 < size6) {
                    Object obj6 = arrayList7.get(i2);
                    i2++;
                    a((cv) obj6, i, arrayList, g41Var);
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:100:0x0274, code lost:
    
        r6 = 1;
        r9 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x0277, code lost:
    
        f(r11, 0, r10, 0, r12);
        r12.d.e.d(r12.q());
        r12.e.e.d(r12.k());
        r12.a = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x029a, code lost:
    
        r7 = r10;
        r0 = r13;
        r10 = r8;
        r8 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x00e8, code lost:
    
        if (r15 != 3) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x00ea, code lost:
    
        if (r6 != r0) goto L80;
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x00ec, code lost:
    
        f(r0, 0, r0, 0, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x00f5, code lost:
    
        r11 = r12.k();
        f(1, (int) ((r11 * r12.W) + 0.5f), 1, r11, r12);
        r12.d.e.d(r12.q());
        r12.e.e.d(r12.k());
        r12.a = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:107:0x012c, code lost:
    
        r8 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x012f, code lost:
    
        if (r15 != 1) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0131, code lost:
    
        f(r8, 0, r6, 0, r12);
        r12.d.e.m = r12.q();
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x0145, code lost:
    
        if (r15 != 2) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x0147, code lost:
    
        r0 = r2[r16];
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0149, code lost:
    
        if (r0 == 1) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x014c, code lost:
    
        if (r0 != 4) goto L92;
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x014f, code lost:
    
        r10 = r6;
        r6 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x0152, code lost:
    
        r0 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:118:0x0154, code lost:
    
        f(1, (int) ((r4 * r25.q()) + 0.5f), r6, r12.k(), r12);
        r12.d.e.d(r12.q());
        r12.e.e.d(r12.k());
        r12.a = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:119:0x0182, code lost:
    
        r10 = r6;
        r6 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:120:0x018a, code lost:
    
        if (r7[r16].f == null) goto L99;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x0190, code lost:
    
        if (r7[1].f != null) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:123:0x0192, code lost:
    
        f(r8, 0, r10, 0, r12);
        r12.d.e.d(r12.q());
        r12.e.e.d(r12.k());
        r12.a = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:124:0x01b4, code lost:
    
        r8 = r0;
        r10 = r6;
        r6 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x00c9, code lost:
    
        if (r6 == 2) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x00c0, code lost:
    
        if (r13 == 2) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00d4, code lost:
    
        if (r13 != 3) goto L100;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00d6, code lost:
    
        if (r6 == r0) goto L77;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d9, code lost:
    
        if (r6 != 1) goto L76;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00dc, code lost:
    
        r8 = r0;
        r0 = 3;
        r10 = r6;
        r6 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x01b8, code lost:
    
        if (r10 != r0) goto L134;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x01ba, code lost:
    
        if (r13 == r8) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x01bc, code lost:
    
        if (r13 != r6) goto L105;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x01bf, code lost:
    
        r9 = r0;
        r7 = r10;
        r0 = r13;
        r10 = r8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x01c3, code lost:
    
        r8 = r6;
        r6 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x029f, code lost:
    
        if (r0 != r9) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x02a1, code lost:
    
        if (r7 != r9) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x02a3, code lost:
    
        if (r15 == r6) goto L148;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x02a5, code lost:
    
        if (r1 != r6) goto L140;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x02a9, code lost:
    
        if (r1 != 2) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x02ab, code lost:
    
        if (r15 != 2) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x02af, code lost:
    
        if (r2[r16] != r8) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x02b3, code lost:
    
        if (r2[r6] != r8) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x02b5, code lost:
    
        f(r8, (int) ((r4 * r25.q()) + 0.5f), r8, (int) ((r14 * r25.k()) + 0.5f), r12);
        r12.d.e.d(r12.q());
        r12.e.e.d(r12.k());
        r12.a = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x02e8, code lost:
    
        f(r10, 0, r10, 0, r12);
        r12.d.e.m = r12.q();
        r12.e.e.m = r12.k();
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01c7, code lost:
    
        if (r1 != r0) goto L114;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01c9, code lost:
    
        if (r13 != r8) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01cb, code lost:
    
        f(r8, 0, r8, 0, r12);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01d3, code lost:
    
        r9 = r12.q();
        r0 = r12.W;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01dc, code lost:
    
        if (r12.X != (-1)) goto L113;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x01de, code lost:
    
        r0 = 1.0f / r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x01e0, code lost:
    
        f(r6, r9, r6, (int) ((r9 * r0) + 0.5f), r12);
        r12.d.e.d(r12.q());
        r12.e.e.d(r12.k());
        r12.a = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x0208, code lost:
    
        if (r1 != 1) goto L117;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x020a, code lost:
    
        f(r13, 0, r8, 0, r12);
        r12.e.e.m = r12.k();
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x021f, code lost:
    
        r11 = r8;
        r8 = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x0222, code lost:
    
        if (r1 != 2) goto L126;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0224, code lost:
    
        r7 = r2[1];
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0226, code lost:
    
        if (r7 == r6) goto L125;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x0229, code lost:
    
        if (r7 != 4) goto L124;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x022c, code lost:
    
        r0 = r8;
        r7 = r10;
        r10 = r11;
        r9 = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0231, code lost:
    
        f(r8, r12.q(), r6, (int) ((r14 * r25.k()) + 0.5f), r12);
        r12.d.e.d(r12.q());
        r12.e.e.d(r12.k());
        r12.a = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x025f, code lost:
    
        r0 = r8;
        r8 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0267, code lost:
    
        if (r7[2].f == null) goto L133;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x026f, code lost:
    
        if (r7[3].f != null) goto L131;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0272, code lost:
    
        r7 = r10;
        r10 = r11;
     */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0324  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0337  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(defpackage.wm r25) {
        /*
            Method dump skipped, instructions count: 860
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.bv.b(wm):void");
    }

    public final void c() {
        wm wmVar = this.a;
        ArrayList arrayList = this.h;
        ArrayList arrayList2 = this.e;
        arrayList2.clear();
        wm wmVar2 = this.d;
        wmVar2.d.f();
        wmVar2.e.f();
        arrayList2.add(wmVar2.d);
        arrayList2.add(wmVar2.e);
        ArrayList arrayList3 = wmVar2.q0;
        int size = arrayList3.size();
        HashSet hashSet = null;
        int i = 0;
        while (i < size) {
            Object obj = arrayList3.get(i);
            i++;
            vm vmVar = (vm) obj;
            if (vmVar instanceof ta0) {
                ua0 ua0Var = new ua0(vmVar);
                vmVar.d.f();
                vmVar.e.f();
                ua0Var.f = ((ta0) vmVar).u0;
                arrayList2.add(ua0Var);
            } else {
                if (vmVar.x()) {
                    if (vmVar.b == null) {
                        vmVar.b = new fg(vmVar, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(vmVar.b);
                } else {
                    arrayList2.add(vmVar.d);
                }
                if (vmVar.y()) {
                    if (vmVar.c == null) {
                        vmVar.c = new fg(vmVar, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(vmVar.c);
                } else {
                    arrayList2.add(vmVar.e);
                }
                if (vmVar instanceof jb0) {
                    arrayList2.add(new ib0(vmVar));
                }
            }
        }
        if (hashSet != null) {
            arrayList2.addAll(hashSet);
        }
        int size2 = arrayList2.size();
        int i2 = 0;
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            ((bp1) obj2).f();
        }
        int size3 = arrayList2.size();
        int i3 = 0;
        while (i3 < size3) {
            Object obj3 = arrayList2.get(i3);
            i3++;
            bp1 bp1Var = (bp1) obj3;
            if (bp1Var.b != wmVar2) {
                bp1Var.d();
            }
        }
        arrayList.clear();
        e(wmVar.d, 0, arrayList);
        e(wmVar.e, 1, arrayList);
        this.b = false;
    }

    public final int d(wm wmVar, int i) {
        ArrayList arrayList;
        int i2;
        long max;
        float f;
        wm wmVar2 = wmVar;
        ArrayList arrayList2 = this.h;
        int size = arrayList2.size();
        long j = 0;
        int i3 = 0;
        long j2 = 0;
        while (i3 < size) {
            bp1 bp1Var = ((g41) arrayList2.get(i3)).a;
            if (!(bp1Var instanceof fg) ? !(i != 0 ? (bp1Var instanceof xl1) : (bp1Var instanceof ob0)) : ((fg) bp1Var).f != i) {
                cv cvVar = (i == 0 ? wmVar2.d : wmVar2.e).h;
                cv cvVar2 = (i == 0 ? wmVar2.d : wmVar2.e).i;
                cv cvVar3 = bp1Var.h;
                cv cvVar4 = bp1Var.i;
                boolean contains = cvVar3.l.contains(cvVar);
                boolean contains2 = cvVar4.l.contains(cvVar2);
                long j3 = bp1Var.j();
                if (contains && contains2) {
                    long b = g41.b(cvVar3, j);
                    arrayList = arrayList2;
                    long a = g41.a(cvVar4, j);
                    long j4 = b - j3;
                    int i4 = cvVar4.f;
                    i2 = i3;
                    if (j4 >= (-i4)) {
                        j4 += i4;
                    }
                    long j5 = cvVar3.f;
                    long j6 = ((-a) - j3) - j5;
                    if (j6 >= j5) {
                        j6 -= j5;
                    }
                    vm vmVar = bp1Var.b;
                    if (i == 0) {
                        f = vmVar.d0;
                    } else if (i == 1) {
                        f = vmVar.e0;
                    } else {
                        vmVar.getClass();
                        f = -1.0f;
                    }
                    float f2 = f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? (long) ((j4 / (1.0f - f)) + (j6 / f)) : 0L;
                    max = (cvVar3.f + ((((long) ((f2 * f) + 0.5f)) + j3) + ((long) fo.c(1.0f, f, f2, 0.5f)))) - cvVar4.f;
                } else {
                    arrayList = arrayList2;
                    i2 = i3;
                    max = contains ? Math.max(g41.b(cvVar3, cvVar3.f), cvVar3.f + j3) : contains2 ? Math.max(-g41.a(cvVar4, cvVar4.f), (-cvVar4.f) + j3) : (bp1Var.j() + cvVar3.f) - cvVar4.f;
                }
            } else {
                arrayList = arrayList2;
                max = j;
                i2 = i3;
            }
            j2 = Math.max(j2, max);
            i3 = i2 + 1;
            arrayList2 = arrayList;
            wmVar2 = wmVar;
            j = 0;
        }
        return (int) j2;
    }

    public final void e(bp1 bp1Var, int i, ArrayList arrayList) {
        cv cvVar = bp1Var.h;
        cv cvVar2 = bp1Var.i;
        ArrayList arrayList2 = cvVar.k;
        int size = arrayList2.size();
        int i2 = 0;
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList2.get(i3);
            i3++;
            vu vuVar = (vu) obj;
            if (vuVar instanceof cv) {
                a((cv) vuVar, i, arrayList, null);
            } else if (vuVar instanceof bp1) {
                a(((bp1) vuVar).h, i, arrayList, null);
            }
        }
        ArrayList arrayList3 = cvVar2.k;
        int size2 = arrayList3.size();
        int i4 = 0;
        while (i4 < size2) {
            Object obj2 = arrayList3.get(i4);
            i4++;
            vu vuVar2 = (vu) obj2;
            if (vuVar2 instanceof cv) {
                a((cv) vuVar2, i, arrayList, null);
            } else if (vuVar2 instanceof bp1) {
                a(((bp1) vuVar2).i, i, arrayList, null);
            }
        }
        if (i == 1) {
            ArrayList arrayList4 = ((xl1) bp1Var).k.k;
            int size3 = arrayList4.size();
            while (i2 < size3) {
                Object obj3 = arrayList4.get(i2);
                i2++;
                vu vuVar3 = (vu) obj3;
                if (vuVar3 instanceof cv) {
                    a((cv) vuVar3, i, arrayList, null);
                }
            }
        }
    }

    public final void f(int i, int i2, int i3, int i4, vm vmVar) {
        qb qbVar = this.g;
        qbVar.a = i;
        qbVar.b = i3;
        qbVar.c = i2;
        qbVar.d = i4;
        this.f.b(vmVar, qbVar);
        vmVar.O(qbVar.e);
        vmVar.L(qbVar.f);
        vmVar.E = qbVar.h;
        vmVar.I(qbVar.g);
    }

    public final void g() {
        ob obVar;
        bv bvVar = this;
        ArrayList arrayList = bvVar.a.q0;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            int i2 = i + 1;
            vm vmVar = (vm) arrayList.get(i);
            if (!vmVar.a) {
                int[] iArr = vmVar.p0;
                int i3 = iArr[0];
                int i4 = iArr[1];
                int i5 = vmVar.r;
                int i6 = vmVar.s;
                boolean z = i3 == 2 || (i3 == 3 && i5 == 1);
                boolean z2 = i4 == 2 || (i4 == 3 && i6 == 1);
                rv rvVar = vmVar.d.e;
                boolean z3 = rvVar.j;
                rv rvVar2 = vmVar.e.e;
                boolean z4 = rvVar2.j;
                boolean z5 = z;
                if (z3 && z4) {
                    bvVar.f(1, rvVar.g, 1, rvVar2.g, vmVar);
                    vmVar.a = true;
                } else if (z3 && z2) {
                    f(1, rvVar.g, 2, rvVar2.g, vmVar);
                    xl1 xl1Var = vmVar.e;
                    if (i4 == 3) {
                        xl1Var.e.m = vmVar.k();
                    } else {
                        xl1Var.e.d(vmVar.k());
                        vmVar.a = true;
                    }
                } else if (z4 && z5) {
                    f(2, rvVar.g, 1, rvVar2.g, vmVar);
                    ob0 ob0Var = vmVar.d;
                    if (i3 == 3) {
                        ob0Var.e.m = vmVar.q();
                    } else {
                        ob0Var.e.d(vmVar.q());
                        vmVar.a = true;
                    }
                }
                if (vmVar.a && (obVar = vmVar.e.l) != null) {
                    obVar.d(vmVar.a0);
                }
                bvVar = this;
            }
            i = i2;
        }
    }
}
