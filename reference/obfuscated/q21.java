package defpackage;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class q21 {
    public final tc0 a;
    public final String b;
    public final hb0 c;
    public final s21 d;
    public final Map e;
    public zd f;

    public q21(tc0 tc0Var, String str, hb0 hb0Var, s21 s21Var, Map map) {
        tc0Var.getClass();
        str.getClass();
        this.a = tc0Var;
        this.b = str;
        this.c = hb0Var;
        this.d = s21Var;
        this.e = map;
    }

    public final p21 a() {
        p21 p21Var = new p21();
        p21Var.a = new LinkedHashMap();
        p21Var.b = this.a;
        p21Var.c = this.b;
        p21Var.e = this.d;
        Map map = this.e;
        p21Var.a = map.isEmpty() ? new LinkedHashMap() : new LinkedHashMap(map);
        p21Var.d = this.c.e();
        return p21Var;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Request{method=");
        sb.append(this.b);
        sb.append(", url=");
        sb.append(this.a);
        hb0 hb0Var = this.c;
        if (hb0Var.size() != 0) {
            sb.append(", headers=[");
            Iterator it = hb0Var.iterator();
            int i = 0;
            while (true) {
                b0 b0Var = (b0) it;
                if (!b0Var.hasNext()) {
                    sb.append(']');
                    break;
                }
                Object next = b0Var.next();
                int i2 = i + 1;
                if (i < 0) {
                    gj.u0();
                    throw null;
                }
                xv0 xv0Var = (xv0) next;
                String str = (String) xv0Var.p;
                String str2 = (String) xv0Var.q;
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(':');
                sb.append(str2);
                i = i2;
            }
        }
        Map map = this.e;
        if (!map.isEmpty()) {
            sb.append(", tags=");
            sb.append(map);
        }
        sb.append('}');
        return sb.toString();
    }
}
