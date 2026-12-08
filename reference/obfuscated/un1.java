package defpackage;

import com.unity3d.services.UnityAdsConstants;
import java.lang.reflect.Array;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class un1 {
    public final int a;
    public final int b;
    public final vn1 c;
    public final float[][] d;
    public int e;
    public final float[][] f;
    public final float[] g;
    public double h;
    public double i;
    public double j;
    public final wn1 k;
    public final ts1 l;
    public final float m;
    public final float n;
    public float o = -1.0f;
    public float p = -1.0f;
    public float q;
    public float r;
    public float s;
    public float t;
    public float u;
    public float v;
    public double w;

    public un1(int i, int i2, vn1 vn1Var) {
        this.a = i;
        int max = Math.max(1, i2);
        this.b = max;
        this.c = vn1Var;
        Class cls = Float.TYPE;
        this.d = (float[][]) Array.newInstance((Class<?>) cls, max, 2048);
        this.f = (float[][]) Array.newInstance((Class<?>) cls, max, 3);
        this.g = new float[max];
        int i3 = vn1Var == null ? 1 : vn1Var.a;
        int A = fo.A(i3);
        ts1 ts1Var = null;
        this.k = A != 1 ? A != 2 ? null : new fc1(i) : new yl1(i);
        if (i3 != 1 && vn1Var.c) {
            ts1Var = new ts1(i);
        }
        this.l = ts1Var;
        float max2 = Math.max(8000, i);
        this.m = (float) (1.0d - Math.exp((-32.0f) / (0.03f * max2)));
        this.n = (float) (1.0d - Math.exp((-1.0d) / (max2 * 0.01f)));
    }

    /* JADX WARN: Code restructure failed: missing block: B:74:0x0193, code lost:
    
        if (r13 < (-3.0f)) goto L70;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a(java.nio.ByteBuffer r24, int r25, int r26) {
        /*
            Method dump skipped, instructions count: 480
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.un1.a(java.nio.ByteBuffer, int, int):void");
    }

    public final void b(float f) {
        int i = this.a;
        this.q = (float) (1.0d - Math.exp((((float) (Math.pow(0.1733333319425583d, f) * 15000.0d)) * (-6.283185307179586d)) / i));
        this.r = (float) (1.0d - Math.exp((((410.0f * f) + 40.0f) * (-6.283185307179586d)) / i));
        this.v = 320.0f * (f <= 0.3f ? UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT : Math.min(1.0f, (f - 0.3f) / 0.7f));
        this.w = (((r1 * 1.8000001f) + 0.4f) * 6.283185307179586d) / i;
        this.s = (5.0f * f) + 1.0f;
        this.t = (0.4f * f) + 1.0f;
        wn1 wn1Var = this.k;
        if (wn1Var != null) {
            wn1Var.a(f);
        }
        ts1 ts1Var = this.l;
        if (ts1Var != null) {
            ts1Var.a(f);
        }
        this.p = f;
    }
}
