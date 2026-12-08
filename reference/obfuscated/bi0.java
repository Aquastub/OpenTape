package defpackage;

import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class bi0 extends z {
    public final JsonObject f;
    public final a71 g;
    public int h;
    public boolean i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bi0(rg0 rg0Var, JsonObject jsonObject, String str, a71 a71Var) {
        super(rg0Var, str);
        rg0Var.getClass();
        jsonObject.getClass();
        this.f = jsonObject;
        this.g = a71Var;
    }

    @Override // defpackage.z, defpackage.zs
    public final boolean B() {
        return !this.i && super.B();
    }

    @Override // defpackage.z
    public JsonElement F(String str) {
        str.getClass();
        return (JsonElement) zn0.K(str, T());
    }

    @Override // defpackage.z
    public String R(a71 a71Var, int i) {
        Object obj;
        a71Var.getClass();
        rg0 rg0Var = this.c;
        po K = xc.K(rg0Var, a71Var);
        String e = a71Var.e(i);
        if (K != null || (this.e.h && !T().p.keySet().contains(e))) {
            Map r = xc.r(rg0Var, a71Var);
            Iterator it = T().p.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj = null;
                    break;
                }
                obj = it.next();
                Integer num = (Integer) r.get((String) obj);
                if (num != null && num.intValue() == i) {
                    break;
                }
            }
            String str = (String) obj;
            if (str != null) {
                return str;
            }
            String r2 = K != null ? K.r(a71Var, e) : null;
            if (r2 != null) {
                return r2;
            }
        }
        return e;
    }

    @Override // defpackage.z
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public JsonObject T() {
        return this.f;
    }

    public final boolean Z(a71 a71Var, int i) {
        boolean z = (this.c.a.d || a71Var.i(i) || !a71Var.g(i).b()) ? false : true;
        this.i = z;
        return z;
    }

    @Override // defpackage.z, defpackage.xk
    public void a(a71 a71Var) {
        Set c0;
        a71Var.getClass();
        rg0 rg0Var = this.c;
        if (xc.D(rg0Var, a71Var) || (a71Var.getKind() instanceof sw0)) {
            return;
        }
        po K = xc.K(rg0Var, a71Var);
        if (K == null && !this.e.h) {
            c0 = us1.j(a71Var);
        } else if (K != null) {
            c0 = xc.r(rg0Var, a71Var).keySet();
        } else {
            Set j = us1.j(a71Var);
            io1 io1Var = rg0Var.c;
            po poVar = xc.d;
            io1Var.getClass();
            Map map = (Map) ((ConcurrentHashMap) io1Var.q).get(a71Var);
            Object obj = map != null ? map.get(poVar) : null;
            if (obj == null) {
                obj = null;
            }
            Map map2 = (Map) obj;
            Set keySet = map2 != null ? map2.keySet() : null;
            if (keySet == null) {
                keySet = az.p;
            }
            c0 = e81.c0(j, keySet);
        }
        for (String str : T().p.keySet()) {
            if (!c0.contains(str) && !ef0.J(str, this.d)) {
                StringBuilder v = fo.v("Encountered an unknown key '", str, "' at element: ");
                v.append(V());
                v.append("\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder or '@JsonIgnoreUnknownKeys' annotation to ignore unknown keys.\nJSON input: ");
                v.append((Object) xc.J(T().toString(), -1));
                throw xc.d(-1, v.toString());
            }
        }
    }

    @Override // defpackage.z, defpackage.zs
    public final xk b(a71 a71Var) {
        a71Var.getClass();
        a71 a71Var2 = this.g;
        if (a71Var != a71Var2) {
            return super.b(a71Var);
        }
        JsonElement G = G();
        String h = a71Var2.h();
        if (G instanceof JsonObject) {
            return new bi0(this.c, (JsonObject) G, this.d, a71Var2);
        }
        throw xc.c(-1, G.toString(), "Expected " + x11.a(JsonObject.class).c() + ", but had " + x11.a(G.getClass()).c() + " as the serialized body of " + h + " at element: " + V());
    }

    @Override // defpackage.xk
    public int w(a71 a71Var) {
        a71Var.getClass();
        while (this.h < a71Var.d()) {
            int i = this.h;
            this.h = i + 1;
            String S = S(a71Var, i);
            int i2 = this.h - 1;
            this.i = false;
            if (T().containsKey(S) || Z(a71Var, i2)) {
                if (this.e.f) {
                    boolean i3 = a71Var.i(i2);
                    a71 g = a71Var.g(i2);
                    if (!i3 || g.b() || !(((JsonElement) T().get(S)) instanceof JsonNull)) {
                        if (ef0.J(g.getKind(), f71.s) && (!g.b() || !(((JsonElement) T().get(S)) instanceof JsonNull))) {
                            JsonElement jsonElement = (JsonElement) T().get(S);
                            String str = null;
                            JsonPrimitive jsonPrimitive = jsonElement instanceof JsonPrimitive ? (JsonPrimitive) jsonElement : null;
                            if (jsonPrimitive != null) {
                                ce0 ce0Var = eh0.a;
                                if (!(jsonPrimitive instanceof JsonNull)) {
                                    str = jsonPrimitive.b();
                                }
                            }
                            if (str != null) {
                                rg0 rg0Var = this.c;
                                int y = xc.y(g, rg0Var, str);
                                boolean z = !rg0Var.a.d && g.b();
                                if (y == -3 && ((i3 || z) && !Z(a71Var, i2))) {
                                }
                            }
                        }
                    }
                }
                return i2;
            }
        }
        return -1;
    }

    public /* synthetic */ bi0(rg0 rg0Var, JsonObject jsonObject, String str, int i) {
        this(rg0Var, jsonObject, (i & 4) != 0 ? null : str, (a71) null);
    }
}
