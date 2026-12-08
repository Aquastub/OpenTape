package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class wa1 extends ps1 implements Serializable {
    public final long[] p;
    public final ks1[] q;
    public final long[] r;
    public final sl0[] s;
    public final ks1[] t;
    public final ms1[] u;
    public final ConcurrentHashMap v = new ConcurrentHashMap();

    public wa1(long[] jArr, ks1[] ks1VarArr, long[] jArr2, ks1[] ks1VarArr2, ms1[] ms1VarArr) {
        this.p = jArr;
        this.q = ks1VarArr;
        this.r = jArr2;
        this.t = ks1VarArr2;
        this.u = ms1VarArr;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i < jArr2.length) {
            ks1 ks1Var = ks1VarArr2[i];
            int i2 = i + 1;
            ks1 ks1Var2 = ks1VarArr2[i2];
            sl0 A0 = sl0.A0(jArr2[i], 0, ks1Var);
            int i3 = ks1Var.q;
            if (ks1Var2.q > i3) {
                arrayList.add(A0);
                arrayList.add(A0.C0(ks1Var2.q - i3));
            } else {
                arrayList.add(A0.C0(r3 - i3));
                arrayList.add(A0);
            }
            i = i2;
        }
        this.s = (sl0[]) arrayList.toArray(new sl0[arrayList.size()]);
    }

    @Override // defpackage.ps1
    public final ks1 a(qe0 qe0Var) {
        long j = qe0Var.w;
        int length = this.u.length;
        ks1[] ks1VarArr = this.t;
        long[] jArr = this.r;
        if (length <= 0 || (jArr.length != 0 && j <= jArr[jArr.length - 1])) {
            int binarySearch = Arrays.binarySearch(jArr, j);
            if (binarySearch < 0) {
                binarySearch = (-binarySearch) - 2;
            }
            return ks1VarArr[binarySearch + 1];
        }
        ls1[] e = e(rl0.C0(us1.w(ks1VarArr[ks1VarArr.length - 1].q + j, 86400L)).w);
        ls1 ls1Var = null;
        for (int i = 0; i < e.length; i++) {
            ls1Var = e[i];
            sl0 sl0Var = ls1Var.p;
            ks1 ks1Var = ls1Var.q;
            if (j < sl0Var.u0(ks1Var)) {
                return ks1Var;
            }
        }
        return ls1Var.r;
    }

    @Override // defpackage.ps1
    public final ls1 b(sl0 sl0Var) {
        Object f = f(sl0Var);
        if (f instanceof ls1) {
            return (ls1) f;
        }
        return null;
    }

    @Override // defpackage.ps1
    public final List c(sl0 sl0Var) {
        Object f = f(sl0Var);
        if (!(f instanceof ls1)) {
            return Collections.singletonList((ks1) f);
        }
        ls1 ls1Var = (ls1) f;
        ks1 ks1Var = ls1Var.r;
        int i = ks1Var.q;
        ks1 ks1Var2 = ls1Var.q;
        return i > ks1Var2.q ? Collections.EMPTY_LIST : Arrays.asList(ks1Var2, ks1Var);
    }

    @Override // defpackage.ps1
    public final boolean d(sl0 sl0Var, ks1 ks1Var) {
        return c(sl0Var).contains(ks1Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x009d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.ls1[] e(int r17) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            java.util.concurrent.ConcurrentHashMap r3 = r0.v
            java.lang.Object r4 = r3.get(r2)
            ls1[] r4 = (defpackage.ls1[]) r4
            if (r4 == 0) goto L13
            return r4
        L13:
            ms1[] r0 = r0.u
            int r4 = r0.length
            ls1[] r4 = new defpackage.ls1[r4]
            r6 = 0
        L19:
            int r7 = r0.length
            if (r6 >= r7) goto Lb4
            r7 = r0[r6]
            ks1 r8 = r7.w
            int r9 = r8.q
            ss r10 = r7.r
            byte r11 = r7.q
            yq0 r12 = r7.p
            if (r11 >= 0) goto L56
            nf0 r13 = defpackage.nf0.p
            long r13 = (long) r1
            boolean r15 = defpackage.nf0.isLeapYear(r13)
            int r15 = r12.h(r15)
            r5 = 1
            int r15 = r15 + r5
            int r15 = r15 + r11
            rl0 r11 = defpackage.rl0.z
            vh r11 = defpackage.vh.YEAR
            r11.j(r13)
            vh r11 = defpackage.vh.DAY_OF_MONTH
            long r13 = (long) r15
            r11.j(r13)
            rl0 r11 = defpackage.rl0.v0(r1, r12, r15)
            if (r10 == 0) goto L54
            hs0 r12 = new hs0
            r12.<init>(r5, r10)
            rl0 r11 = r11.t(r12)
        L54:
            r12 = 0
            goto L79
        L56:
            rl0 r5 = defpackage.rl0.z
            vh r5 = defpackage.vh.YEAR
            long r13 = (long) r1
            r5.j(r13)
            java.lang.String r5 = "month"
            defpackage.us1.Q(r12, r5)
            vh r5 = defpackage.vh.DAY_OF_MONTH
            long r13 = (long) r11
            r5.j(r13)
            rl0 r11 = defpackage.rl0.v0(r1, r12, r11)
            if (r10 == 0) goto L54
            hs0 r5 = new hs0
            r12 = 0
            r5.<init>(r12, r10)
            rl0 r11 = r11.t(r5)
        L79:
            int r5 = r7.t
            long r13 = (long) r5
            rl0 r5 = r11.F0(r13)
            tl0 r10 = r7.s
            sl0 r5 = defpackage.sl0.z0(r5, r10)
            int r10 = r7.u
            ks1 r11 = r7.v
            int r10 = defpackage.fo.A(r10)
            if (r10 == 0) goto L9d
            r13 = 2
            if (r10 == r13) goto L94
            goto La7
        L94:
            int r10 = r11.q
            int r9 = r9 - r10
            long r9 = (long) r9
            sl0 r5 = r5.C0(r9)
            goto La7
        L9d:
            ks1 r10 = defpackage.ks1.u
            int r10 = r10.q
            int r9 = r9 - r10
            long r9 = (long) r9
            sl0 r5 = r5.C0(r9)
        La7:
            ls1 r9 = new ls1
            ks1 r7 = r7.x
            r9.<init>(r5, r8, r7)
            r4[r6] = r9
            int r6 = r6 + 1
            goto L19
        Lb4:
            r0 = 2100(0x834, float:2.943E-42)
            if (r1 >= r0) goto Lbb
            r3.putIfAbsent(r2, r4)
        Lbb:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wa1.e(int):ls1[]");
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wa1)) {
            return (obj instanceof os1) && g() && a(qe0.y).equals(((os1) obj).p);
        }
        wa1 wa1Var = (wa1) obj;
        return Arrays.equals(this.p, wa1Var.p) && Arrays.equals(this.q, wa1Var.q) && Arrays.equals(this.r, wa1Var.r) && Arrays.equals(this.t, wa1Var.t) && Arrays.equals(this.u, wa1Var.u);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0039, code lost:
    
        if (r10.x.G0() <= r0.x.G0()) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x006d, code lost:
    
        if (r10.y0(r4.C0(r5.q - r6.q)) != false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0087, code lost:
    
        if (r10.y0(r4.C0(r5.q - r6.q)) != false) goto L22;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0016, code lost:
    
        if (r10.w0(r0) > 0) goto L16;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object f(defpackage.sl0 r10) {
        /*
            Method dump skipped, instructions count: 232
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.wa1.f(sl0):java.lang.Object");
    }

    public final boolean g() {
        return this.r.length == 0 && this.u.length == 0 && this.t[0].equals(this.q[0]);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.u) ^ (((Arrays.hashCode(this.p) ^ Arrays.hashCode(this.q)) ^ Arrays.hashCode(this.r)) ^ Arrays.hashCode(this.t));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("StandardZoneRules[currentStandardOffset=");
        sb.append(this.q[r2.length - 1]);
        sb.append("]");
        return sb.toString();
    }
}
