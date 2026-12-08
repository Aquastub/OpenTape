package defpackage;

import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class vx0 extends la {
    public ba1[] f;
    public ba1[] g;
    public int h;
    public n8 i;

    @Override // defpackage.la
    public final ba1 d(boolean[] zArr) {
        int i = -1;
        for (int i2 = 0; i2 < this.h; i2++) {
            ba1[] ba1VarArr = this.f;
            ba1 ba1Var = ba1VarArr[i2];
            if (!zArr[ba1Var.q]) {
                n8 n8Var = this.i;
                n8Var.q = ba1Var;
                int i3 = 8;
                if (i == -1) {
                    while (i3 >= 0) {
                        float f = ((ba1) n8Var.q).w[i3];
                        if (f <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                            if (f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                                i = i2;
                                break;
                            }
                            i3--;
                        }
                    }
                } else {
                    ba1 ba1Var2 = ba1VarArr[i];
                    while (true) {
                        if (i3 >= 0) {
                            float f2 = ba1Var2.w[i3];
                            float f3 = ((ba1) n8Var.q).w[i3];
                            if (f3 == f2) {
                                i3--;
                            } else if (f3 >= f2) {
                            }
                        }
                    }
                }
            }
        }
        if (i == -1) {
            return null;
        }
        return this.f[i];
    }

    @Override // defpackage.la
    public final boolean e() {
        return this.h == 0;
    }

    @Override // defpackage.la
    public final void i(kk0 kk0Var, la laVar, boolean z) {
        ba1 ba1Var = laVar.a;
        if (ba1Var == null) {
            return;
        }
        float[] fArr = ba1Var.w;
        ba baVar = laVar.d;
        int d = baVar.d();
        for (int i = 0; i < d; i++) {
            ba1 e = baVar.e(i);
            float f = baVar.f(i);
            n8 n8Var = this.i;
            n8Var.q = e;
            if (e.p) {
                boolean z2 = true;
                for (int i2 = 0; i2 < 9; i2++) {
                    float[] fArr2 = ((ba1) n8Var.q).w;
                    float f2 = (fArr[i2] * f) + fArr2[i2];
                    fArr2[i2] = f2;
                    if (Math.abs(f2) < 1.0E-4f) {
                        ((ba1) n8Var.q).w[i2] = 0.0f;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    ((vx0) n8Var.r).k((ba1) n8Var.q);
                }
            } else {
                for (int i3 = 0; i3 < 9; i3++) {
                    float f3 = fArr[i3];
                    if (f3 != UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        float f4 = f3 * f;
                        if (Math.abs(f4) < 1.0E-4f) {
                            f4 = 0.0f;
                        }
                        ((ba1) n8Var.q).w[i3] = f4;
                    } else {
                        ((ba1) n8Var.q).w[i3] = 0.0f;
                    }
                }
                j(e);
            }
            this.b = (laVar.b * f) + this.b;
        }
        k(ba1Var);
    }

    public final void j(ba1 ba1Var) {
        int i;
        ba1[] ba1VarArr;
        int i2 = this.h + 1;
        ba1[] ba1VarArr2 = this.f;
        if (i2 > ba1VarArr2.length) {
            ba1[] ba1VarArr3 = (ba1[]) Arrays.copyOf(ba1VarArr2, ba1VarArr2.length * 2);
            this.f = ba1VarArr3;
            this.g = (ba1[]) Arrays.copyOf(ba1VarArr3, ba1VarArr3.length * 2);
        }
        ba1[] ba1VarArr4 = this.f;
        int i3 = this.h;
        ba1VarArr4[i3] = ba1Var;
        int i4 = i3 + 1;
        this.h = i4;
        if (i4 > 1 && ba1VarArr4[i3].q > ba1Var.q) {
            int i5 = 0;
            while (true) {
                i = this.h;
                ba1VarArr = this.g;
                if (i5 >= i) {
                    break;
                }
                ba1VarArr[i5] = this.f[i5];
                i5++;
            }
            Arrays.sort(ba1VarArr, 0, i, new bi(4));
            for (int i6 = 0; i6 < this.h; i6++) {
                this.f[i6] = this.g[i6];
            }
        }
        ba1Var.p = true;
        ba1Var.d(this);
    }

    public final void k(ba1 ba1Var) {
        int i = 0;
        while (i < this.h) {
            if (this.f[i] == ba1Var) {
                while (true) {
                    int i2 = this.h;
                    if (i >= i2 - 1) {
                        this.h = i2 - 1;
                        ba1Var.p = false;
                        return;
                    } else {
                        ba1[] ba1VarArr = this.f;
                        int i3 = i + 1;
                        ba1VarArr[i] = ba1VarArr[i3];
                        i = i3;
                    }
                }
            } else {
                i++;
            }
        }
    }

    @Override // defpackage.la
    public final String toString() {
        n8 n8Var = this.i;
        String str = " goal -> (" + this.b + ") : ";
        for (int i = 0; i < this.h; i++) {
            n8Var.q = this.f[i];
            str = str + n8Var + " ";
        }
        return str;
    }
}
