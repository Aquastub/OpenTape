package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ze {
    public final long a;
    public final long b;
    public final float c;
    public final float d;
    public final float e;
    public final double f;

    public ze(long j, long j2, float f, double d, float f2, float f3) {
        this.a = j;
        this.b = j2;
        this.c = f;
        this.f = d;
        this.d = f2;
        this.e = f3;
    }

    public final float a(long j) {
        long min = Math.min(Math.max(j, this.a), this.b);
        return (float) Math.max(this.d, Math.min(this.e, Math.exp((this.f * (min - r0)) / 1.0E9d) * this.c));
    }
}
