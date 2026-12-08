package defpackage;

import android.graphics.Point;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class n30 {
    public float a;
    public int b;
    public int c;
    public int d;
    public m30 e;

    public final boolean a(int i, int i2) {
        double d;
        double d2;
        Point point;
        float f;
        int i3;
        float f2;
        int i4;
        double d3;
        double d4;
        m30 m30Var = this.e;
        if (m30Var == m30.p) {
            int i5 = (this.b / 90) % 2;
            float f3 = this.a;
            if (i5 == 1) {
                float f4 = i2;
                float f5 = i * f3;
                if (f4 > f5) {
                    d3 = f5;
                    i2 = (int) (d3 + 0.5d);
                } else {
                    d4 = f4 / f3;
                    i = (int) (d4 + 0.5d);
                }
            } else {
                float f6 = i;
                float f7 = i2 * f3;
                if (f6 > f7) {
                    d4 = f7;
                    i = (int) (d4 + 0.5d);
                } else {
                    d3 = f6 / f3;
                    i2 = (int) (d3 + 0.5d);
                }
            }
            point = new Point(i, i2);
        } else {
            int i6 = this.b;
            if (m30Var == m30.q) {
                if ((i6 / 90) % 2 == 1) {
                    if (i != 0 && i2 != 0) {
                        f2 = i * this.a;
                        i4 = (int) (f2 + 0.5d);
                    }
                    i = 0;
                    i4 = 0;
                } else {
                    if (i != 0 && i2 != 0) {
                        f2 = i / this.a;
                        i4 = (int) (f2 + 0.5d);
                    }
                    i = 0;
                    i4 = 0;
                }
                point = new Point(i, i4);
            } else if (m30Var == m30.r) {
                if ((i6 / 90) % 2 == 1) {
                    if (i != 0 && i2 != 0) {
                        f = i2 / this.a;
                        i3 = (int) (f + 0.5d);
                    }
                    i3 = 0;
                    i2 = 0;
                } else {
                    if (i != 0 && i2 != 0) {
                        f = i2 * this.a;
                        i3 = (int) (f + 0.5d);
                    }
                    i3 = 0;
                    i2 = 0;
                }
                point = new Point(i3, i2);
            } else {
                if ((i6 / 90) % 2 == 1) {
                    if (i != 0 && i2 != 0) {
                        float f8 = this.a;
                        float f9 = i2;
                        float f10 = i;
                        if (f8 > (1.0f * f9) / f10) {
                            d = f10 * f8;
                            i2 = (int) (d + 0.5d);
                        } else {
                            d2 = f9 / f8;
                            i = (int) (d2 + 0.5d);
                        }
                    }
                    i = 0;
                    i2 = 0;
                } else {
                    if (i != 0 && i2 != 0) {
                        float f11 = this.a;
                        float f12 = i;
                        float f13 = i2;
                        if (f11 > (1.0f * f12) / f13) {
                            d2 = f13 * f11;
                            i = (int) (d2 + 0.5d);
                        } else {
                            d = f12 / f11;
                            i2 = (int) (d + 0.5d);
                        }
                    }
                    i = 0;
                    i2 = 0;
                }
                point = new Point(i, i2);
            }
        }
        int i7 = point.x;
        boolean z = (i7 == this.c && point.y == this.d) ? false : true;
        this.c = i7;
        this.d = point.y;
        return z;
    }
}
