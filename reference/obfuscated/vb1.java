package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class vb1 extends ub1 {
    public static String l0(byte[] bArr) {
        return new String(bArr, gh.a);
    }

    public static boolean m0(String str, String str2) {
        str.getClass();
        return str.endsWith(str2);
    }

    public static boolean n0(String str, String str2, boolean z) {
        return str == null ? str2 == null : !z ? str.equals(str2) : str.equalsIgnoreCase(str2);
    }

    public static boolean o0(int i, int i2, int i3, String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        return !z ? str.regionMatches(i, str2, i2, i3) : str.regionMatches(z, i, str2, i2, i3);
    }

    public static String p0(String str, String str2, String str3) {
        str.getClass();
        int v0 = nb1.v0(str, str2, 0, false);
        if (v0 < 0) {
            return str;
        }
        int length = str2.length();
        int i = length >= 1 ? length : 1;
        int length2 = str3.length() + (str.length() - length);
        if (length2 < 0) {
            throw new OutOfMemoryError();
        }
        StringBuilder sb = new StringBuilder(length2);
        int i2 = 0;
        do {
            sb.append((CharSequence) str, i2, v0);
            sb.append(str3);
            i2 = v0 + length;
            if (v0 >= str.length()) {
                break;
            }
            v0 = nb1.v0(str, str2, v0 + i, false);
        } while (v0 > 0);
        sb.append((CharSequence) str, i2, str.length());
        return sb.toString();
    }

    public static boolean q0(String str, int i, String str2, boolean z) {
        str.getClass();
        return !z ? str.startsWith(str2, i) : o0(i, 0, str2.length(), str, str2, z);
    }

    public static boolean r0(String str, String str2, boolean z) {
        str.getClass();
        str2.getClass();
        return !z ? str.startsWith(str2) : o0(0, 0, str2.length(), str, str2, z);
    }
}
