package defpackage;

import java.util.ArrayList;
import java.util.NoSuchElementException;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonPrimitive;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class z implements ah0, zs, xk {
    public final ArrayList a = new ArrayList();
    public boolean b;
    public final rg0 c;
    public final String d;
    public final xg0 e;

    public z(rg0 rg0Var, String str) {
        this.c = rg0Var;
        this.d = str;
        this.e = rg0Var.a;
    }

    @Override // defpackage.zs
    public final int A(a71 a71Var) {
        a71Var.getClass();
        String str = (String) U();
        str.getClass();
        JsonElement F = F(str);
        String h = a71Var.h();
        if (F instanceof JsonPrimitive) {
            return xc.z(a71Var, this.c, ((JsonPrimitive) F).b(), "");
        }
        throw xc.c(-1, F.toString(), "Expected " + x11.a(JsonPrimitive.class).c() + ", but had " + x11.a(F.getClass()).c() + " as the serialized body of " + h + " at element: " + W(str));
    }

    @Override // defpackage.zs
    public boolean B() {
        return !(G() instanceof JsonNull);
    }

    @Override // defpackage.xk
    public final boolean C(a71 a71Var, int i) {
        a71Var.getClass();
        return H(S(a71Var, i));
    }

    @Override // defpackage.zs
    public final byte D() {
        return I(U());
    }

    @Override // defpackage.xk
    public final double E(a71 a71Var, int i) {
        a71Var.getClass();
        return K(S(a71Var, i));
    }

    public abstract JsonElement F(String str);

    public final JsonElement G() {
        JsonElement F;
        String str = (String) fj.P0(this.a);
        return (str == null || (F = F(str)) == null) ? T() : F;
    }

    public final boolean H(Object obj) {
        String str = (String) obj;
        str.getClass();
        JsonElement F = F(str);
        if (!(F instanceof JsonPrimitive)) {
            throw xc.c(-1, F.toString(), "Expected " + x11.a(JsonPrimitive.class).c() + ", but had " + x11.a(F.getClass()).c() + " as the serialized body of boolean at element: " + W(str));
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) F;
        try {
            ce0 ce0Var = eh0.a;
            Boolean b = lb1.b(jsonPrimitive.b());
            if (b != null) {
                return b.booleanValue();
            }
            X(jsonPrimitive, "boolean", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            X(jsonPrimitive, "boolean", str);
            throw null;
        }
    }

    public final byte I(Object obj) {
        String str = (String) obj;
        str.getClass();
        JsonElement F = F(str);
        if (!(F instanceof JsonPrimitive)) {
            throw xc.c(-1, F.toString(), "Expected " + x11.a(JsonPrimitive.class).c() + ", but had " + x11.a(F.getClass()).c() + " as the serialized body of byte at element: " + W(str));
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) F;
        try {
            long m = eh0.m(jsonPrimitive);
            Byte valueOf = (-128 > m || m > 127) ? null : Byte.valueOf((byte) m);
            if (valueOf != null) {
                return valueOf.byteValue();
            }
            X(jsonPrimitive, "byte", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            X(jsonPrimitive, "byte", str);
            throw null;
        }
    }

    public final char J(Object obj) {
        String str = (String) obj;
        str.getClass();
        JsonElement F = F(str);
        if (!(F instanceof JsonPrimitive)) {
            throw xc.c(-1, F.toString(), "Expected " + x11.a(JsonPrimitive.class).c() + ", but had " + x11.a(F.getClass()).c() + " as the serialized body of char at element: " + W(str));
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) F;
        try {
            String b = jsonPrimitive.b();
            b.getClass();
            int length = b.length();
            if (length == 0) {
                throw new NoSuchElementException("Char sequence is empty.");
            }
            if (length == 1) {
                return b.charAt(0);
            }
            throw new IllegalArgumentException("Char sequence has more than one element.");
        } catch (IllegalArgumentException unused) {
            X(jsonPrimitive, "char", str);
            throw null;
        }
    }

    public final double K(Object obj) {
        String str = (String) obj;
        str.getClass();
        JsonElement F = F(str);
        if (!(F instanceof JsonPrimitive)) {
            throw xc.c(-1, F.toString(), "Expected " + x11.a(JsonPrimitive.class).c() + ", but had " + x11.a(F.getClass()).c() + " as the serialized body of double at element: " + W(str));
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) F;
        try {
            ce0 ce0Var = eh0.a;
            double parseDouble = Double.parseDouble(jsonPrimitive.b());
            xg0 xg0Var = this.c.a;
            if (Math.abs(parseDouble) <= Double.MAX_VALUE) {
                return parseDouble;
            }
            Double valueOf = Double.valueOf(parseDouble);
            String obj2 = G().toString();
            obj2.getClass();
            throw xc.d(-1, xc.j0(valueOf, str, obj2));
        } catch (IllegalArgumentException unused) {
            X(jsonPrimitive, "double", str);
            throw null;
        }
    }

    public final float L(Object obj) {
        String str = (String) obj;
        str.getClass();
        JsonElement F = F(str);
        if (!(F instanceof JsonPrimitive)) {
            throw xc.c(-1, F.toString(), "Expected " + x11.a(JsonPrimitive.class).c() + ", but had " + x11.a(F.getClass()).c() + " as the serialized body of float at element: " + W(str));
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) F;
        try {
            ce0 ce0Var = eh0.a;
            float parseFloat = Float.parseFloat(jsonPrimitive.b());
            xg0 xg0Var = this.c.a;
            if (Math.abs(parseFloat) <= Float.MAX_VALUE) {
                return parseFloat;
            }
            Float valueOf = Float.valueOf(parseFloat);
            String obj2 = G().toString();
            obj2.getClass();
            throw xc.d(-1, xc.j0(valueOf, str, obj2));
        } catch (IllegalArgumentException unused) {
            X(jsonPrimitive, "float", str);
            throw null;
        }
    }

    public final zs M(Object obj, a71 a71Var) {
        String str = (String) obj;
        str.getClass();
        a71Var.getClass();
        if (!kb1.a(a71Var)) {
            this.a.add(str);
            return this;
        }
        JsonElement F = F(str);
        String h = a71Var.h();
        if (F instanceof JsonPrimitive) {
            String b = ((JsonPrimitive) F).b();
            rg0 rg0Var = this.c;
            rg0Var.getClass();
            b.getClass();
            return new bh0(new mh(b), rg0Var);
        }
        throw xc.c(-1, F.toString(), "Expected " + x11.a(JsonPrimitive.class).c() + ", but had " + x11.a(F.getClass()).c() + " as the serialized body of " + h + " at element: " + W(str));
    }

    public final int N(Object obj) {
        String str = (String) obj;
        str.getClass();
        JsonElement F = F(str);
        if (!(F instanceof JsonPrimitive)) {
            throw xc.c(-1, F.toString(), "Expected " + x11.a(JsonPrimitive.class).c() + ", but had " + x11.a(F.getClass()).c() + " as the serialized body of int at element: " + W(str));
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) F;
        try {
            long m = eh0.m(jsonPrimitive);
            Integer valueOf = (-2147483648L > m || m > 2147483647L) ? null : Integer.valueOf((int) m);
            if (valueOf != null) {
                return valueOf.intValue();
            }
            X(jsonPrimitive, "int", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            X(jsonPrimitive, "int", str);
            throw null;
        }
    }

    public final long O(Object obj) {
        String str = (String) obj;
        str.getClass();
        JsonElement F = F(str);
        if (F instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) F;
            try {
                return eh0.m(jsonPrimitive);
            } catch (IllegalArgumentException unused) {
                this.X(jsonPrimitive, "long", str);
                throw null;
            }
        }
        throw xc.c(-1, F.toString(), "Expected " + x11.a(JsonPrimitive.class).c() + ", but had " + x11.a(F.getClass()).c() + " as the serialized body of long at element: " + W(str));
    }

    public final short P(Object obj) {
        String str = (String) obj;
        str.getClass();
        JsonElement F = F(str);
        if (!(F instanceof JsonPrimitive)) {
            throw xc.c(-1, F.toString(), "Expected " + x11.a(JsonPrimitive.class).c() + ", but had " + x11.a(F.getClass()).c() + " as the serialized body of short at element: " + W(str));
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) F;
        try {
            long m = eh0.m(jsonPrimitive);
            Short valueOf = (-32768 > m || m > 32767) ? null : Short.valueOf((short) m);
            if (valueOf != null) {
                return valueOf.shortValue();
            }
            X(jsonPrimitive, "short", str);
            throw null;
        } catch (IllegalArgumentException unused) {
            X(jsonPrimitive, "short", str);
            throw null;
        }
    }

    public final String Q(Object obj) {
        String str = (String) obj;
        str.getClass();
        JsonElement F = F(str);
        if (!(F instanceof JsonPrimitive)) {
            throw xc.c(-1, F.toString(), "Expected " + x11.a(JsonPrimitive.class).c() + ", but had " + x11.a(F.getClass()).c() + " as the serialized body of string at element: " + W(str));
        }
        JsonPrimitive jsonPrimitive = (JsonPrimitive) F;
        if (!(jsonPrimitive instanceof oh0)) {
            StringBuilder v = fo.v("Expected string value for a non-null key '", str, "', got null literal instead at element: ");
            v.append(W(str));
            throw xc.c(-1, G().toString(), v.toString());
        }
        oh0 oh0Var = (oh0) jsonPrimitive;
        if (oh0Var.p || this.c.a.c) {
            return oh0Var.r;
        }
        StringBuilder v2 = fo.v("String literal for key '", str, "' should be quoted at element: ");
        v2.append(W(str));
        v2.append(".\nUse 'isLenient = true' in 'Json {}' builder to accept non-compliant JSON.");
        throw xc.c(-1, G().toString(), v2.toString());
    }

    public String R(a71 a71Var, int i) {
        a71Var.getClass();
        return a71Var.e(i);
    }

    public final String S(a71 a71Var, int i) {
        a71Var.getClass();
        String R = R(a71Var, i);
        R.getClass();
        return R;
    }

    public abstract JsonElement T();

    public final Object U() {
        ArrayList arrayList = this.a;
        arrayList.getClass();
        Object remove = arrayList.remove(arrayList.size() - 1);
        this.b = true;
        return remove;
    }

    public final String V() {
        ArrayList arrayList = this.a;
        return arrayList.isEmpty() ? "$" : fj.M0(arrayList, ".", "$.", null, null, 60);
    }

    public final String W(String str) {
        str.getClass();
        return V() + '.' + str;
    }

    public final void X(JsonPrimitive jsonPrimitive, String str, String str2) {
        throw xc.c(-1, G().toString(), "Failed to parse literal '" + jsonPrimitive + "' as " + (vb1.r0(str, "i", false) ? "an " : "a ").concat(str) + " value at element: " + W(str2));
    }

    public void a(a71 a71Var) {
        a71Var.getClass();
    }

    @Override // defpackage.zs
    public xk b(a71 a71Var) {
        a71Var.getClass();
        JsonElement G = G();
        zu0 kind = a71Var.getKind();
        boolean J = ef0.J(kind, xb1.t);
        rg0 rg0Var = this.c;
        if (J || (kind instanceof sw0)) {
            String h = a71Var.h();
            if (G instanceof JsonArray) {
                return new ci0(rg0Var, (JsonArray) G);
            }
            throw xc.c(-1, G.toString(), "Expected " + x11.a(JsonArray.class).c() + ", but had " + x11.a(G.getClass()).c() + " as the serialized body of " + h + " at element: " + V());
        }
        if (!ef0.J(kind, xb1.u)) {
            String h2 = a71Var.h();
            if (G instanceof JsonObject) {
                return new bi0(rg0Var, (JsonObject) G, this.d, 8);
            }
            throw xc.c(-1, G.toString(), "Expected " + x11.a(JsonObject.class).c() + ", but had " + x11.a(G.getClass()).c() + " as the serialized body of " + h2 + " at element: " + V());
        }
        a71 Q = ef0.Q(a71Var.g(0), rg0Var.b);
        zu0 kind2 = Q.getKind();
        if (!(kind2 instanceof sx0) && !ef0.J(kind2, f71.s)) {
            throw xc.b(Q);
        }
        String h3 = a71Var.h();
        if (G instanceof JsonObject) {
            return new di0(rg0Var, (JsonObject) G);
        }
        throw xc.c(-1, G.toString(), "Expected " + x11.a(JsonObject.class).c() + ", but had " + x11.a(G.getClass()).c() + " as the serialized body of " + h3 + " at element: " + V());
    }

    @Override // defpackage.xk
    public final p21 c() {
        return this.c.b;
    }

    @Override // defpackage.ah0
    public final rg0 d() {
        return this.c;
    }

    @Override // defpackage.xk
    public final zs e(qx0 qx0Var, int i) {
        qx0Var.getClass();
        return M(S(qx0Var, i), qx0Var.g(i));
    }

    @Override // defpackage.xk
    public final char f(qx0 qx0Var, int i) {
        qx0Var.getClass();
        return J(S(qx0Var, i));
    }

    @Override // defpackage.ah0
    public final JsonElement g() {
        return G();
    }

    @Override // defpackage.xk
    public final byte h(qx0 qx0Var, int i) {
        qx0Var.getClass();
        return I(S(qx0Var, i));
    }

    @Override // defpackage.xk
    public final String i(a71 a71Var, int i) {
        a71Var.getClass();
        return Q(S(a71Var, i));
    }

    @Override // defpackage.zs
    public final int j() {
        return N(U());
    }

    @Override // defpackage.zs
    public final zs k(a71 a71Var) {
        a71Var.getClass();
        if (fj.P0(this.a) != null) {
            return M(U(), a71Var);
        }
        return new yh0(this.c, T(), this.d).k(a71Var);
    }

    @Override // defpackage.xk
    public final int l(a71 a71Var, int i) {
        a71Var.getClass();
        return N(S(a71Var, i));
    }

    @Override // defpackage.zs
    public final long m() {
        return O(U());
    }

    @Override // defpackage.xk
    public final Object n(a71 a71Var, int i, vi0 vi0Var, Object obj) {
        a71Var.getClass();
        vi0Var.getClass();
        this.a.add(S(a71Var, i));
        Object s = (vi0Var.getDescriptor().b() || B()) ? s(vi0Var) : null;
        if (!this.b) {
            U();
        }
        this.b = false;
        return s;
    }

    @Override // defpackage.zs
    public final short o() {
        return P(U());
    }

    @Override // defpackage.zs
    public final float p() {
        return L(U());
    }

    @Override // defpackage.xk
    public final long q(a71 a71Var, int i) {
        a71Var.getClass();
        return O(S(a71Var, i));
    }

    @Override // defpackage.zs
    public final double r() {
        return K(U());
    }

    @Override // defpackage.zs
    public final Object s(vi0 vi0Var) {
        vi0Var.getClass();
        if (!(vi0Var instanceof j0)) {
            return vi0Var.deserialize(this);
        }
        rg0 rg0Var = this.c;
        xg0 xg0Var = rg0Var.a;
        j0 j0Var = (j0) vi0Var;
        String D = vs.D(rg0Var, j0Var.getDescriptor());
        JsonElement G = G();
        String h = j0Var.getDescriptor().h();
        if (!(G instanceof JsonObject)) {
            throw xc.c(-1, G.toString(), "Expected " + x11.a(JsonObject.class).c() + ", but had " + x11.a(G.getClass()).c() + " as the serialized body of " + h + " at element: " + V());
        }
        JsonObject jsonObject = (JsonObject) G;
        JsonElement jsonElement = (JsonElement) jsonObject.get(D);
        String str = null;
        if (jsonElement != null) {
            JsonPrimitive j = eh0.j(jsonElement);
            if (!(j instanceof JsonNull)) {
                str = j.b();
            }
        }
        try {
            return sc.T(rg0Var, D, jsonObject, ef0.h0((j0) vi0Var, this, str));
        } catch (h71 e) {
            String message = e.getMessage();
            message.getClass();
            throw xc.c(-1, jsonObject.toString(), message);
        }
    }

    @Override // defpackage.zs
    public final boolean t() {
        return H(U());
    }

    @Override // defpackage.zs
    public final char u() {
        return J(U());
    }

    @Override // defpackage.xk
    public final float v(a71 a71Var, int i) {
        a71Var.getClass();
        return L(S(a71Var, i));
    }

    @Override // defpackage.xk
    public final short x(qx0 qx0Var, int i) {
        qx0Var.getClass();
        return P(S(qx0Var, i));
    }

    @Override // defpackage.xk
    public final Object y(a71 a71Var, int i, vi0 vi0Var, Object obj) {
        a71Var.getClass();
        vi0Var.getClass();
        this.a.add(S(a71Var, i));
        vi0Var.getClass();
        Object s = s(vi0Var);
        if (!this.b) {
            U();
        }
        this.b = false;
        return s;
    }

    @Override // defpackage.zs
    public final String z() {
        return Q(U());
    }
}
