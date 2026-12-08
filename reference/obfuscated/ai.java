package defpackage;

import java.util.HashMap;
import java.util.Locale;
import java.util.concurrent.ConcurrentHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class ai implements Comparable {
    static {
        new ConcurrentHashMap();
        new ConcurrentHashMap();
        try {
            Locale.class.getMethod("getUnicodeLocaleType", String.class);
        } catch (Throwable unused) {
        }
    }

    public static ai d(te1 te1Var) {
        us1.Q(te1Var, "temporal");
        ai aiVar = (ai) te1Var.u(fu1.e);
        return aiVar != null ? aiVar : nf0.p;
    }

    public static void e(HashMap hashMap, vh vhVar, long j) {
        Long l = (Long) hashMap.get(vhVar);
        if (l == null || l.longValue() == j) {
            hashMap.put(vhVar, Long.valueOf(j));
            return;
        }
        throw new wr("Invalid state, field: " + vhVar + " " + l + " conflicts with " + vhVar + " " + j);
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        ((ai) obj).getClass();
        return 0;
    }

    public final boolean equals(Object obj) {
        return this == obj || (obj instanceof ai);
    }

    public final int hashCode() {
        return getClass().hashCode() ^ 72805;
    }

    public final String toString() {
        return "ISO";
    }
}
