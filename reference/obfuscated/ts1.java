package defpackage;

import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ts1 implements wn1 {
    public static final ka1 h = new ka1(-45.96d, 0.0d, 0.0d, 6.0d, 8336.6d, 15500.0d, 120.0d, new double[][]{new double[]{-21.12d, 501.1d, 0.03d}, new double[]{-21.22d, 14865.5d, 0.012d}, new double[]{-16.88d, 9605.2d, 0.012d}, new double[]{-15.3d, 1503.1d, 0.03d}, new double[]{19.7d, 4688.5d, 0.0253d}, new double[]{-10.37d, 11496.7d, 0.012d}, new double[]{7.25d, 7066.0d, 0.1567d}, new double[]{6.28d, 2992.4d, 0.0122d}, new double[]{6.58d, 2119.6d, 0.0518d}, new double[]{2.16d, 12840.0d, 0.0478d}, new double[]{-4.18d, 1002.3d, 0.03d}, new double[]{10.89d, 8753.8d, 0.012d}});
    public static final ka1 i = new ka1(-76.06d, 0.63d, 600.0d, 3.46d, 16000.0d, 15500.0d, 120.0d, new double[][]{new double[]{7.08d, 5860.4d, 0.0334d}, new double[]{-5.03d, 11504.1d, 0.0304d}, new double[]{5.34d, 8817.7d, 0.03d}, new double[]{-4.21d, 1341.8d, 0.1116d}, new double[]{3.03d, 2181.6d, 0.0522d}, new double[]{-1.84d, 9856.6d, 0.03d}});
    public static final Object j = new Object();
    public static int k;
    public static float[] l;
    public final float[] a;
    public final float b;
    public final float c;
    public volatile int d;
    public int e;
    public float f;
    public float g;

    public ts1(int i2) {
        int max = Math.max(8000, i2);
        this.a = d(max);
        float f = max;
        this.b = (float) Math.pow(10000.0d, 1.0d / Math.max(1.0d, (15.0f * f) / 1000.0d));
        this.c = (float) Math.pow(9.999999747378752E-5d, 1.0d / Math.max(1.0d, (20.0f * f) / 1000.0d));
        a(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
    }

    public static float[] c(int i2) {
        ka1 ka1Var;
        int i3;
        double d;
        double[] dArr = new double[65536];
        double[] dArr2 = new double[65536];
        int i4 = 12345;
        int i5 = 1;
        double d2 = 0.0d;
        while (true) {
            ka1Var = i;
            i3 = 32768;
            if (i5 >= 32768) {
                break;
            }
            int i6 = i5;
            double pow = Math.pow(10.0d, ka1Var.a((i5 * i2) / 65536.0d) / 20.0d);
            int i7 = i4 ^ (i4 << 13);
            int i8 = i7 ^ (i7 >> 17);
            i4 = i8 ^ (i8 << 5);
            double d3 = ((i4 & 4294967295L) / 4.294967296E9d) * 6.283185307179586d;
            double cos = Math.cos(d3) * pow;
            double sin = Math.sin(d3) * pow;
            dArr[i6] = cos;
            dArr2[i6] = sin;
            int i9 = 65536 - i6;
            dArr[i9] = cos;
            dArr2[i9] = -sin;
            d2 = (2.0d * pow * pow) + d2;
            i5 = i6 + 1;
        }
        double sqrt = Math.sqrt(d2) / 65536.0d;
        double c = sqrt > 0.0d ? ka1Var.c(4000, i2 / 2.0d) / sqrt : 0.0d;
        for (int i10 = 1; i10 < 65536; i10++) {
            dArr[i10] = dArr[i10] * c;
            dArr2[i10] = dArr2[i10] * c;
        }
        double d4 = i2;
        int max = Math.max(1, (int) Math.round(3.284271104E7d / d4));
        int i11 = 1;
        while (true) {
            int i12 = i11 * max;
            if (i12 >= i3) {
                break;
            }
            double pow2 = Math.pow(10.0d, h.a((i12 * d4) / 65536.0d) / 20.0d);
            if (pow2 < 1.0E-7d) {
                d = d4;
            } else {
                int i13 = i4 ^ (i4 << 13);
                int i14 = i13 ^ (i13 >> 17);
                i4 = i14 ^ (i14 << 5);
                d = d4;
                double d5 = ((i4 & 4294967295L) / 4.294967296E9d) * 6.283185307179586d;
                double d6 = (pow2 * 65536.0d) / 2.0d;
                double cos2 = Math.cos(d5) * d6;
                double sin2 = Math.sin(d5) * d6;
                dArr[i12] = dArr[i12] + cos2;
                dArr2[i12] = dArr2[i12] + sin2;
                int i15 = 65536 - i12;
                dArr[i15] = dArr[i15] + cos2;
                dArr2[i15] = dArr2[i15] - sin2;
            }
            i11++;
            d4 = d;
            i3 = 32768;
        }
        vs.n0(dArr, dArr2, true);
        double d7 = 0.0d;
        for (int i16 = 0; i16 < 65536; i16++) {
            double abs = Math.abs(dArr[i16]);
            if (abs > d7) {
                d7 = abs;
            }
        }
        double d8 = d7 > 0.0d ? 0.891d / d7 : 0.0d;
        float[] fArr = new float[65536];
        for (int i17 = 0; i17 < 65536; i17++) {
            fArr[i17] = (float) (dArr[i17] * d8);
        }
        return fArr;
    }

    public static float[] d(int i2) {
        float[] fArr;
        synchronized (j) {
            try {
                if (l != null) {
                    if (k != i2) {
                    }
                    fArr = l;
                }
                l = c(i2);
                k = i2;
                fArr = l;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fArr;
    }

    @Override // defpackage.wn1
    public final void a(float f) {
        boolean isNaN = Float.isNaN(f);
        float f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (isNaN) {
            f = 0.0f;
        }
        if (f >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f2 = 1.0f;
            if (f <= 1.0f) {
                f2 = f;
            }
        }
        this.g = ((f2 * 0.25f) + 0.75f) * 1122.3345f;
    }

    @Override // defpackage.wn1
    public final float b() {
        int i2 = this.d;
        float f = this.f;
        if (i2 != 0) {
            this.f = Math.min(1.0f, Math.max(f, 1.0E-4f) * this.b);
        } else if (f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            float f2 = f * this.c;
            this.f = f2;
            if (f2 < 1.0E-4f) {
                this.f = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
            }
        }
        float f3 = this.f;
        if (f3 <= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        float[] fArr = this.a;
        int i3 = this.e;
        float f4 = fArr[i3] * f3 * this.g;
        int i4 = i3 + 1;
        this.e = i4;
        if (i4 >= fArr.length) {
            this.e = 0;
        }
        return f4;
    }
}
