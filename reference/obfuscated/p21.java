package defpackage;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class p21 {
    public Map a;
    public Object b;
    public Object c;
    public Object d;
    public Object e;

    public p21(Map map) {
        map.getClass();
        this.a = new LinkedHashMap(map);
        this.b = new LinkedHashMap();
        this.c = new LinkedHashMap();
        this.d = new LinkedHashMap();
        this.e = new i60(this, 3);
    }

    public static vi0 b(p21 p21Var, ji0 ji0Var) {
        qn qnVar = (qn) ((Map) p21Var.b).get(ji0Var);
        vi0 a = qnVar != null ? qnVar.a(xy.p) : null;
        if (a instanceof vi0) {
            return a;
        }
        return null;
    }

    public q21 a() {
        Map unmodifiableMap;
        tc0 tc0Var = (tc0) this.b;
        if (tc0Var == null) {
            t0.o("url == null");
            return null;
        }
        String str = (String) this.c;
        hb0 i = ((u70) this.d).i();
        s21 s21Var = (s21) this.e;
        LinkedHashMap linkedHashMap = (LinkedHashMap) this.a;
        byte[] bArr = cl1.a;
        linkedHashMap.getClass();
        if (linkedHashMap.isEmpty()) {
            unmodifiableMap = yy.p;
        } else {
            unmodifiableMap = Collections.unmodifiableMap(new LinkedHashMap(linkedHashMap));
            unmodifiableMap.getClass();
        }
        return new q21(tc0Var, str, i, s21Var, unmodifiableMap);
    }

    public void c(String str, String str2) {
        str2.getClass();
        u70 u70Var = (u70) this.d;
        u70Var.getClass();
        kr1.i(str);
        kr1.l(str2, str);
        u70Var.m(str);
        u70Var.h(str, str2);
    }

    public void d(String str, s21 s21Var) {
        str.getClass();
        if (str.length() <= 0) {
            t0.k("method.isEmpty() == true");
            return;
        }
        if (s21Var == null) {
            if (str.equals("POST") || str.equals("PUT") || str.equals("PATCH") || str.equals("PROPPATCH") || str.equals("REPORT")) {
                t0.h(ev.p("method ", str, " must have a request body."));
                return;
            }
        } else if (!xc.O(str)) {
            t0.h(ev.p("method ", str, " must not have a request body."));
            return;
        }
        this.c = str;
        this.e = s21Var;
    }

    public void e(Object obj, String str) {
        str.getClass();
        ((LinkedHashMap) this.a).put(str, obj);
        vr0 vr0Var = (vr0) ((LinkedHashMap) this.c).get(str);
        if (vr0Var != null) {
            ((cb1) vr0Var).h(obj);
        }
        vr0 vr0Var2 = (vr0) ((LinkedHashMap) this.d).get(str);
        if (vr0Var2 != null) {
            ((cb1) vr0Var2).h(obj);
        }
    }

    public void f(String str) {
        if (vb1.r0(str, "ws:", true)) {
            str = "http:".concat(str.substring(3));
        } else if (vb1.r0(str, "wss:", true)) {
            str = "https:".concat(str.substring(4));
        }
        dz dzVar = new dz(1);
        dzVar.c(null, str);
        this.b = dzVar.a();
    }

    public p21(Map map, Map map2, Map map3, Map map4, Map map5, boolean z) {
        map.getClass();
        map2.getClass();
        map3.getClass();
        map4.getClass();
        map5.getClass();
        this.b = map;
        this.c = map2;
        this.d = map3;
        this.e = map4;
        this.a = map5;
    }

    public p21() {
        this.a = new LinkedHashMap();
        this.c = "GET";
        this.d = new u70(1);
    }
}
