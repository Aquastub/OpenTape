package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class tz0 extends uz0 implements Serializable {
    @Override // defpackage.uz0
    public final int a(int i) {
        return uz0.q.a(i);
    }

    @Override // defpackage.uz0
    public final int b() {
        return uz0.q.b();
    }

    @Override // defpackage.uz0
    public final int c(int i) {
        return uz0.q.c(i);
    }

    @Override // defpackage.uz0
    public final int d(int i, int i2) {
        return uz0.q.d(i, i2);
    }

    @Override // defpackage.uz0
    public final long e() {
        return uz0.q.e();
    }

    @Override // defpackage.uz0
    public final long f(long j, long j2) {
        throw null;
    }

    public final double g(double d, double d2) {
        double nextDouble;
        i0 i0Var = uz0.q;
        i0Var.getClass();
        if (d2 <= d) {
            t0.h(vs.y(Double.valueOf(d), Double.valueOf(d2)));
            return 0.0d;
        }
        double d3 = d2 - d;
        if (!Double.isInfinite(d3) || Math.abs(d) > Double.MAX_VALUE || Math.abs(d2) > Double.MAX_VALUE) {
            nextDouble = d + (i0Var.g().nextDouble() * d3);
        } else {
            double nextDouble2 = ((d2 / 2.0d) - (d / 2.0d)) * i0Var.g().nextDouble();
            nextDouble = d + nextDouble2 + nextDouble2;
        }
        return nextDouble >= d2 ? Math.nextAfter(d2, Double.NEGATIVE_INFINITY) : nextDouble;
    }
}
