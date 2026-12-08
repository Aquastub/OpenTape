package defpackage;

import com.sun.jna.Function;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class kb0 {
    public static final int[] a;
    public static final long[] b;

    static {
        int[] iArr = new int[Function.MAX_NARGS];
        int i = 0;
        for (int i2 = 0; i2 < 256; i2++) {
            iArr[i2] = "0123456789abcdef".charAt(i2 & 15) | ("0123456789abcdef".charAt(i2 >> 4) << '\b');
        }
        a = iArr;
        int[] iArr2 = new int[Function.MAX_NARGS];
        for (int i3 = 0; i3 < 256; i3++) {
            iArr2[i3] = "0123456789ABCDEF".charAt(i3 & 15) | ("0123456789ABCDEF".charAt(i3 >> 4) << '\b');
        }
        int[] iArr3 = new int[Function.MAX_NARGS];
        for (int i4 = 0; i4 < 256; i4++) {
            iArr3[i4] = -1;
        }
        int i5 = 0;
        int i6 = 0;
        while (i5 < "0123456789abcdef".length()) {
            iArr3["0123456789abcdef".charAt(i5)] = i6;
            i5++;
            i6++;
        }
        int i7 = 0;
        int i8 = 0;
        while (i7 < "0123456789ABCDEF".length()) {
            iArr3["0123456789ABCDEF".charAt(i7)] = i8;
            i7++;
            i8++;
        }
        long[] jArr = new long[Function.MAX_NARGS];
        for (int i9 = 0; i9 < 256; i9++) {
            jArr[i9] = -1;
        }
        int i10 = 0;
        int i11 = 0;
        while (i10 < "0123456789abcdef".length()) {
            jArr["0123456789abcdef".charAt(i10)] = i11;
            i10++;
            i11++;
        }
        int i12 = 0;
        while (i < "0123456789ABCDEF".length()) {
            jArr["0123456789ABCDEF".charAt(i)] = i12;
            i++;
            i12++;
        }
        b = jArr;
    }

    public static final void a(String str, int i, int i2) {
        int i3 = i2 - i;
        if (i3 < 1) {
            throw new NumberFormatException("Expected at least 1 hexadecimal digits at index " + i + ", but was \"" + str.substring(i, i2) + "\" of length " + i3);
        }
        if (i3 > 16) {
            int i4 = (i3 + i) - 16;
            while (i < i4) {
                if (str.charAt(i) != '0') {
                    StringBuilder t = fo.t(i, "Expected the hexadecimal digit '0' at index ", ", but was '");
                    t.append(str.charAt(i));
                    t.append("'.\nThe result won't fit the type being parsed.");
                    throw new NumberFormatException(t.toString());
                }
                i++;
            }
        }
    }

    public static long b(String str, int i, int i2) {
        nb0 nb0Var = nb0.d;
        nb0Var.getClass();
        us1.k(i, i2, str.length());
        if (nb0Var.c.a) {
            a(str, i, i2);
            return c(str, i, i2);
        }
        if (i2 - i <= 0) {
            throw new NumberFormatException("Expected a hexadecimal number with prefix \"\" and suffix \"\", but was ".concat(str.substring(i, i2)));
        }
        a(str, i, i2);
        return c(str, i, i2);
    }

    public static final long c(String str, int i, int i2) {
        long j = 0;
        while (i < i2) {
            long j2 = j << 4;
            char charAt = str.charAt(i);
            if ((charAt >>> '\b') == 0) {
                long j3 = b[charAt];
                if (j3 >= 0) {
                    j = j2 | j3;
                    i++;
                }
            }
            StringBuilder t = fo.t(i, "Expected a hexadecimal digit at index ", ", but was ");
            t.append(str.charAt(i));
            throw new NumberFormatException(t.toString());
        }
        return j;
    }
}
