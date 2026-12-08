package defpackage;

import com.unity3d.services.UnityAdsConstants;
import java.util.Arrays;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class fc1 implements wn1 {
    public static final ka1 d = new ka1(-31.91d, 3.028d, 175.9d, 0.9d, 300.0d, 14500.0d, 140.0d, new double[][]{new double[]{6.31d, 695.1d, 0.1269d}, new double[]{-17.18d, 202.7d, 0.0626d}, new double[]{-3.99d, 1313.0d, 0.0578d}, new double[]{3.19d, 4244.6d, 0.0227d}, new double[]{-2.68d, 2179.6d, 0.0881d}, new double[]{3.37d, 1057.4d, 0.02d}});
    public static final ka1 e = new ka1(-35.04d, 3.807d, 146.9d, 1.262d, 300.0d, 14500.0d, 140.0d, new double[][]{new double[]{10.72d, 729.5d, 0.1019d}, new double[]{-25.17d, 204.1d, 0.0622d}, new double[]{6.53d, 406.8d, 0.0621d}, new double[]{5.04d, 12155.5d, 0.0266d}, new double[]{-3.96d, 2181.9d, 0.071d}, new double[]{-2.4d, 5548.0d, 0.0768d}});
    public static final Object f = new Object();
    public static int g;
    public static float[] h;
    public final float[] a;
    public int b;
    public float c;

    public fc1(int i) {
        this.a = f(Math.max(8000, i));
        a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    public static float[] c(int i) {
        int i2;
        double[] dArr;
        double sin;
        int i3;
        cm0 cm0Var = new cm0();
        cm0Var.a = 20250831;
        double d2 = i;
        int max = Math.max(1, (int) Math.round(2841640.96d / d2));
        double d3 = 0.012d * d2;
        int ceil = (int) Math.ceil(6.0d * d3);
        double[] dArr2 = new double[ceil];
        for (int i4 = 0; i4 < ceil; i4++) {
            dArr2[i4] = Math.exp((-i4) / d3) * cm0Var.d();
        }
        double d4 = d3 / 2.0d;
        double sqrt = Math.sqrt(0.3d / d4);
        double sqrt2 = Math.sqrt(0.7d / d4);
        double sqrt3 = Math.sqrt(0.05910000000000004d);
        int i5 = 131072;
        double[] dArr3 = new double[131072];
        double[] dArr4 = new double[131072];
        for (int i6 = 0; i6 < 131072; i6++) {
            dArr3[i6] = (cm0Var.d() * sqrt3) + (cm0Var.d() * 0.97d);
            cm0Var.d();
        }
        double d5 = max;
        double sin2 = (Math.sin(0.0d) * 0.03183098861837907d) + ((d5 * 0.0d) / 131072.0d);
        int i7 = 1;
        while (i7 <= i5) {
            if (i7 == i5) {
                i2 = i5;
                dArr = dArr3;
                sin = d5;
            } else {
                i2 = i5;
                dArr = dArr3;
                double d6 = i7;
                sin = (Math.sin((d6 * 6.283185307179586d) / 131072.0d) * 0.03183098861837907d) + ((d5 * d6) / 131072.0d);
            }
            if (Math.floor(sin) > Math.floor(sin2)) {
                double floor = (Math.floor(sin) - sin2) / (sin - sin2);
                double g2 = (((cm0Var.g() * 2.0d) - 1.0d) * 0.12d) + 1.0d;
                int i8 = (i7 - 1) % i2;
                i3 = i7;
                int i9 = 0;
                while (i9 < ceil) {
                    int i10 = (i8 + i9) % i2;
                    dArr4[i10] = (((cm0Var.d() * sqrt3) + (cm0Var.d() * 0.97d)) * Math.exp((-i9) / d3) * g2 * sqrt2) + (g2 * sqrt * (i9 > 0 ? ((1.0d - floor) * dArr2[i9]) + (dArr2[i9 - 1] * floor) : (1.0d - floor) * dArr2[i9])) + dArr4[i10];
                    cm0Var.d();
                    i9++;
                    d2 = d2;
                }
            } else {
                i3 = i7;
            }
            i7 = i3 + 1;
            sin2 = sin;
            i5 = i2;
            dArr3 = dArr;
            d2 = d2;
        }
        double d7 = d2;
        int i11 = i5;
        double[] dArr5 = dArr3;
        double[] dArr6 = new double[i11];
        double[] dArr7 = new double[i11];
        double[] dArr8 = new double[i11];
        double d8 = d7 / 2.0d;
        ka1 ka1Var = e;
        ka1Var.b(dArr6, dArr7, i);
        d(dArr5, dArr6, dArr7, dArr8);
        double e2 = e(dArr5, ka1Var.c(3000, d8));
        ka1 ka1Var2 = d;
        ka1Var2.b(dArr6, dArr7, i);
        d(dArr4, dArr6, dArr7, dArr8);
        double c = ka1Var2.c(3000, d8);
        double e3 = e(dArr4, c);
        double c2 = ka1Var.c(3000, d8);
        double sqrt4 = Math.sqrt((c * c) + (c2 * c2)) * Math.sqrt(2.0d) * 0.019d;
        double max2 = (Math.max(1, (int) Math.round(7860387.84d / d7)) * 6.283185307179586d) / 131072.0d;
        double d9 = 0.0d;
        int i12 = 0;
        while (i12 < 131072) {
            double d10 = sqrt4;
            double cos = (Math.cos(i12 * max2) * d10) + (dArr4[i12] * e3) + (dArr5[i12] * e2);
            dArr5[i12] = cos;
            double abs = Math.abs(cos);
            if (abs > d9) {
                d9 = abs;
            }
            i12++;
            sqrt4 = d10;
        }
        double d11 = d9 > 0.0d ? 0.891d / d9 : 0.0d;
        float[] fArr = new float[131072];
        for (int i13 = 0; i13 < 131072; i13++) {
            fArr[i13] = (float) (dArr5[i13] * d11);
        }
        return fArr;
    }

    public static void d(double[] dArr, double[] dArr2, double[] dArr3, double[] dArr4) {
        int length = dArr.length;
        Arrays.fill(dArr4, 0.0d);
        vs.n0(dArr, dArr4, false);
        for (int i = 0; i < length; i++) {
            double d2 = dArr[i];
            double d3 = dArr4[i];
            dArr[i] = (dArr2[i] * d2) - (dArr3[i] * d3);
            dArr4[i] = (d3 * dArr2[i]) + (d2 * dArr3[i]);
        }
        vs.n0(dArr, dArr4, true);
    }

    public static double e(double[] dArr, double d2) {
        double d3 = 0.0d;
        for (double d4 : dArr) {
            d3 += d4 * d4;
        }
        double sqrt = Math.sqrt(d3 / dArr.length);
        if (sqrt > 0.0d) {
            return d2 / sqrt;
        }
        return 0.0d;
    }

    public static float[] f(int i) {
        float[] fArr;
        synchronized (f) {
            try {
                if (h != null) {
                    if (g != i) {
                    }
                    fArr = h;
                }
                h = c(i);
                g = i;
                fArr = h;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fArr;
    }

    @Override // defpackage.wn1
    public final void a(float f2) {
        boolean isNaN = Float.isNaN(f2);
        float f3 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (isNaN) {
            f2 = 0.0f;
        }
        if (f2 >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f3 = 1.0f;
            if (f2 <= 1.0f) {
                f3 = f2;
            }
        }
        this.c = ((f3 * 0.35f) + 0.65f) * 2918.0696f;
    }

    @Override // defpackage.wn1
    public final float b() {
        int i = this.b;
        float[] fArr = this.a;
        float f2 = fArr[i] * this.c;
        int i2 = i + 1;
        this.b = i2;
        if (i2 >= fArr.length) {
            this.b = 0;
        }
        return f2;
    }
}
