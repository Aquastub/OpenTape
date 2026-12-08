package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class q81 extends r0 implements ur0, t30, f90 {
    public final int s;
    public final int t;
    public final cd u;
    public Object[] v;
    public long w;
    public long x;
    public int y;
    public int z;

    public q81(int i, int i2, cd cdVar) {
        this.s = i;
        this.t = i2;
        this.u = cdVar;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:0|1|(2:3|(7:5|6|(3:(6:(1:(1:11)(2:47|48))(1:49)|12|13|14|15|(3:16|(3:38|39|(3:41|42|43)(1:44))(4:18|(1:23)|32|(2:34|35)(1:36))|37))(4:50|51|52|53)|29|30)(5:59|60|61|(2:63|(1:65))|67)|54|55|15|(3:16|(0)(0)|37)))|70|6|(0)(0)|54|55|15|(3:16|(0)(0)|37)) */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x00b8, code lost:
    
        throw r1.k();
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x00a7, code lost:
    
        r10 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x00a8, code lost:
    
        r4 = r8;
        r8 = r10;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x00ab A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0096 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void i(defpackage.q81 r8, defpackage.v30 r9, defpackage.rn r10) {
        /*
            Method dump skipped, instructions count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.q81.i(q81, v30, rn):void");
    }

    @Override // defpackage.f90
    public final t30 a(jo joVar, int i, cd cdVar) {
        return oi1.z(this, joVar, i, cdVar);
    }

    @Override // defpackage.ur0
    public final boolean b(Object obj) {
        int i;
        boolean z;
        rn[] rnVarArr = xc.a;
        synchronized (this) {
            if (o(obj)) {
                rnVarArr = l(rnVarArr);
                z = true;
            } else {
                z = false;
            }
        }
        for (rn rnVar : rnVarArr) {
            if (rnVar != null) {
                rnVar.resumeWith(ak1.a);
            }
        }
        return z;
    }

    @Override // defpackage.t30
    public final Object collect(v30 v30Var, rn rnVar) {
        i(this, v30Var, rnVar);
        return vo.p;
    }

    @Override // defpackage.r0
    public final s0 d() {
        r81 r81Var = new r81();
        r81Var.a = -1L;
        return r81Var;
    }

    @Override // defpackage.r0
    public final s0[] e() {
        return new r81[2];
    }

    @Override // defpackage.ur0, defpackage.v30
    public final Object emit(Object obj, rn rnVar) {
        q81 q81Var;
        Throwable th;
        rn[] l;
        o81 o81Var;
        if (b(obj)) {
            return ak1.a;
        }
        tf tfVar = new tf(1, oi1.D(rnVar));
        tfVar.r();
        rn[] rnVarArr = xc.a;
        synchronized (this) {
            try {
                if (o(obj)) {
                    try {
                        tfVar.resumeWith(ak1.a);
                        l = l(rnVarArr);
                        o81Var = null;
                        q81Var = this;
                    } catch (Throwable th2) {
                        th = th2;
                        q81Var = this;
                        throw th;
                    }
                } else {
                    try {
                        q81Var = this;
                        try {
                            o81 o81Var2 = new o81(q81Var, m() + this.y + this.z, obj, tfVar);
                            q81Var.k(o81Var2);
                            q81Var.z++;
                            if (q81Var.t == 0) {
                                rnVarArr = q81Var.l(rnVarArr);
                            }
                            l = rnVarArr;
                            o81Var = o81Var2;
                        } catch (Throwable th3) {
                            th = th3;
                            th = th;
                            throw th;
                        }
                    } catch (Throwable th4) {
                        q81Var = this;
                        th = th4;
                        throw th;
                    }
                }
                if (o81Var != null) {
                    tfVar.u(new lf(o81Var, 2));
                }
                for (rn rnVar2 : l) {
                    if (rnVar2 != null) {
                        rnVar2.resumeWith(ak1.a);
                    }
                }
                Object q = tfVar.q();
                vo voVar = vo.p;
                if (q != voVar) {
                    q = ak1.a;
                }
                return q == voVar ? q : ak1.a;
            } catch (Throwable th5) {
                th = th5;
                q81Var = this;
            }
        }
    }

    public final Object g(r81 r81Var, p81 p81Var) {
        tf tfVar = new tf(1, oi1.D(p81Var));
        tfVar.r();
        synchronized (this) {
            try {
                if (p(r81Var) < 0) {
                    r81Var.b = tfVar;
                } else {
                    tfVar.resumeWith(ak1.a);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        Object q = tfVar.q();
        return q == vo.p ? q : ak1.a;
    }

    public final void h() {
        if (this.t != 0 || this.z > 1) {
            Object[] objArr = this.v;
            objArr.getClass();
            while (this.z > 0) {
                long m = m();
                int i = this.y;
                int i2 = this.z;
                if (objArr[((int) ((m + (i + i2)) - 1)) & (objArr.length - 1)] != oi1.d) {
                    return;
                }
                this.z = i2 - 1;
                oi1.c(objArr, m() + this.y + this.z, null);
            }
        }
    }

    public final void j() {
        s0[] s0VarArr;
        Object[] objArr = this.v;
        objArr.getClass();
        oi1.c(objArr, m(), null);
        this.y--;
        long m = m() + 1;
        if (this.w < m) {
            this.w = m;
        }
        if (this.x < m) {
            if (this.q != 0 && (s0VarArr = this.p) != null) {
                for (s0 s0Var : s0VarArr) {
                    if (s0Var != null) {
                        r81 r81Var = (r81) s0Var;
                        long j = r81Var.a;
                        if (j >= 0 && j < m) {
                            r81Var.a = m;
                        }
                    }
                }
            }
            this.x = m;
        }
    }

    public final void k(Object obj) {
        int i = this.y + this.z;
        Object[] objArr = this.v;
        if (objArr == null) {
            objArr = n(null, 0, 2);
        } else if (i >= objArr.length) {
            objArr = n(objArr, i, objArr.length * 2);
        }
        oi1.c(objArr, m() + i, obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final rn[] l(rn[] rnVarArr) {
        s0[] s0VarArr;
        r81 r81Var;
        tf tfVar;
        int length = rnVarArr.length;
        if (this.q != 0 && (s0VarArr = this.p) != null) {
            int length2 = s0VarArr.length;
            int i = 0;
            rnVarArr = rnVarArr;
            while (i < length2) {
                s0 s0Var = s0VarArr[i];
                if (s0Var != null && (tfVar = (r81Var = (r81) s0Var).b) != null && p(r81Var) >= 0) {
                    int length3 = rnVarArr.length;
                    rnVarArr = rnVarArr;
                    if (length >= length3) {
                        rnVarArr = Arrays.copyOf(rnVarArr, Math.max(2, rnVarArr.length * 2));
                    }
                    rnVarArr[length] = tfVar;
                    r81Var.b = null;
                    length++;
                }
                i++;
                rnVarArr = rnVarArr;
            }
        }
        return rnVarArr;
    }

    public final long m() {
        return Math.min(this.x, this.w);
    }

    public final Object[] n(Object[] objArr, int i, int i2) {
        if (i2 <= 0) {
            t0.o("Buffer size overflow");
            return null;
        }
        Object[] objArr2 = new Object[i2];
        this.v = objArr2;
        if (objArr != null) {
            long m = m();
            for (int i3 = 0; i3 < i; i3++) {
                long j = i3 + m;
                oi1.c(objArr2, j, objArr[((int) j) & (objArr.length - 1)]);
            }
        }
        return objArr2;
    }

    public final boolean o(Object obj) {
        int i = this.q;
        int i2 = this.s;
        if (i != 0) {
            int i3 = this.y;
            int i4 = this.t;
            if (i3 >= i4 && this.x <= this.w) {
                int ordinal = this.u.ordinal();
                if (ordinal == 0) {
                    return false;
                }
                if (ordinal != 1) {
                    if (ordinal != 2) {
                        te0.b();
                        return false;
                    }
                }
            }
            k(obj);
            int i5 = this.y + 1;
            this.y = i5;
            if (i5 > i4) {
                j();
            }
            long m = m() + this.y;
            long j = this.w;
            if (((int) (m - j)) > i2) {
                r(1 + j, this.x, m() + this.y, m() + this.y + this.z);
            }
        } else if (i2 != 0) {
            k(obj);
            int i6 = this.y + 1;
            this.y = i6;
            if (i6 > i2) {
                j();
            }
            this.x = m() + this.y;
            return true;
        }
        return true;
    }

    public final long p(r81 r81Var) {
        long j = r81Var.a;
        if (j >= m() + this.y && (this.t > 0 || j > m() || this.z == 0)) {
            return -1L;
        }
        return j;
    }

    public final Object q(r81 r81Var) {
        Object obj;
        rn[] rnVarArr = xc.a;
        synchronized (this) {
            try {
                long p = p(r81Var);
                if (p < 0) {
                    obj = oi1.d;
                } else {
                    long j = r81Var.a;
                    Object[] objArr = this.v;
                    objArr.getClass();
                    Object obj2 = objArr[((int) p) & (objArr.length - 1)];
                    if (obj2 instanceof o81) {
                        obj2 = ((o81) obj2).r;
                    }
                    r81Var.a = p + 1;
                    Object obj3 = obj2;
                    rnVarArr = s(j);
                    obj = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (rn rnVar : rnVarArr) {
            if (rnVar != null) {
                rnVar.resumeWith(ak1.a);
            }
        }
        return obj;
    }

    public final void r(long j, long j2, long j3, long j4) {
        long min = Math.min(j2, j);
        for (long m = m(); m < min; m++) {
            Object[] objArr = this.v;
            objArr.getClass();
            oi1.c(objArr, m, null);
        }
        this.w = j;
        this.x = j2;
        this.y = (int) (j3 - min);
        this.z = (int) (j4 - j3);
    }

    public final rn[] s(long j) {
        long j2;
        long j3;
        long j4;
        rn[] rnVarArr;
        rn[] rnVarArr2;
        s0[] s0VarArr;
        my myVar = oi1.d;
        rn[] rnVarArr3 = xc.a;
        if (j <= this.x) {
            long m = m();
            long j5 = this.y + m;
            int i = this.t;
            if (i == 0 && this.z > 0) {
                j5++;
            }
            int i2 = 0;
            if (this.q != 0 && (s0VarArr = this.p) != null) {
                for (s0 s0Var : s0VarArr) {
                    if (s0Var != null) {
                        long j6 = ((r81) s0Var).a;
                        if (j6 >= 0 && j6 < j5) {
                            j5 = j6;
                        }
                    }
                }
            }
            if (j5 > this.x) {
                long m2 = m() + this.y;
                int i3 = this.q;
                int i4 = this.z;
                if (i3 > 0) {
                    j2 = 1;
                    i4 = Math.min(i4, i - ((int) (m2 - j5)));
                } else {
                    j2 = 1;
                }
                long j7 = this.z + m2;
                if (i4 > 0) {
                    Object[] objArr = this.v;
                    objArr.getClass();
                    j3 = m;
                    rn[] rnVarArr4 = new rn[i4];
                    long j8 = m2;
                    while (true) {
                        if (m2 >= j7) {
                            rnVarArr2 = rnVarArr4;
                            j4 = j5;
                            break;
                        }
                        rnVarArr2 = rnVarArr4;
                        Object obj = objArr[((int) m2) & (objArr.length - 1)];
                        if (obj != myVar) {
                            obj.getClass();
                            o81 o81Var = (o81) obj;
                            j4 = j5;
                            int i5 = i2 + 1;
                            rnVarArr2[i2] = o81Var.s;
                            oi1.c(objArr, m2, myVar);
                            oi1.c(objArr, j8, o81Var.r);
                            j8 += j2;
                            if (i5 >= i4) {
                                break;
                            }
                            i2 = i5;
                        } else {
                            j4 = j5;
                        }
                        m2 += j2;
                        rnVarArr4 = rnVarArr2;
                        j5 = j4;
                    }
                    m2 = j8;
                    rnVarArr = rnVarArr2;
                } else {
                    j3 = m;
                    j4 = j5;
                    rnVarArr = rnVarArr3;
                }
                int i6 = (int) (m2 - j3);
                long j9 = this.q == 0 ? m2 : j4;
                long max = Math.max(this.w, m2 - Math.min(this.s, i6));
                if (i == 0 && max < j7) {
                    Object[] objArr2 = this.v;
                    objArr2.getClass();
                    if (ef0.J(objArr2[((int) max) & (objArr2.length - 1)], myVar)) {
                        m2 += j2;
                        max += j2;
                    }
                }
                r(max, j9, m2, j7);
                h();
                return rnVarArr.length == 0 ? rnVarArr : l(rnVarArr);
            }
        }
        return rnVarArr3;
    }
}
