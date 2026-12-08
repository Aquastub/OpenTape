package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes2.dex */
public abstract class nb1 extends vb1 {
    public static boolean A0(CharSequence charSequence) {
        charSequence.getClass();
        for (int i = 0; i < charSequence.length(); i++) {
            if (!oi1.G(charSequence.charAt(i))) {
                return false;
            }
        }
        return true;
    }

    public static char B0(CharSequence charSequence) {
        if (charSequence.length() != 0) {
            return charSequence.charAt(charSequence.length() - 1);
        }
        w31.k("Char sequence is empty.");
        return (char) 0;
    }

    public static int C0(int i, String str, String str2) {
        int i2;
        if ((i & 2) != 0) {
            str.getClass();
            i2 = str.length() - 1;
        } else {
            i2 = 0;
        }
        str.getClass();
        str2.getClass();
        return str.lastIndexOf(str2, i2);
    }

    public static int D0(String str, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = str.length() - 1;
        }
        return str.lastIndexOf(c, i);
    }

    public static List E0(String str) {
        str.getClass();
        lk0 lk0Var = new lk0(str);
        if (!lk0Var.hasNext()) {
            return xy.p;
        }
        Object next = lk0Var.next();
        if (!lk0Var.hasNext()) {
            return xc.I(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (lk0Var.hasNext()) {
            arrayList.add(lk0Var.next());
        }
        return arrayList;
    }

    public static final boolean F0(CharSequence charSequence, int i, CharSequence charSequence2, int i2, int i3, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (i2 < 0 || i < 0 || i > charSequence.length() - i3 || i2 > charSequence2.length() - i3) {
            return false;
        }
        for (int i4 = 0; i4 < i3; i4++) {
            if (!oi1.u(charSequence.charAt(i + i4), charSequence2.charAt(i2 + i4), z)) {
                return false;
            }
        }
        return true;
    }

    public static String G0(String str, String str2) {
        str.getClass();
        return vb1.r0(str, str2, false) ? str.substring(str2.length()) : str;
    }

    public static String H0(String str, String str2) {
        return str.endsWith(str2) ? str.substring(0, str.length() - str2.length()) : str;
    }

    public static final List I0(CharSequence charSequence, String str) {
        int v0 = v0(charSequence, str, 0, false);
        if (v0 == -1) {
            return xc.I(charSequence.toString());
        }
        ArrayList arrayList = new ArrayList(10);
        int i = 0;
        do {
            arrayList.add(charSequence.subSequence(i, v0).toString());
            i = str.length() + v0;
            v0 = v0(charSequence, str, i, false);
        } while (v0 != -1);
        arrayList.add(charSequence.subSequence(i, charSequence.length()).toString());
        return arrayList;
    }

    public static List J0(CharSequence charSequence, String[] strArr) {
        charSequence.getClass();
        if (strArr.length == 1) {
            String str = strArr[0];
            if (str.length() != 0) {
                return I0(charSequence, str);
            }
        }
        List asList = Arrays.asList(strArr);
        asList.getClass();
        oa oaVar = new oa(new tu(charSequence, new hd0(asList, 4)), 2);
        ArrayList arrayList = new ArrayList(hj.v0(oaVar, 10));
        Iterator it = oaVar.iterator();
        while (true) {
            su suVar = (su) it;
            if (!suVar.hasNext()) {
                return arrayList;
            }
            xe0 xe0Var = (xe0) suVar.next();
            xe0Var.getClass();
            arrayList.add(charSequence.subSequence(xe0Var.p, xe0Var.q + 1).toString());
        }
    }

    public static List K0(String str, char[] cArr) {
        if (cArr.length == 1) {
            return I0(str, String.valueOf(cArr[0]));
        }
        oa oaVar = new oa(new tu(str, new hd0(cArr, 3)), 2);
        ArrayList arrayList = new ArrayList(hj.v0(oaVar, 10));
        Iterator it = oaVar.iterator();
        while (true) {
            su suVar = (su) it;
            if (!suVar.hasNext()) {
                return arrayList;
            }
            xe0 xe0Var = (xe0) suVar.next();
            xe0Var.getClass();
            arrayList.add(str.subSequence(xe0Var.p, xe0Var.q + 1).toString());
        }
    }

    public static String L0(String str, String str2) {
        int y0 = y0(str, str2, 0, false, 6);
        return y0 == -1 ? str : str.substring(str2.length() + y0, str.length());
    }

    public static String M0(String str, char c, String str2) {
        int D0 = D0(str, c, 0, 6);
        return D0 == -1 ? str2 : str.substring(D0 + 1, str.length());
    }

    public static String N0(String str) {
        str.getClass();
        str.getClass();
        int C0 = C0(6, str, "/");
        return C0 == -1 ? str : str.substring(1 + C0, str.length());
    }

    public static String O0(String str, char c) {
        str.getClass();
        str.getClass();
        int x0 = x0(str, c, 0, 6);
        return x0 == -1 ? str : str.substring(0, x0);
    }

    public static String P0(String str) {
        str.getClass();
        str.getClass();
        int C0 = C0(6, str, "?");
        return C0 == -1 ? str : str.substring(0, C0);
    }

    public static String Q0(int i, String str) {
        str.getClass();
        if (i < 0) {
            t0.h(fo.i(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(0, i);
    }

    public static CharSequence R0(String str) {
        str.getClass();
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            boolean G = oi1.G(str.charAt(!z ? i : length));
            if (z) {
                if (!G) {
                    break;
                }
                length--;
            } else if (G) {
                i++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i, length + 1);
    }

    public static String S0(String str, char... cArr) {
        str.getClass();
        int length = str.length() - 1;
        int i = 0;
        boolean z = false;
        while (i <= length) {
            char charAt = str.charAt(!z ? i : length);
            int length2 = cArr.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length2) {
                    i2 = -1;
                    break;
                }
                if (charAt == cArr[i2]) {
                    break;
                }
                i2++;
            }
            boolean z2 = i2 >= 0;
            if (z) {
                if (!z2) {
                    break;
                }
                length--;
            } else if (z2) {
                i++;
            } else {
                z = true;
            }
        }
        return str.subSequence(i, length + 1).toString();
    }

    public static boolean s0(CharSequence charSequence, CharSequence charSequence2, boolean z) {
        charSequence.getClass();
        charSequence2.getClass();
        if (charSequence2 instanceof String) {
            if (y0(charSequence, (String) charSequence2, 0, z, 2) >= 0) {
                return true;
            }
        } else if (w0(charSequence, charSequence2, 0, charSequence.length(), z, false) >= 0) {
            return true;
        }
        return false;
    }

    public static boolean t0(CharSequence charSequence, char c) {
        charSequence.getClass();
        return x0(charSequence, c, 0, 2) >= 0;
    }

    public static String u0(int i, String str) {
        str.getClass();
        if (i < 0) {
            t0.h(fo.i(i, "Requested character count ", " is less than zero."));
            return null;
        }
        int length = str.length();
        if (i > length) {
            i = length;
        }
        return str.substring(i);
    }

    public static final int v0(CharSequence charSequence, String str, int i, boolean z) {
        charSequence.getClass();
        str.getClass();
        return (z || !(charSequence instanceof String)) ? w0(charSequence, str, i, charSequence.length(), z, false) : ((String) charSequence).indexOf(str, i);
    }

    public static final int w0(CharSequence charSequence, CharSequence charSequence2, int i, int i2, boolean z, boolean z2) {
        ve0 ve0Var;
        if (z2) {
            charSequence.getClass();
            int length = charSequence.length() - 1;
            if (i > length) {
                i = length;
            }
            if (i2 < 0) {
                i2 = 0;
            }
            ve0Var = new ve0(i, i2, -1);
        } else {
            if (i < 0) {
                i = 0;
            }
            int length2 = charSequence.length();
            if (i2 > length2) {
                i2 = length2;
            }
            ve0Var = new xe0(i, i2, 1);
        }
        boolean z3 = charSequence instanceof String;
        int i3 = ve0Var.r;
        int i4 = ve0Var.q;
        int i5 = ve0Var.p;
        if (!z3 || !(charSequence2 instanceof String)) {
            boolean z4 = z;
            if ((i3 > 0 && i5 <= i4) || (i3 < 0 && i4 <= i5)) {
                while (true) {
                    CharSequence charSequence3 = charSequence;
                    CharSequence charSequence4 = charSequence2;
                    boolean z5 = z4;
                    z4 = z5;
                    if (!F0(charSequence4, 0, charSequence3, i5, charSequence2.length(), z5)) {
                        if (i5 == i4) {
                            break;
                        }
                        i5 += i3;
                        charSequence2 = charSequence4;
                        charSequence = charSequence3;
                    } else {
                        return i5;
                    }
                }
            }
        } else if ((i3 > 0 && i5 <= i4) || (i3 < 0 && i4 <= i5)) {
            int i6 = i5;
            while (true) {
                String str = (String) charSequence2;
                boolean z6 = z;
                if (!vb1.o0(0, i6, str.length(), str, (String) charSequence, z6)) {
                    if (i6 == i4) {
                        break;
                    }
                    i6 += i3;
                    z = z6;
                } else {
                    return i6;
                }
            }
        }
        return -1;
    }

    public static int x0(CharSequence charSequence, char c, int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        charSequence.getClass();
        return !(charSequence instanceof String) ? z0(charSequence, new char[]{c}, i, false) : ((String) charSequence).indexOf(c, i);
    }

    public static /* synthetic */ int y0(CharSequence charSequence, String str, int i, boolean z, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        if ((i2 & 4) != 0) {
            z = false;
        }
        return v0(charSequence, str, i, z);
    }

    public static final int z0(CharSequence charSequence, char[] cArr, int i, boolean z) {
        charSequence.getClass();
        if (!z && cArr.length == 1 && (charSequence instanceof String)) {
            return ((String) charSequence).indexOf(na.n0(cArr), i);
        }
        if (i < 0) {
            i = 0;
        }
        int length = charSequence.length() - 1;
        if (i > length) {
            return -1;
        }
        while (true) {
            char charAt = charSequence.charAt(i);
            for (char c : cArr) {
                if (oi1.u(c, charAt, z)) {
                    return i;
                }
            }
            if (i == length) {
                return -1;
            }
            i++;
        }
    }
}
