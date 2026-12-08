package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class dn1 {
    public final LinkedHashMap a = new LinkedHashMap();

    public final void a() {
        LinkedHashMap linkedHashMap = this.a;
        Map U = zn0.U(linkedHashMap);
        linkedHashMap.clear();
        Iterator it = U.values().iterator();
        while (it.hasNext()) {
            ((xm1) it.next()).clear$lifecycle_viewmodel();
        }
    }

    public final String toString() {
        String c = x11.a(dn1.class).c();
        if (c == null) {
            c = "ViewModelStore";
        }
        int hashCode = hashCode();
        oi1.p(16);
        String num = Integer.toString(hashCode, 16);
        num.getClass();
        return c + "@" + num + "(keys=" + fj.c1(this.a.keySet()) + ")";
    }
}
