package defpackage;

import com.unity3d.services.UnityAdsConstants;
import java.util.Random;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class yl1 implements wn1 {
    public final int a;
    public final float[] b;
    public final double c;
    public double d;
    public final double e;
    public double f;
    public final double g;
    public double h;
    public float n;
    public float p;
    public final ic i = new ic();
    public final ic j = new ic();
    public final ic k = new ic();
    public final ic l = new ic();
    public final ic m = new ic();
    public float o = -1.0f;
    public final cm0 q = new cm0(305419896);
    public final cm0 r = new cm0(732807390);
    public final cm0 s = new cm0(2135587861);

    public yl1(int i) {
        int max = Math.max(8000, i);
        this.a = max;
        float[] fArr = new float[2048];
        for (int i2 = 0; i2 < 2048; i2++) {
            fArr[i2] = (float) Math.sin((i2 * 6.283185307179586d) / 2048.0d);
        }
        int min = Math.min(340, (int) ((max * 0.45f) / 60.0f));
        min = min > 1023 ? 1023 : min;
        Random random = new Random(94868637773678L);
        float[] fArr2 = new float[2048];
        for (int i3 = 1; i3 <= min; i3++) {
            double d = i3 * 60.0f;
            double log10 = Math.log10(i3) * (-16.0d);
            float nextDouble = (float) (((random.nextDouble() * 0.5d) + 0.75d) * Math.pow(10.0d, (d > 1000.0d ? log10 - (Math.log10(d / 1000.0d) * 9.0d) : log10) / 20.0d));
            int i4 = 0;
            for (int i5 = 0; i5 < 2048; i5++) {
                fArr2[i5] = (fArr[i4] * nextDouble) + fArr2[i5];
                i4 += i3;
                if (i4 >= 2048) {
                    i4 -= 2048;
                }
            }
        }
        float f = 0.0f;
        for (int i6 = 0; i6 < 2048; i6++) {
            float abs = Math.abs(fArr2[i6]);
            if (abs > f) {
                f = abs;
            }
        }
        if (f > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            float f2 = 1.0f / f;
            for (int i7 = 0; i7 < 2048; i7++) {
                fArr2[i7] = fArr2[i7] * f2;
            }
        }
        this.b = fArr2;
        int i8 = this.a;
        double d2 = i8;
        this.c = 122880.0d / d2;
        this.e = 135.0884841043611d / d2;
        this.g = 108.69910102051688d / d2;
        this.i.d(250.0f, 1.0f, i8);
        ic icVar = this.k;
        double a = ic.a(this.a, 10000.0f);
        double cos = Math.cos(a);
        double sin = Math.sin(a) / (Math.max(1.0E-4d, 0.5d) * 2.0d);
        icVar.c(sin, 0.0d, -sin, sin + 1.0d, cos * (-2.0d), 1.0d - sin);
        this.l.e(80.0f, 0.5f, this.a);
        this.m.d(40.0f, 0.7f, this.a);
        a(0.4f);
    }

    @Override // defpackage.wn1
    public final void a(float f) {
        boolean isNaN = Float.isNaN(f);
        float f2 = UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        if (isNaN) {
            f = 0.0f;
        }
        if (f < UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f = 0.0f;
        } else if (f > 1.0f) {
            f = 1.0f;
        }
        this.p = ((((float) Math.pow(f, 2.0d)) * 0.76f) + 0.24f) * 3000.0f;
        if (Float.isNaN(f)) {
            f = 0.0f;
        }
        if (f >= UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            f2 = f > 1.0f ? 1.0f : f;
        }
        if (f2 == this.o) {
            return;
        }
        this.o = f2;
        float f3 = (f2 * 0.75f) + 0.25f;
        this.n = (2.0f * f3) + 0.2f;
        this.j.e((f3 * 12000.0f) + 6000.0f, 0.3f, this.a);
    }

    @Override // defpackage.wn1
    public final float b() {
        double d = this.d;
        int i = (int) d;
        float[] fArr = this.b;
        float f = fArr[i];
        float c = fo.c(fArr[(i + 1) & 2047], f, (float) (d - i), f);
        double d2 = d + this.c;
        this.d = d2;
        if (d2 >= 2048.0d) {
            this.d = d2 - 2048.0d;
        }
        float sin = ((((float) Math.sin(this.h)) * 0.005f) + 0.3f) * c;
        double d3 = this.h + this.g;
        this.h = d3;
        if (d3 > 6.283185307179586d) {
            this.h = d3 - 6.283185307179586d;
        }
        float sin2 = ((float) Math.sin(this.f)) * 0.035f;
        double d4 = this.f + this.e;
        this.f = d4;
        if (d4 > 6.283185307179586d) {
            this.f = d4 - 6.283185307179586d;
        }
        return this.m.b(sin + sin2 + ((this.j.b(this.i.b(this.q.h())) + (this.k.b(this.r.h()) * this.n)) * 0.07f) + (this.l.b(this.s.h()) * 0.1f)) * this.p;
    }
}
