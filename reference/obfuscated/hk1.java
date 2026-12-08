package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class hk1 {
    public static gk1 a(Object obj) {
        y90 y90Var = (y90) obj;
        gk1 gk1Var = y90Var.unknownFields;
        if (gk1Var != gk1.f) {
            return gk1Var;
        }
        gk1 gk1Var2 = new gk1(0, new int[8], new Object[8], true);
        y90Var.unknownFields = gk1Var2;
        return gk1Var2;
    }

    public static boolean b(int i, yi yiVar, Object obj) {
        int i2 = yiVar.a;
        xi xiVar = (xi) yiVar.d;
        int i3 = i2 >>> 3;
        int i4 = i2 & 7;
        if (i4 == 0) {
            yiVar.y(0);
            ((gk1) obj).c(i3 << 3, Long.valueOf(xiVar.n()));
            return true;
        }
        if (i4 == 1) {
            yiVar.y(1);
            ((gk1) obj).c((i3 << 3) | 1, Long.valueOf(xiVar.k()));
            return true;
        }
        if (i4 == 2) {
            ((gk1) obj).c((i3 << 3) | 2, yiVar.g());
            return true;
        }
        if (i4 != 3) {
            if (i4 == 4) {
                return false;
            }
            if (i4 != 5) {
                throw if0.b();
            }
            yiVar.y(5);
            ((gk1) obj).c(5 | (i3 << 3), Integer.valueOf(xiVar.j()));
            return true;
        }
        gk1 gk1Var = new gk1(0, new int[8], new Object[8], true);
        int i5 = i3 << 3;
        int i6 = i5 | 4;
        int i7 = i + 1;
        if (i7 >= 100) {
            throw new if0("Protocol message had too many levels of nesting.  May be malicious.  Use setRecursionLimit() to increase the recursion depth limit.");
        }
        while (yiVar.c() != Integer.MAX_VALUE && b(i7, yiVar, gk1Var)) {
        }
        if (i6 != yiVar.a) {
            throw new if0("Protocol message end-group tag did not match expected tag.");
        }
        if (gk1Var.e) {
            gk1Var.e = false;
        }
        ((gk1) obj).c(i5 | 3, gk1Var);
        return true;
    }
}
