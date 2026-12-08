package defpackage;

import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public class la {
    public final ba d;
    public ba1 a = null;
    public float b = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    public final ArrayList c = new ArrayList();
    public boolean e = false;

    public la(t9 t9Var) {
        this.d = new ba(this, t9Var);
    }

    public final void a(kk0 kk0Var, int i) {
        ba1 j = kk0Var.j(i);
        ba baVar = this.d;
        baVar.g(j, 1.0f);
        baVar.g(kk0Var.j(i), -1.0f);
    }

    public final void b(ba1 ba1Var, ba1 ba1Var2, ba1 ba1Var3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        ba baVar = this.d;
        if (z) {
            baVar.g(ba1Var, 1.0f);
            baVar.g(ba1Var2, -1.0f);
            baVar.g(ba1Var3, -1.0f);
        } else {
            baVar.g(ba1Var, -1.0f);
            baVar.g(ba1Var2, 1.0f);
            baVar.g(ba1Var3, 1.0f);
        }
    }

    public final void c(ba1 ba1Var, ba1 ba1Var2, ba1 ba1Var3, int i) {
        boolean z = false;
        if (i != 0) {
            if (i < 0) {
                i *= -1;
                z = true;
            }
            this.b = i;
        }
        ba baVar = this.d;
        if (z) {
            baVar.g(ba1Var, 1.0f);
            baVar.g(ba1Var2, -1.0f);
            baVar.g(ba1Var3, 1.0f);
        } else {
            baVar.g(ba1Var, -1.0f);
            baVar.g(ba1Var2, 1.0f);
            baVar.g(ba1Var3, -1.0f);
        }
    }

    public ba1 d(boolean[] zArr) {
        return f(zArr, null);
    }

    public boolean e() {
        return this.a == null && this.b == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT && this.d.d() == 0;
    }

    public final ba1 f(boolean[] zArr, ba1 ba1Var) {
        int i;
        ba baVar = this.d;
        int d = baVar.d();
        ba1 ba1Var2 = null;
        float f = 0.0f;
        for (int i2 = 0; i2 < d; i2++) {
            float f2 = baVar.f(i2);
            if (f2 < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                ba1 e = baVar.e(i2);
                if ((zArr == null || !zArr[e.q]) && e != ba1Var && (((i = e.A) == 3 || i == 4) && f2 < f)) {
                    f = f2;
                    ba1Var2 = e;
                }
            }
        }
        return ba1Var2;
    }

    public final void g(ba1 ba1Var) {
        ba1 ba1Var2 = this.a;
        ba baVar = this.d;
        if (ba1Var2 != null) {
            baVar.g(ba1Var2, -1.0f);
            this.a.r = -1;
            this.a = null;
        }
        float h = baVar.h(ba1Var, true) * (-1.0f);
        this.a = ba1Var;
        if (h == 1.0f) {
            return;
        }
        this.b /= h;
        int i = baVar.h;
        for (int i2 = 0; i != -1 && i2 < baVar.a; i2++) {
            float[] fArr = baVar.g;
            fArr[i] = fArr[i] / h;
            i = baVar.f[i];
        }
    }

    public final void h(kk0 kk0Var, ba1 ba1Var, boolean z) {
        if (ba1Var.u) {
            ba baVar = this.d;
            float c = baVar.c(ba1Var);
            this.b = (ba1Var.t * c) + this.b;
            baVar.h(ba1Var, z);
            if (z) {
                ba1Var.e(this);
            }
            if (baVar.d() == 0) {
                this.e = true;
                kk0Var.b = true;
            }
        }
    }

    public void i(kk0 kk0Var, la laVar, boolean z) {
        ba baVar = this.d;
        baVar.getClass();
        float c = baVar.c(laVar.a);
        baVar.h(laVar.a, z);
        ba baVar2 = laVar.d;
        int d = baVar2.d();
        for (int i = 0; i < d; i++) {
            ba1 e = baVar2.e(i);
            baVar.a(e, baVar2.c(e) * c, z);
        }
        this.b = (laVar.b * c) + this.b;
        if (z) {
            laVar.a.e(this);
        }
        if (this.a == null || baVar.d() != 0) {
            return;
        }
        this.e = true;
        kk0Var.b = true;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String toString() {
        /*
            r10 = this;
            ba1 r0 = r10.a
            if (r0 != 0) goto L7
            java.lang.String r0 = "0"
            goto L17
        L7:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = ""
            r0.<init>(r1)
            ba1 r1 = r10.a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L17:
            java.lang.String r1 = " = "
            java.lang.String r0 = r0.concat(r1)
            float r1 = r10.b
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r3 = 0
            r4 = 1
            if (r1 == 0) goto L35
            java.lang.StringBuilder r0 = defpackage.fo.u(r0)
            float r1 = r10.b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            r1 = r4
            goto L36
        L35:
            r1 = r3
        L36:
            ba r10 = r10.d
            int r5 = r10.d()
        L3c:
            if (r3 >= r5) goto L98
            ba1 r6 = r10.e(r3)
            if (r6 != 0) goto L45
            goto L95
        L45:
            float r7 = r10.f(r3)
            int r8 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r8 != 0) goto L4e
            goto L95
        L4e:
            java.lang.String r6 = r6.toString()
            r9 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r1 != 0) goto L62
            int r1 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r1 >= 0) goto L72
            java.lang.String r1 = "- "
            java.lang.String r0 = r0.concat(r1)
        L60:
            float r7 = r7 * r9
            goto L72
        L62:
            if (r8 <= 0) goto L6b
            java.lang.String r1 = " + "
            java.lang.String r0 = r0.concat(r1)
            goto L72
        L6b:
            java.lang.String r1 = " - "
            java.lang.String r0 = r0.concat(r1)
            goto L60
        L72:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r1 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            if (r1 != 0) goto L7d
            java.lang.String r0 = r0.concat(r6)
            goto L94
        L7d:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = " "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = r1.toString()
        L94:
            r1 = r4
        L95:
            int r3 = r3 + 1
            goto L3c
        L98:
            if (r1 != 0) goto La1
            java.lang.String r10 = "0.0"
            java.lang.String r10 = r0.concat(r10)
            return r10
        La1:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.la.toString():java.lang.String");
    }
}
