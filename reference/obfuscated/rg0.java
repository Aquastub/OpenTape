package defpackage;

import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class rg0 {
    public static final qg0 d = new qg0(new xg0(false, false, false, true, "    ", false, HandleInvocationsFromAdViewer.KEY_AD_TYPE, true, null, ei.q), l71.a);
    public final xg0 a;
    public final p21 b;
    public final io1 c = new io1(23);

    public rg0(xg0 xg0Var, p21 p21Var) {
        this.a = xg0Var;
        this.b = p21Var;
    }

    public final Object a(vi0 vi0Var, JsonElement jsonElement) {
        zs yh0Var;
        vi0Var.getClass();
        jsonElement.getClass();
        String str = null;
        if (jsonElement instanceof JsonObject) {
            yh0Var = new bi0(this, (JsonObject) jsonElement, str, 12);
        } else if (jsonElement instanceof JsonArray) {
            yh0Var = new ci0(this, (JsonArray) jsonElement);
        } else {
            if (!(jsonElement instanceof oh0) && !jsonElement.equals(JsonNull.INSTANCE)) {
                te0.b();
                return null;
            }
            yh0Var = new yh0(this, (JsonPrimitive) jsonElement, null);
        }
        return yh0Var.s(vi0Var);
    }

    public final Object b(vi0 vi0Var, String str) {
        vi0Var.getClass();
        str.getClass();
        mh mhVar = new mh(str);
        Object s = new ib1(this, gs1.r, mhVar, vi0Var.getDescriptor(), null).s(vi0Var);
        if (mhVar.g() == 10) {
            return s;
        }
        mh.q(mhVar, "Expected EOF after parsing, but had " + str.charAt(mhVar.b - 1) + " instead", 0, null, 6);
        throw null;
    }

    public final JsonElement c(vi0 vi0Var, Object obj) {
        vi0Var.getClass();
        w11 w11Var = new w11();
        new zh0(this, new rw0(w11Var, 10), 1).u(vi0Var, obj);
        Object obj2 = w11Var.p;
        if (obj2 != null) {
            return (JsonElement) obj2;
        }
        ef0.J0("result");
        throw null;
    }

    public final String d(vi0 vi0Var, Object obj) {
        char[] cArr;
        vi0Var.getClass();
        lw0 lw0Var = new lw0(3);
        ch chVar = ch.c;
        synchronized (chVar) {
            aa aaVar = chVar.a;
            cArr = null;
            char[] cArr2 = (char[]) (aaVar.isEmpty() ? null : aaVar.removeLast());
            if (cArr2 != null) {
                chVar.b -= cArr2.length;
                cArr = cArr2;
            }
        }
        if (cArr == null) {
            cArr = new char[128];
        }
        lw0Var.c = cArr;
        try {
            new jb1(new uk(lw0Var), this, gs1.r, new jh0[gs1.w.b()]).u(vi0Var, obj);
            return lw0Var.toString();
        } finally {
            lw0Var.f();
        }
    }
}
