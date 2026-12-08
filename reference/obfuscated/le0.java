package defpackage;

import android.graphics.Insets;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class le0 {
    public static final le0 e = new le0(0, 0, 0, 0);
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    public le0(int i, int i2, int i3, int i4) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
    }

    public static le0 a(le0 le0Var, le0 le0Var2) {
        return b(Math.max(le0Var.a, le0Var2.a), Math.max(le0Var.b, le0Var2.b), Math.max(le0Var.c, le0Var2.c), Math.max(le0Var.d, le0Var2.d));
    }

    public static le0 b(int i, int i2, int i3, int i4) {
        return (i == 0 && i2 == 0 && i3 == 0 && i4 == 0) ? e : new le0(i, i2, i3, i4);
    }

    public static le0 c(Insets insets) {
        int i;
        int i2;
        int i3;
        int i4;
        i = insets.left;
        i2 = insets.top;
        i3 = insets.right;
        i4 = insets.bottom;
        return b(i, i2, i3, i4);
    }

    public final Insets d() {
        return v9.g(this.a, this.b, this.c, this.d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || le0.class != obj.getClass()) {
            return false;
        }
        le0 le0Var = (le0) obj;
        return this.d == le0Var.d && this.a == le0Var.a && this.c == le0Var.c && this.b == le0Var.b;
    }

    public final int hashCode() {
        return (((((this.a * 31) + this.b) * 31) + this.c) * 31) + this.d;
    }

    public final String toString() {
        return "Insets{left=" + this.a + ", top=" + this.b + ", right=" + this.c + ", bottom=" + this.d + '}';
    }
}
