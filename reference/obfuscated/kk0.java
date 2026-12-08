package defpackage;

import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* JADX INFO: loaded from: classes.dex */
public final class kk0 {
    public static boolean q = false;
    public final vx0 d;
    public final t9 m;
    public la p;
    public int a = 1000;
    public boolean b = false;
    public int c = 0;
    public int e = 32;
    public int f = 32;
    public boolean h = false;
    public boolean[] i = new boolean[32];
    public int j = 1;
    public int k = 0;
    public int l = 32;
    public ba1[] n = new ba1[1000];
    public int o = 0;
    public la[] g = new la[32];

    public kk0() {
        s();
        t9 t9Var = new t9();
        t9Var.a = new vw0();
        t9Var.b = new vw0();
        t9Var.c = new ba1[32];
        this.m = t9Var;
        vx0 vx0Var = new vx0(t9Var);
        vx0Var.f = new ba1[128];
        vx0Var.g = new ba1[128];
        vx0Var.h = 0;
        vx0Var.i = new n8(vx0Var, 22);
        this.d = vx0Var;
        this.p = new la(t9Var);
    }

    public static int n(Object obj) {
        ba1 ba1Var = ((wl) obj).i;
        if (ba1Var != null) {
            return (int) (ba1Var.t + 0.5f);
        }
        return 0;
    }

    public final ba1 a(int i) {
        vw0 vw0Var = (vw0) this.m.b;
        int i2 = vw0Var.b;
        Object obj = null;
        if (i2 > 0) {
            int i3 = i2 - 1;
            Object[] objArr = vw0Var.a;
            Object obj2 = objArr[i3];
            objArr[i3] = null;
            vw0Var.b = i3;
            obj = obj2;
        }
        ba1 ba1Var = (ba1) obj;
        if (ba1Var == null) {
            ba1Var = new ba1(i);
            ba1Var.A = i;
        } else {
            ba1Var.g();
            ba1Var.A = i;
        }
        int i4 = this.o;
        int i5 = this.a;
        if (i4 >= i5) {
            int i6 = i5 * 2;
            this.a = i6;
            this.n = (ba1[]) Arrays.copyOf(this.n, i6);
        }
        ba1[] ba1VarArr = this.n;
        int i7 = this.o;
        this.o = i7 + 1;
        ba1VarArr[i7] = ba1Var;
        return ba1Var;
    }

    public final void b(ba1 ba1Var, ba1 ba1Var2, int i, float f, ba1 ba1Var3, ba1 ba1Var4, int i2, int i3) {
        la laVarL = l();
        if (ba1Var2 == ba1Var3) {
            laVarL.d.g(ba1Var, 1.0f);
            laVarL.d.g(ba1Var4, 1.0f);
            laVarL.d.g(ba1Var2, -2.0f);
        } else {
            ba baVar = laVarL.d;
            if (f == 0.5f) {
                baVar.g(ba1Var, 1.0f);
                laVarL.d.g(ba1Var2, -1.0f);
                laVarL.d.g(ba1Var3, -1.0f);
                laVarL.d.g(ba1Var4, 1.0f);
                if (i > 0 || i2 > 0) {
                    laVarL.b = (-i) + i2;
                }
            } else if (f <= 0.0f) {
                baVar.g(ba1Var, -1.0f);
                laVarL.d.g(ba1Var2, 1.0f);
                laVarL.b = i;
            } else if (f >= 1.0f) {
                baVar.g(ba1Var4, -1.0f);
                laVarL.d.g(ba1Var3, 1.0f);
                laVarL.b = -i2;
            } else {
                float f2 = 1.0f - f;
                baVar.g(ba1Var, f2 * 1.0f);
                laVarL.d.g(ba1Var2, f2 * (-1.0f));
                laVarL.d.g(ba1Var3, (-1.0f) * f);
                laVarL.d.g(ba1Var4, 1.0f * f);
                if (i > 0 || i2 > 0) {
                    laVarL.b = (i2 * f) + ((-i) * f2);
                }
            }
        }
        if (i3 != 8) {
            laVarL.a(this, i3);
        }
        c(laVarL);
    }

