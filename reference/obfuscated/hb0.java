package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TreeMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class hb0 implements Iterable, mi0 {
    public final String[] p;

    public hb0(String[] strArr) {
        this.p = strArr;
    }

    public final String b(String str) {
        str.getClass();
        String[] strArr = this.p;
        int length = strArr.length - 2;
        int B = xc.B(length, 0, -2);
        if (B > length) {
            return null;
        }
        while (!vb1.n0(str, strArr[length], true)) {
            if (length == B) {
                return null;
            }
            length -= 2;
        }
        return strArr[length + 1];
    }

    public final String d(int i) {
        return this.p[i * 2];
    }

    public final u70 e() {
        u70 u70Var = new u70(1);
        lj.z0((ArrayList) u70Var.q, this.p);
        return u70Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof hb0) {
            return Arrays.equals(this.p, ((hb0) obj).p);
        }
        return false;
    }

    public final TreeMap f() {
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        comparator.getClass();
        TreeMap treeMap = new TreeMap(comparator);
        int size = size();
        for (int i = 0; i < size; i++) {
            String d = d(i);
            Locale locale = Locale.US;
            locale.getClass();
            String lowerCase = d.toLowerCase(locale);
            lowerCase.getClass();
            List list = (List) treeMap.get(lowerCase);
            if (list == null) {
                list = new ArrayList(2);
                treeMap.put(lowerCase, list);
            }
            list.add(g(i));
        }
        return treeMap;
    }

    public final String g(int i) {
        return this.p[(i * 2) + 1];
    }

    public final int hashCode() {
        return Arrays.hashCode(this.p);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int size = size();
        xv0[] xv0VarArr = new xv0[size];
        for (int i = 0; i < size; i++) {
            xv0VarArr[i] = new xv0(d(i), g(i));
        }
        return new b0(xv0VarArr);
    }

    public final int size() {
        return this.p.length / 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i = 0; i < size; i++) {
            String d = d(i);
            String g = g(i);
            sb.append(d);
            sb.append(": ");
            if (cl1.p(d)) {
                g = "██";
            }
            sb.append(g);
            sb.append("\n");
        }
        return sb.toString();
    }
}
