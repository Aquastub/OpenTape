package defpackage;

import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r4v0 */
    public final ba1 a(int i) {
        vw0 vw0Var = (vw0) this.m.b;
        int i2 = vw0Var.b;
        ba1 ba1Var = null;
        if (i2 > 0) {
            int i3 = i2 - 1;
            ?? r3 = vw0Var.a;
            ?? r4 = r3[i3];
            r3[i3] = 0;
            vw0Var.b = i3;
            ba1Var = r4;
        }
        ba1 ba1Var2 = ba1Var;
        if (ba1Var2 == null) {
            ba1Var2 = new ba1(i);
            ba1Var2.A = i;
        } else {
            ba1Var2.g();
            ba1Var2.A = i;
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
        ba1VarArr[i7] = ba1Var2;
        return ba1Var2;
    }

    public final void b(ba1 ba1Var, ba1 ba1Var2, int i, float f, ba1 ba1Var3, ba1 ba1Var4, int i2, int i3) {
        la l = l();
        if (ba1Var2 == ba1Var3) {
            l.d.g(ba1Var, 1.0f);
            l.d.g(ba1Var4, 1.0f);
            l.d.g(ba1Var2, -2.0f);
        } else {
            ba baVar = l.d;
            if (f == 0.5f) {
                baVar.g(ba1Var, 1.0f);
                l.d.g(ba1Var2, -1.0f);
                l.d.g(ba1Var3, -1.0f);
                l.d.g(ba1Var4, 1.0f);
                if (i > 0 || i2 > 0) {
                    l.b = (-i) + i2;
                }
            } else if (f <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                baVar.g(ba1Var, -1.0f);
                l.d.g(ba1Var2, 1.0f);
                l.b = i;
            } else if (f >= 1.0f) {
                baVar.g(ba1Var4, -1.0f);
                l.d.g(ba1Var3, 1.0f);
                l.b = -i2;
            } else {
                float f2 = 1.0f - f;
                baVar.g(ba1Var, f2 * 1.0f);
                l.d.g(ba1Var2, f2 * (-1.0f));
                l.d.g(ba1Var3, (-1.0f) * f);
                l.d.g(ba1Var4, 1.0f * f);
                if (i > 0 || i2 > 0) {
                    l.b = (i2 * f) + ((-i) * f2);
                }
            }
        }
        if (i3 != 8) {
            l.a(this, i3);
        }
        c(l);
    }

    /* JADX WARN: Code restructure failed: missing block: B:64:0x00d0, code lost:
    
        if (r4.z <= 1) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x00d3, code lost:
    
        r12 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x00dd, code lost:
    
        if (r4.z <= 1) goto L67;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x00f2, code lost:
    
        if (r4.z <= 1) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x00f5, code lost:
    
        r14 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:92:0x00ff, code lost:
    
        if (r4.z <= 1) goto L85;
     */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void c(defpackage.la r18) {
        /*
            Method dump skipped, instructions count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kk0.c(la):void");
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
            la l = l();
            l.a = ba1Var;
            float f = i;
            ba1Var.t = f;
            l.b = f;
            l.e = true;
            c(l);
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
        la l2 = l();
        if (i < 0) {
            l2.b = i * (-1);
            l2.d.g(ba1Var, 1.0f);
        } else {
            l2.b = i;
            l2.d.g(ba1Var, -1.0f);
        }
        c(l2);
    }

    public final void e(ba1 ba1Var, ba1 ba1Var2, int i, int i2) {
        if (i2 == 8 && ba1Var2.u && ba1Var.r == -1) {
            ba1Var.h(this, ba1Var2.t + i);
            return;
        }
        la l = l();
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            l.b = i;
        }
        ba baVar = l.d;
        if (z) {
            baVar.g(ba1Var, 1.0f);
            l.d.g(ba1Var2, -1.0f);
        } else {
            baVar.g(ba1Var, -1.0f);
            l.d.g(ba1Var2, 1.0f);
        }
        if (i2 != 8) {
            l.a(this, i2);
        }
        c(l);
    }

    public final void f(ba1 ba1Var, ba1 ba1Var2, int i, int i2) {
        la l = l();
        ba1 m = m();
        m.s = 0;
        l.b(ba1Var, ba1Var2, m, i);
        if (i2 != 8) {
            l.d.g(j(i2), (int) (l.d.c(m) * (-1.0f)));
        }
        c(l);
    }

    public final void g(ba1 ba1Var, ba1 ba1Var2, int i, int i2) {
        la l = l();
        ba1 m = m();
        m.s = 0;
        l.c(ba1Var, ba1Var2, m, i);
        if (i2 != 8) {
            l.d.g(j(i2), (int) (l.d.c(m) * (-1.0f)));
        }
        c(l);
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
        ba1 a = a(4);
        float[] fArr = a.w;
        int i2 = this.c + 1;
        this.c = i2;
        this.j++;
        a.q = i2;
        a.s = i;
        ((ba1[]) this.m.c)[i2] = a;
        vx0 vx0Var = this.d;
        vx0Var.i.q = a;
        Arrays.fill(fArr, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        fArr[a.s] = 1.0f;
        vx0Var.j(a);
        return a;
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
        laVar.b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        laVar.e = false;
        return laVar;
    }

    public final ba1 m() {
        if (this.j + 1 >= this.f) {
            o();
        }
        ba1 a = a(3);
        int i = this.c + 1;
        this.c = i;
        this.j++;
        a.q = i;
        ((ba1[]) this.m.c)[i] = a;
        return a;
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
        int i = 0;
        while (true) {
            if (i >= this.k) {
                break;
            }
            la laVar = this.g[i];
            int i2 = 1;
            if (laVar.a.A != 1) {
                float f = laVar.b;
                float f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                if (f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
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
                                int d = laVar2.d.d();
                                int i8 = 0;
                                while (i8 < d) {
                                    ba1 e = laVar2.d.e(i8);
                                    float c = laVar2.d.c(e);
                                    if (c > f2) {
                                        for (int i9 = 0; i9 < 9; i9++) {
                                            float f4 = e.v[i9] / c;
                                            if ((f4 < f3 && i9 == i7) || i9 > i7) {
                                                i7 = i9;
                                                i5 = e.q;
                                                i4 = i6;
                                                f3 = f4;
                                            }
                                        }
                                    }
                                    i8++;
                                    f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                                }
                            }
                            i6++;
                            f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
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
                        f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
                        i2 = 1;
                    }
                }
            }
            i++;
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
            ba1 d = laVar.d(this.i);
            if (d != null) {
                boolean[] zArr = this.i;
                int i4 = d.q;
                if (zArr[i4]) {
                    return;
                } else {
                    zArr[i4] = true;
                }
            }
            if (d != null) {
                float f = Float.MAX_VALUE;
                int i5 = i;
                int i6 = -1;
                while (i5 < this.k) {
                    la laVar2 = this.g[i5];
                    if (laVar2.a.A != 1 && !laVar2.e) {
                        ba baVar = laVar2.d;
                        int i7 = baVar.h;
                        if (i7 != -1) {
                            for (int i8 = i; i7 != -1 && i8 < baVar.a; i8++) {
                                if (baVar.e[i7] == d.q) {
                                    z = true;
                                    break;
                                }
                                i7 = baVar.f[i7];
                            }
                        }
                        z = false;
                        if (z) {
                            float c = laVar2.d.c(d);
                            if (c < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                                float f2 = (-laVar2.b) / c;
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
                    laVar3.g(d);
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
        int i2 = this.o;
        vw0Var.getClass();
        if (i2 > ba1VarArr2.length) {
            i2 = ba1VarArr2.length;
        }
        for (int i3 = 0; i3 < i2; i3++) {
            ba1 ba1Var2 = ba1VarArr2[i3];
            int i4 = vw0Var.b;
            Object[] objArr = vw0Var.a;
            if (i4 < objArr.length) {
                objArr[i4] = ba1Var2;
                vw0Var.b = i4 + 1;
            }
        }
        this.o = 0;
        Arrays.fill((ba1[]) t9Var.c, (Object) null);
        this.c = 0;
        vx0 vx0Var = this.d;
        vx0Var.h = 0;
        vx0Var.b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        this.j = 1;
        for (int i5 = 0; i5 < this.k; i5++) {
            la laVar = this.g[i5];
        }
        s();
        this.k = 0;
        this.p = new la(t9Var);
    }
}
