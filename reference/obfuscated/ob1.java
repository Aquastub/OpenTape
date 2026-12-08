package defpackage;

import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class ob1 extends sc {
    public static String e0(String str) {
        List E0 = nb1.E0(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : E0) {
            if (!nb1.A0((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(hj.v0(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            String str2 = (String) obj2;
            int length = str2.length();
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    i3 = -1;
                    break;
                }
                if (!oi1.G(str2.charAt(i3))) {
                    break;
                }
                i3++;
            }
            if (i3 == -1) {
                i3 = str2.length();
            }
            arrayList2.add(Integer.valueOf(i3));
        }
        Integer num = (Integer) fj.R0(arrayList2);
        int intValue = num != null ? num.intValue() : 0;
        int length2 = str.length();
        E0.size();
        int size2 = E0.size() - 1;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : E0) {
            int i4 = i + 1;
            if (i < 0) {
                gj.u0();
                throw null;
            }
            String str3 = (String) obj3;
            String u0 = ((i == 0 || i == size2) && nb1.A0(str3)) ? null : nb1.u0(intValue, str3);
            if (u0 != null) {
                arrayList3.add(u0);
            }
            i = i4;
        }
        StringBuilder sb = new StringBuilder(length2);
        fj.K0(arrayList3, sb, "\n", "", "", "...", null);
        return sb.toString();
    }

    public static String f0(String str) {
        if (nb1.A0("|")) {
            t0.k("marginPrefix must be non-blank string.");
            return null;
        }
        List E0 = nb1.E0(str);
        int length = str.length();
        E0.size();
        int size = E0.size() - 1;
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : E0) {
            int i2 = i + 1;
            if (i < 0) {
                gj.u0();
                throw null;
            }
            String str2 = (String) obj;
            if ((i == 0 || i == size) && nb1.A0(str2)) {
                str2 = null;
            } else {
                int length2 = str2.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        i3 = -1;
                        break;
                    }
                    if (!oi1.G(str2.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                String substring = (i3 != -1 && vb1.q0(str2, i3, "|", false)) ? str2.substring("|".length() + i3) : null;
                if (substring != null) {
                    str2 = substring;
                }
            }
            if (str2 != null) {
                arrayList.add(str2);
            }
            i = i2;
        }
        StringBuilder sb = new StringBuilder(length);
        fj.K0(arrayList, sb, "\n", "", "", "...", null);
        return sb.toString();
    }
}
