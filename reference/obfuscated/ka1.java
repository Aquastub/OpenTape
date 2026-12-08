package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ka1 {
    public final double a;
    public final double b;
    public final double c;
    public final double d;
    public final double e;
    public final double f;
    public final double g;
    public final double[][] h;

    public ka1(double d, double d2, double d3, double d4, double d5, double d6, double d7, double[][] dArr) {
        this.a = d;
        this.b = d2;
        this.c = d3;
        this.d = d4;
        this.e = d5;
        this.f = d6;
        this.g = d7;
        this.h = dArr;
    }

    public final double a(double d) {
        double d2 = 1.0d;
        double log10 = Math.log10(Math.max(d, 1.0d));
        double[][] dArr = this.h;
        int length = dArr.length;
        double d3 = this.a;
        int i = 0;
        while (i < length) {
            double[] dArr2 = dArr[i];
            double log102 = (log10 - Math.log10(dArr2[1])) / dArr2[2];
            d3 += Math.exp((-log102) * log102) * dArr2[0];
            i++;
            d2 = d2;
        }
        double d4 = d2;
        double d5 = this.b;
        if (d5 > 0.0d) {
            d3 += Math.log10(d4 / (Math.pow(this.c / d, 2.0d) + d4)) * d5 * 10.0d;
        }
        double d6 = this.d;
        if (d6 > 0.0d) {
            d3 -= Math.log10(Math.pow(d / this.e, 2.0d) + d4) * (d6 * 10.0d);
        }
        double d7 = this.f;
        return d > d7 ? d3 - (Math.log10(d / d7) * this.g) : d3;
    }

    public final void b(double[] dArr, double[] dArr2, int i) {
        int i2;
        int length = dArr.length;
        Arrays.fill(dArr2, 0.0d);
        int i3 = 0;
        while (true) {
            i2 = length / 2;
            if (i3 > i2) {
                break;
            }
            double log = Math.log(10.0d) * (a(Math.max((i3 * i) / length, 8.0d)) / 20.0d);
            dArr[i3] = log;
            if (i3 > 0 && i3 < i2) {
                dArr[length - i3] = log;
            }
            i3++;
        }
        vs.n0(dArr, dArr2, true);
        for (int i4 = 1; i4 < i2; i4++) {
            dArr[i4] = dArr[i4] * 2.0d;
            dArr2[i4] = dArr2[i4] * 2.0d;
        }
        for (int i5 = i2 + 1; i5 < length; i5++) {
            dArr[i5] = 0.0d;
            dArr2[i5] = 0.0d;
        }
        vs.n0(dArr, dArr2, false);
        for (int i6 = 0; i6 < length; i6++) {
            double exp = Math.exp(dArr[i6]);
            double cos = Math.cos(dArr2[i6]);
            double sin = Math.sin(dArr2[i6]);
            dArr[i6] = cos * exp;
            dArr2[i6] = exp * sin;
        }
    }

    public final double c(int i, double d) {
        double d2 = 20.0d;
        double d3 = 10.0d;
        double pow = Math.pow(10.0d, a(20.0d) / 10.0d);
        double d4 = 0.0d;
        int i2 = 1;
        double d5 = 20.0d;
        while (i2 <= i) {
            double d6 = d2;
            double d7 = d3;
            double pow2 = Math.pow(d / d2, i2 / i) * d6;
            double pow3 = Math.pow(d7, a(pow2) / d7);
            d4 += (pow2 - d5) * (pow + pow3) * 0.5d;
            i2++;
            d5 = pow2;
            pow = pow3;
            d3 = d7;
            d2 = d6;
        }
        return Math.sqrt(d4);
    }
}