    /* JADX WARN: Code duplicated, block: B:119:0x01ab  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f5  */
    public final void c(la laVar) {
        boolean z;
        boolean z2;
        ba1 ba1VarF;
        if (this.k + 1 >= this.l || this.j + 1 >= this.f) {
            o();
        }
        if (laVar.e) {
            z = false;
        } else {
            ArrayList arrayList = laVar.c;
            if (this.g.length != 0) {
                boolean z3 = false;
                while (!z3) {
                    int iD = laVar.d.d();
                    for (int i = 0; i < iD; i++) {
                        ba1 ba1VarE = laVar.d.e(i);
                        if (ba1VarE.r != -1 || ba1VarE.u) {
                            arrayList.add(ba1VarE);
                        }
                    }
                    int size = arrayList.size();
                    if (size > 0) {
                        for (int i2 = 0; i2 < size; i2++) {
                            ba1 ba1Var = (ba1) arrayList.get(i2);
                            if (ba1Var.u) {
                                laVar.h(this, ba1Var, true);
                            } else {
                                laVar.i(this, this.g[ba1Var.r], true);
                            }
                        }
                        arrayList.clear();
                    } else {
                        z3 = true;
                    }
                }
                if (laVar.a != null && laVar.d.d() == 0) {
                    laVar.e = true;
                    this.b = true;
                }
            }
            if (laVar.e()) {
                return;
            }
            float f = laVar.b;
            float f2 = 0.0f;
            if (f < 0.0f) {
                laVar.b = f * (-1.0f);
                ba baVar = laVar.d;
                int i3 = baVar.h;
                for (int i4 = 0; i3 != -1 && i4 < baVar.a; i4++) {
                    float[] fArr = baVar.g;
                    fArr[i3] = fArr[i3] * (-1.0f);
                    i3 = baVar.f[i3];
                }
            }
            int iD2 = laVar.d.d();
            float f3 = 0.0f;
            float f4 = 0.0f;
            ba1 ba1Var2 = null;
            ba1 ba1Var3 = null;
            int i5 = 0;
            boolean z4 = false;
            boolean z5 = false;
            while (i5 < iD2) {
                float f5 = laVar.d.f(i5);
                ba1 ba1VarE2 = laVar.d.e(i5);
                float f6 = f2;
                if (ba1VarE2.A == 1) {
                    if (ba1Var2 == null) {
                        if (ba1VarE2.z <= 1) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        ba1Var2 = ba1VarE2;
                        f3 = f5;
                    } else {
                        if (f3 > f5) {
                            if (ba1VarE2.z > 1) {
                                z4 = false;
                            }
                            ba1Var2 = ba1VarE2;
                            f3 = f5;
                        } else if (z4 || ba1VarE2.z > 1) {
                        }
                        z4 = true;
                        ba1Var2 = ba1VarE2;
                        f3 = f5;
                    }
                } else if (ba1Var2 == null && f5 < f6) {
                    if (ba1Var3 == null) {
                        if (ba1VarE2.z <= 1) {
                            z5 = true;
                        } else {
                            z5 = false;
                        }
                        ba1Var3 = ba1VarE2;
                        f4 = f5;
                    } else {
                        if (f4 > f5) {
                            if (ba1VarE2.z > 1) {
                                z5 = false;
                            }
                            ba1Var3 = ba1VarE2;
                            f4 = f5;
                        } else if (z5 || ba1VarE2.z > 1) {
                        }
                        z5 = true;
                        ba1Var3 = ba1VarE2;
                        f4 = f5;
                    }
                }
                i5++;
                f2 = f6;
            }
            float f7 = f2;
            if (ba1Var2 == null) {
                ba1Var2 = ba1Var3;
            }
            if (ba1Var2 == null) {
                z2 = true;
            } else {
                laVar.g(ba1Var2);
                z2 = false;
            }
            if (laVar.d.d() == 0) {
                laVar.e = true;
            }
            if (z2) {
                if (this.j + 1 >= this.f) {
                    o();
                }
                ba1 ba1VarA = a(3);
                int i6 = this.c + 1;
                this.c = i6;
                this.j++;
                ba1VarA.q = i6;
                t9 t9Var = this.m;
                ((ba1[]) t9Var.c)[i6] = ba1VarA;
                laVar.a = ba1VarA;
                int i7 = this.k;
                h(laVar);
                if (this.k == i7 + 1) {
                    la laVar2 = this.p;
                    laVar2.a = null;
                    laVar2.d.b();
                    for (int i8 = 0; i8 < laVar.d.d(); i8++) {
                        laVar2.d.a(laVar.d.e(i8), laVar.d.f(i8), true);
                    }
                    r(this.p);
                    if (ba1VarA.r == -1) {
                        if (laVar.a == ba1VarA && (ba1VarF = laVar.f(null, ba1VarA)) != null) {
                            laVar.g(ba1VarF);
                        }
                        if (!laVar.e) {
                            laVar.a.i(this, laVar);
                        }
                        ((vw0) t9Var.a).b(laVar);
                        this.k--;
                    }
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            ba1 ba1Var4 = laVar.a;
            if (ba1Var4 == null) {
                return;
            }
            if (ba1Var4.A != 1 && laVar.b < f7) {
                return;
            }
        }
        if (z) {
            return;
        }
        h(laVar);
    }

    public final void d(ba1 ba1Var, int i) {
        int i2 = ba1Var.r;
        if (i2 == -1) {
            ba1Var.h(this, i);
            for (int i3 = 0; i3 < this.c + 1; i3++) {
                ba1 ba1Var2 = ((ba1[]) this.m.c)[i3];
            }
            return;
        }
        if (i2 == -1) {
            la laVarL = l();
            laVarL.a = ba1Var;
            float f = i;
            ba1Var.t = f;
            laVarL.b = f;
            laVarL.e = true;
            c(laVarL);
            return;
        }
        la laVar = this.g[i2];
        if (laVar.e) {
            laVar.b = i;
            return;
        }
        if (laVar.d.d() == 0) {
            laVar.e = true;
            laVar.b = i;
            return;
        }
        la laVarL2 = l();
        if (i < 0) {
            laVarL2.b = i * (-1);
            laVarL2.d.g(ba1Var, 1.0f);
        } else {
            laVarL2.b = i;
            laVarL2.d.g(ba1Var, -1.0f);
        }
        c(laVarL2);
    }

    public final void e(ba1 ba1Var, ba1 ba1Var2, int i, int i2) {
        if (i2 == 8 && ba1Var2.u && ba1Var.r == -1) {
            ba1Var.h(this, ba1Var2.t + i);
            return;
        }
        la laVarL = l();
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            laVarL.b = i;
        }
        ba baVar = laVarL.d;
        if (z) {
            baVar.g(ba1Var, 1.0f);
            laVarL.d.g(ba1Var2, -1.0f);
        } else {
            baVar.g(ba1Var, -1.0f);
            laVarL.d.g(ba1Var2, 1.0f);
        }
        if (i2 != 8) {
            laVarL.a(this, i2);
        }
        c(laVarL);
    }

    public final void f(ba1 ba1Var, ba1 ba1Var2, int i, int i2) {
        la laVarL = l();
        ba1 ba1VarM = m();
        ba1VarM.s = 0;
        laVarL.b(ba1Var, ba1Var2, ba1VarM, i);
        if (i2 != 8) {
            laVarL.d.g(j(i2), (int) (laVarL.d.c(ba1VarM) * (-1.0f)));
        }
        c(laVarL);
    }

    public final void g(ba1 ba1Var, ba1 ba1Var2, int i, int i2) {
        la laVarL = l();
        ba1 ba1VarM = m();
        ba1VarM.s = 0;
        laVarL.c(ba1Var, ba1Var2, ba1VarM, i);
        if (i2 != 8) {
            laVarL.d.g(j(i2), (int) (laVarL.d.c(ba1VarM) * (-1.0f)));
        }
        c(laVarL);
    }

    public final void h(la laVar) {
        int i;
        if (laVar.e) {
            laVar.a.h(this, laVar.b);
        } else {
            la[] laVarArr = this.g;
            int i2 = this.k;
            laVarArr[i2] = laVar;
            ba1 ba1Var = laVar.a;
            ba1Var.r = i2;
            this.k = i2 + 1;
            ba1Var.i(this, laVar);
        }
        if (this.b) {
            int i3 = 0;
            while (i3 < this.k) {
                if (this.g[i3] == null) {
                    System.out.println("WTF");
                }
                la laVar2 = this.g[i3];
                if (laVar2 != null && laVar2.e) {
                    laVar2.a.h(this, laVar2.b);
                    ((vw0) this.m.a).b(laVar2);
                    this.g[i3] = null;
                    int i4 = i3 + 1;
                    int i5 = i4;
                    while (true) {
                        i = this.k;
                        if (i4 >= i) {
                            break;
                        }
                        la[] laVarArr2 = this.g;
                        int i6 = i4 - 1;
                        la laVar3 = laVarArr2[i4];
                        laVarArr2[i6] = laVar3;
                        ba1 ba1Var2 = laVar3.a;
                        if (ba1Var2.r == i4) {
                            ba1Var2.r = i6;
                        }
                        i5 = i4;
                        i4++;
                    }
                    if (i5 < i) {
                        this.g[i5] = null;
                    }
                    this.k = i - 1;
                    i3--;
                }
                i3++;
            }
            this.b = false;
        }
    }

    public final void i() {
        for (int i = 0; i < this.k; i++) {
            la laVar = this.g[i];
            laVar.a.t = laVar.b;
        }
    }

    public final ba1 j(int i) {
        if (this.j + 1 >= this.f) {
            o();
        }
        ba1 ba1VarA = a(4);
        float[] fArr = ba1VarA.w;
        int i2 = this.c + 1;
        this.c = i2;
        this.j++;
        ba1VarA.q = i2;
        ba1VarA.s = i;
        ((ba1[]) this.m.c)[i2] = ba1VarA;
        vx0 vx0Var = this.d;
        vx0Var.i.q = ba1VarA;
        Arrays.fill(fArr, 0.0f);
        fArr[ba1VarA.s] = 1.0f;
        vx0Var.j(ba1VarA);
        return ba1VarA;
    }

    public final ba1 k(Object obj) {
        if (obj == null) {
            return null;
        }
        if (this.j + 1 >= this.f) {
            o();
        }
        if (!(obj instanceof wl)) {
            return null;
        }
        wl wlVar = (wl) obj;
        ba1 ba1Var = wlVar.i;
        if (ba1Var == null) {
            wlVar.k();
            ba1Var = wlVar.i;
        }
        int i = ba1Var.q;
        t9 t9Var = this.m;
        if (i != -1 && i <= this.c && ((ba1[]) t9Var.c)[i] != null) {
            return ba1Var;
        }
        if (i != -1) {
            ba1Var.g();
        }
        int i2 = this.c + 1;
        this.c = i2;
        this.j++;
        ba1Var.q = i2;
        ba1Var.A = 1;
        ((ba1[]) t9Var.c)[i2] = ba1Var;
        return ba1Var;
    }

    public final la l() {
        Object obj;
        t9 t9Var = this.m;
        vw0 vw0Var = (vw0) t9Var.a;
        int i = vw0Var.b;
        if (i > 0) {
            int i2 = i - 1;
            Object[] objArr = vw0Var.a;
            obj = objArr[i2];
            objArr[i2] = null;
            vw0Var.b = i2;
        } else {
            obj = null;
        }
        la laVar = (la) obj;
        if (laVar == null) {
            return new la(t9Var);
        }
        laVar.a = null;
        laVar.d.b();
        laVar.b = 0.0f;
        laVar.e = false;
        return laVar;
    }

    public final ba1 m() {
        if (this.j + 1 >= this.f) {
            o();
        }
        ba1 ba1VarA = a(3);
        int i = this.c + 1;
        this.c = i;
        this.j++;
        ba1VarA.q = i;
        ((ba1[]) this.m.c)[i] = ba1VarA;
        return ba1VarA;
    }

    public final void o() {
        int i = this.e * 2;
        this.e = i;
        this.g = (la[]) Arrays.copyOf(this.g, i);
        t9 t9Var = this.m;
        t9Var.c = (ba1[]) Arrays.copyOf((ba1[]) t9Var.c, this.e);
        int i2 = this.e;
        this.i = new boolean[i2];
        this.f = i2;
        this.l = i2;
    }

    public final void p() {
        vx0 vx0Var = this.d;
        if (vx0Var.e()) {
            i();
            return;
        }
        if (!this.h) {
            q(vx0Var);
            return;
        }
        for (int i = 0; i < this.k; i++) {
            if (!this.g[i].e) {
                q(vx0Var);
                return;
            }
        }
        i();
    }

    public final void q(vx0 vx0Var) {
        for (int i = 0; i < this.k; i++) {
            la laVar = this.g[i];
            int i2 = 1;
            if (laVar.a.A != 1) {
                float f = laVar.b;
                float f2 = 0.0f;
                if (f < 0.0f) {
                    boolean z = false;
                    int i3 = 0;
                    while (!z) {
                        i3 += i2;
                        float f3 = Float.MAX_VALUE;
                        int i4 = -1;
                        int i5 = -1;
                        int i6 = 0;
                        int i7 = 0;
                        while (i6 < this.k) {
                            la laVar2 = this.g[i6];
                            if (laVar2.a.A != i2 && !laVar2.e && laVar2.b < f2) {
                                int iD = laVar2.d.d();
                                int i8 = 0;
                                while (i8 < iD) {
                                    ba1 ba1VarE = laVar2.d.e(i8);
                                    float fC = laVar2.d.c(ba1VarE);
                                    if (fC > f2) {
                                        for (int i9 = 0; i9 < 9; i9++) {
                                            float f4 = ba1VarE.v[i9] / fC;
                                            if ((f4 < f3 && i9 == i7) || i9 > i7) {
                                                i7 = i9;
                                                i5 = ba1VarE.q;
                                                i4 = i6;
                                                f3 = f4;
                                            }
                                        }
                                    }
                                    i8++;
                                    f2 = 0.0f;
                                }
                            }
                            i6++;
                            f2 = 0.0f;
                            i2 = 1;
                        }
                        if (i4 != -1) {
                            la laVar3 = this.g[i4];
                            laVar3.a.r = -1;
                            laVar3.g(((ba1[]) this.m.c)[i5]);
                            ba1 ba1Var = laVar3.a;
                            ba1Var.r = i4;
                            ba1Var.i(this, laVar3);
                        } else {
                            z = true;
                        }
                        if (i3 > this.j / 2) {
                            z = true;
                        }
                        f2 = 0.0f;
                        i2 = 1;
                    }
                    break;
                }
            }
        }
        r(vx0Var);
        i();
    }

    public final void r(la laVar) {
        boolean z;
        int i = 0;
        for (int i2 = 0; i2 < this.j; i2++) {
            this.i[i2] = false;
        }
        boolean z2 = false;
        int i3 = 0;
        while (!z2) {
            i3++;
            if (i3 >= this.j * 2) {
                return;
            }
            ba1 ba1Var = laVar.a;
            if (ba1Var != null) {
                this.i[ba1Var.q] = true;
            }
            ba1 ba1VarD = laVar.d(this.i);
            if (ba1VarD != null) {
                boolean[] zArr = this.i;
                int i4 = ba1VarD.q;
                if (zArr[i4]) {
                    return;
                } else {
                    zArr[i4] = true;
                }
            }
            if (ba1VarD != null) {
                float f = Float.MAX_VALUE;
                int i5 = i;
                int i6 = -1;
                while (i5 < this.k) {
                    la laVar2 = this.g[i5];
                    if (laVar2.a.A != 1 && !laVar2.e) {
                        ba baVar = laVar2.d;
                        int i7 = baVar.h;
                        if (i7 == -1) {
                            z = false;
                            break;
                        }
                        int i8 = i;
                        while (true) {
                            if (i7 == -1 || i8 >= baVar.a) {
                                z = false;
                                break;
                            } else if (baVar.e[i7] == ba1VarD.q) {
                                z = true;
                                break;
                            } else {
                                i7 = baVar.f[i7];
                                i8++;
                            }
                        }
                        if (z) {
                            float fC = laVar2.d.c(ba1VarD);
                            if (fC < 0.0f) {
                                float f2 = (-laVar2.b) / fC;
                                if (f2 < f) {
                                    i6 = i5;
                                    f = f2;
                                }
                            }
                        }
                    }
                    i5++;
                    i = 0;
                }
                if (i6 > -1) {
                    la laVar3 = this.g[i6];
                    laVar3.a.r = -1;
                    laVar3.g(ba1VarD);
                    ba1 ba1Var2 = laVar3.a;
                    ba1Var2.r = i6;
                    ba1Var2.i(this, laVar3);
                }
            } else {
                z2 = true;
            }
            i = 0;
        }
    }

    public final void s() {
        for (int i = 0; i < this.k; i++) {
            la laVar = this.g[i];
            if (laVar != null) {
                ((vw0) this.m.a).b(laVar);
            }
            this.g[i] = null;
        }
    }

    public final void t() {
        t9 t9Var;
        int i = 0;
        while (true) {
            t9Var = this.m;
            ba1[] ba1VarArr = (ba1[]) t9Var.c;
            if (i >= ba1VarArr.length) {
                break;
            }
            ba1 ba1Var = ba1VarArr[i];
            if (ba1Var != null) {
                ba1Var.g();
            }
            i++;
        }
        vw0 vw0Var = (vw0) t9Var.b;
        ba1[] ba1VarArr2 = this.n;
        int length = this.o;
        vw0Var.getClass();
        if (length > ba1VarArr2.length) {
            length = ba1VarArr2.length;
        }
        for (int i2 = 0; i2 < length; i2++) {
            ba1 ba1Var2 = ba1VarArr2[i2];
            int i3 = vw0Var.b;
            Object[] objArr = vw0Var.a;
            if (i3 < objArr.length) {
                objArr[i3] = ba1Var2;
                vw0Var.b = i3 + 1;
            }
        }
        this.o = 0;
        Arrays.fill((ba1[]) t9Var.c, (Object) null);
        this.c = 0;
        vx0 vx0Var = this.d;
        vx0Var.h = 0;
        vx0Var.b = 0.0f;
        this.j = 1;
        for (int i4 = 0; i4 < this.k; i4++) {
            la laVar = this.g[i4];
        }
        s();
        this.k = 0;
        this.p = new la(t9Var);
    }
}
