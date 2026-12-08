package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ic {
    public float a = 1.0f;
    public float b;
    public float c;
    public float d;
    public float e;
    public float f;
    public float g;

    public static double a(int i, float f) {
        double d = i;
        return (Math.max(1.0d, Math.min(f, 0.49d * d)) * 6.283185307179586d) / d;
    }

    public final float b(float f) {
        float f2 = (this.a * f) + this.f;
        this.f = ((this.b * f) - (this.d * f2)) + this.g;
        this.g = (this.c * f) - (this.e * f2);
        return f2;
    }

    public final void c(double d, double d2, double d3, double d4, double d5, double d6) {
        this.a = (float) (d / d4);
        this.b = (float) (d2 / d4);
        this.c = (float) (d3 / d4);
        this.d = (float) (d5 / d4);
        this.e = (float) (d6 / d4);
    }

    public final void d(float f, float f2, int i) {
        double a = a(i, f);
        double cos = Math.cos(a);
        double sin = Math.sin(a) / (Math.pow(10.0d, f2 / 20.0f) * 2.0d);
        double d = cos + 1.0d;
        double d2 = d / 2.0d;
        c(d2, -d, d2, sin + 1.0d, cos * (-2.0d), 1.0d - sin);
    }

    public final void e(float f, float f2, int i) {
        double a = a(i, f);
        double cos = Math.cos(a);
        double sin = Math.sin(a) / (Math.pow(10.0d, f2 / 20.0f) * 2.0d);
        double d = 1.0d - cos;
        double d2 = d / 2.0d;
        c(d2, d, d2, sin + 1.0d, cos * (-2.0d), 1.0d - sin);
    }
}
