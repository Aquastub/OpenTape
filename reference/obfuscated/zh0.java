package defpackage;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import kotlinx.serialization.json.JsonArray;
import kotlinx.serialization.json.JsonElement;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class zh0 implements jh0, bz, yk {
    public final ArrayList a;
    public final rg0 b;
    public final o80 c;
    public final xg0 d;
    public String e;
    public String f;
    public final /* synthetic */ int g;
    public Object h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public zh0(rg0 rg0Var, o80 o80Var, int i) {
        this(rg0Var, o80Var, (char) 0);
        this.g = i;
        rg0Var.getClass();
        o80Var.getClass();
        switch (i) {
            case 1:
                this(rg0Var, o80Var, (char) 0);
                this.h = new LinkedHashMap();
                break;
            case 2:
                this(rg0Var, o80Var, (char) 0);
                this.h = new ArrayList();
                break;
            default:
                this.a.add("primitive");
                break;
        }
    }

    @Override // defpackage.jh0
    public final void A(JsonElement jsonElement) {
        if (this.e == null || (jsonElement instanceof JsonObject)) {
            u(hh0.a, jsonElement);
        } else {
            vs.l0(this.f, jsonElement);
            throw null;
        }
    }

    @Override // defpackage.yk
    public final void B(qx0 qx0Var, int i, char c) {
        qx0Var.getClass();
        M(K(qx0Var, i), eh0.c(String.valueOf(c)));
    }

    @Override // defpackage.bz
    public final void C(int i) {
        String str = (String) L();
        str.getClass();
        M(str, eh0.b(Integer.valueOf(i)));
    }

    @Override // defpackage.bz
    public final void D(String str) {
        str.getClass();
        String str2 = (String) L();
        str2.getClass();
        M(str2, eh0.c(str));
    }

    @Override // defpackage.yk
    public final void E(a71 a71Var, int i, float f) {
        a71Var.getClass();
        H(K(a71Var, i), f);
    }

    public final void F(a71 a71Var, int i, vi0 vi0Var, Object obj) {
        a71Var.getClass();
        vi0Var.getClass();
        this.a.add(K(a71Var, i));
        if (vi0Var.getDescriptor().b()) {
            u(vi0Var, obj);
        } else if (obj == null) {
            t();
        } else {
            u(vi0Var, obj);
        }
    }

    public final void G(Object obj, double d) {
        String str = (String) obj;
        str.getClass();
        M(str, eh0.b(Double.valueOf(d)));
        this.d.getClass();
        if (Math.abs(d) <= Double.MAX_VALUE) {
            return;
        }
        Double valueOf = Double.valueOf(d);
        String obj2 = J().toString();
        obj2.getClass();
        throw new kh0(xc.j0(valueOf, str, obj2));
    }

    public final void H(Object obj, float f) {
        String str = (String) obj;
        str.getClass();
        M(str, eh0.b(Float.valueOf(f)));
        this.d.getClass();
        if (Math.abs(f) <= Float.MAX_VALUE) {
            return;
        }
        Float valueOf = Float.valueOf(f);
        String obj2 = J().toString();
        obj2.getClass();
        throw new kh0(xc.j0(valueOf, str, obj2));
    }

    public final bz I(Object obj, a71 a71Var) {
        String str = (String) obj;
        str.getClass();
        a71Var.getClass();
        if (kb1.a(a71Var)) {
            return new a0(this, str);
        }
        if (a71Var.isInline() && a71Var.equals(eh0.a)) {
            return new a0(this, str, a71Var);
        }
        this.a.add(str);
        return this;
    }

    public JsonElement J() {
        switch (this.g) {
            case 0:
                JsonElement jsonElement = (JsonElement) this.h;
                if (jsonElement != null) {
                    return jsonElement;
                }
                t0.k("Primitive element has not been recorded. Is call to .encodeXxx is missing in serializer?");
                return null;
            case 1:
                return new JsonObject((LinkedHashMap) this.h);
            default:
                return new JsonArray((ArrayList) this.h);
        }
    }

    public final String K(a71 a71Var, int i) {
        String valueOf;
        a71Var.getClass();
        int i2 = this.g;
        a71Var.getClass();
        switch (i2) {
            case 2:
                valueOf = String.valueOf(i);
                break;
            default:
                valueOf = xc.x(a71Var, this.b, i);
                break;
        }
        valueOf.getClass();
        return valueOf;
    }

    public final Object L() {
        ArrayList arrayList = this.a;
        if (!arrayList.isEmpty()) {
            return arrayList.remove(arrayList.size() - 1);
        }
        t0.p("No tag in stack for requested element");
        return null;
    }

    public void M(String str, JsonElement jsonElement) {
        int i = this.g;
        str.getClass();
        jsonElement.getClass();
        switch (i) {
            case 0:
                if (str != "primitive") {
                    t0.k("This output can only consume primitives with 'primitive' tag");
                    break;
                } else if (((JsonElement) this.h) != null) {
                    t0.k("Primitive element was already recorded. Does call to .encodeXxx happen more than once?");
                    break;
                } else {
                    this.h = jsonElement;
                    this.c.invoke(jsonElement);
                    break;
                }
            case 1:
                ((LinkedHashMap) this.h).put(str, jsonElement);
                break;
            default:
                ((ArrayList) this.h).add(Integer.parseInt(str), jsonElement);
                break;
        }
    }

    @Override // defpackage.yk
    public final void a(a71 a71Var) {
        a71Var.getClass();
        if (!this.a.isEmpty()) {
            L();
        }
        this.c.invoke(J());
    }

    @Override // defpackage.bz
    public final yk b(a71 a71Var) {
        zh0 zh0Var;
        a71Var.getClass();
        o80 cVar = fj.P0(this.a) == null ? this.c : new c(this, 2);
        zu0 kind = a71Var.getKind();
        boolean J = ef0.J(kind, xb1.t);
        rg0 rg0Var = this.b;
        if (J || (kind instanceof sw0)) {
            zh0Var = new zh0(rg0Var, cVar, 2);
        } else if (ef0.J(kind, xb1.u)) {
            a71 Q = ef0.Q(a71Var.g(0), rg0Var.b);
            zu0 kind2 = Q.getKind();
            if (!(kind2 instanceof sx0) && !ef0.J(kind2, f71.s)) {
                throw xc.b(Q);
            }
            cVar.getClass();
            ei0 ei0Var = new ei0(rg0Var, cVar, 1);
            ei0Var.j = true;
            zh0Var = ei0Var;
        } else {
            zh0Var = new zh0(rg0Var, cVar, 1);
        }
        String str = this.e;
        if (str != null) {
            if (zh0Var instanceof ei0) {
                ei0 ei0Var2 = (ei0) zh0Var;
                ei0Var2.M("key", eh0.c(str));
                String str2 = this.f;
                if (str2 == null) {
                    str2 = a71Var.h();
                }
                ei0Var2.M("value", eh0.c(str2));
            } else {
                String str3 = this.f;
                if (str3 == null) {
                    str3 = a71Var.h();
                }
                zh0Var.M(str, eh0.c(str3));
            }
            this.e = null;
            this.f = null;
        }
        return zh0Var;
    }

    @Override // defpackage.bz
    public final p21 c() {
        return this.b.b;
    }

    @Override // defpackage.jh0
    public final rg0 d() {
        return this.b;
    }

    @Override // defpackage.yk
    public final boolean e(a71 a71Var) {
        a71Var.getClass();
        return this.d.a;
    }

    @Override // defpackage.bz
    public final void f(double d) {
        G(L(), d);
    }

    @Override // defpackage.yk
    public final void g(a71 a71Var, int i, long j) {
        a71Var.getClass();
        M(K(a71Var, i), eh0.b(Long.valueOf(j)));
    }

    @Override // defpackage.bz
    public final void h(byte b) {
        String str = (String) L();
        str.getClass();
        M(str, eh0.b(Byte.valueOf(b)));
    }

    @Override // defpackage.bz
    public final bz i(a71 a71Var) {
        a71Var.getClass();
        if (fj.P0(this.a) == null) {
            return new zh0(this.b, this.c, 0).i(a71Var);
        }
        if (this.e != null) {
            this.f = a71Var.h();
        }
        return I(L(), a71Var);
    }

    @Override // defpackage.yk
    public final void j(a71 a71Var, int i, boolean z) {
        a71Var.getClass();
        M(K(a71Var, i), eh0.a(Boolean.valueOf(z)));
    }

    @Override // defpackage.yk
    public final void k(a71 a71Var, int i, vi0 vi0Var, Object obj) {
        a71Var.getClass();
        vi0Var.getClass();
        this.a.add(K(a71Var, i));
        u(vi0Var, obj);
    }

    @Override // defpackage.yk
    public final void l(a71 a71Var, int i, double d) {
        a71Var.getClass();
        G(K(a71Var, i), d);
    }

    @Override // defpackage.yk
    public final void m(qx0 qx0Var, int i, byte b) {
        qx0Var.getClass();
        M(K(qx0Var, i), eh0.b(Byte.valueOf(b)));
    }

    @Override // defpackage.bz
    public final void n(a71 a71Var, int i) {
        a71Var.getClass();
        String str = (String) L();
        str.getClass();
        M(str, eh0.c(a71Var.e(i)));
    }

    @Override // defpackage.yk
    public final void o(qx0 qx0Var, int i, short s) {
        qx0Var.getClass();
        M(K(qx0Var, i), eh0.b(Short.valueOf(s)));
    }

    @Override // defpackage.yk
    public final void p(a71 a71Var, int i, String str) {
        a71Var.getClass();
        str.getClass();
        M(K(a71Var, i), eh0.c(str));
    }

    @Override // defpackage.yk
    public void q(a71 a71Var, int i, vi0 vi0Var, Object obj) {
        switch (this.g) {
            case 1:
                a71Var.getClass();
                vi0Var.getClass();
                if (obj != null || this.d.d) {
                    F(a71Var, i, vi0Var, obj);
                    break;
                }
                break;
            default:
                F(a71Var, i, vi0Var, obj);
                break;
        }
    }

    @Override // defpackage.bz
    public final void r(long j) {
        String str = (String) L();
        str.getClass();
        M(str, eh0.b(Long.valueOf(j)));
    }

    @Override // defpackage.yk
    public final bz s(qx0 qx0Var, int i) {
        qx0Var.getClass();
        return I(K(qx0Var, i), qx0Var.g(i));
    }

    @Override // defpackage.bz
    public final void t() {
        String str = (String) fj.P0(this.a);
        if (str == null) {
            this.c.invoke(JsonNull.INSTANCE);
        } else {
            M(str, JsonNull.INSTANCE);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003d, code lost:
    
        if (r0 != defpackage.ei.p) goto L28;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x0067, code lost:
    
        if (defpackage.ef0.J(r0, defpackage.xb1.v) == false) goto L29;
     */
    @Override // defpackage.bz
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void u(defpackage.vi0 r5, java.lang.Object r6) {
        /*
            r4 = this;
            r5.getClass()
            java.util.ArrayList r0 = r4.a
            java.lang.Object r0 = defpackage.fj.P0(r0)
            rg0 r1 = r4.b
            if (r0 != 0) goto L33
            a71 r0 = r5.getDescriptor()
            p21 r2 = r1.b
            a71 r0 = defpackage.ef0.Q(r0, r2)
            zu0 r2 = r0.getKind()
            boolean r2 = r2 instanceof defpackage.sx0
            if (r2 != 0) goto L27
            zu0 r0 = r0.getKind()
            f71 r2 = defpackage.f71.s
            if (r0 != r2) goto L33
        L27:
            zh0 r0 = new zh0
            o80 r4 = r4.c
            r2 = 0
            r0.<init>(r1, r4, r2)
            r0.u(r5, r6)
            return
        L33:
            xg0 r0 = r1.a
            boolean r2 = r5 instanceof defpackage.j0
            ei r0 = r0.j
            if (r2 == 0) goto L40
            ei r3 = defpackage.ei.p
            if (r0 == r3) goto L72
            goto L69
        L40:
            int r0 = r0.ordinal()
            if (r0 == 0) goto L72
            r3 = 1
            if (r0 == r3) goto L51
            r1 = 2
            if (r0 != r1) goto L4d
            goto L72
        L4d:
            defpackage.te0.b()
            return
        L51:
            a71 r0 = r5.getDescriptor()
            zu0 r0 = r0.getKind()
            xb1 r3 = defpackage.xb1.s
            boolean r3 = defpackage.ef0.J(r0, r3)
            if (r3 != 0) goto L69
            xb1 r3 = defpackage.xb1.v
            boolean r0 = defpackage.ef0.J(r0, r3)
            if (r0 == 0) goto L72
        L69:
            a71 r0 = r5.getDescriptor()
            java.lang.String r0 = defpackage.vs.D(r1, r0)
            goto L73
        L72:
            r0 = 0
        L73:
            if (r2 == 0) goto L9c
            r1 = r5
            j0 r1 = (defpackage.j0) r1
            if (r6 == 0) goto L90
            vi0 r1 = defpackage.ef0.i0(r1, r4, r6)
            if (r0 == 0) goto L8e
            defpackage.vs.x(r5, r1, r0)
            a71 r5 = r1.getDescriptor()
            zu0 r5 = r5.getKind()
            defpackage.vs.B(r5)
        L8e:
            r5 = r1
            goto L9c
        L90:
            a71 r4 = r1.getDescriptor()
            java.lang.String r5 = " should always be non-null. Please report issue to the kotlinx.serialization tracker."
            java.lang.String r6 = "Value for serializer "
            defpackage.te0.B(r4, r5, r6)
            return
        L9c:
            if (r0 == 0) goto Laa
            a71 r1 = r5.getDescriptor()
            java.lang.String r1 = r1.h()
            r4.e = r0
            r4.f = r1
        Laa:
            r5.serialize(r4, r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.zh0.u(vi0, java.lang.Object):void");
    }

    @Override // defpackage.bz
    public final void v(short s) {
        String str = (String) L();
        str.getClass();
        M(str, eh0.b(Short.valueOf(s)));
    }

    @Override // defpackage.bz
    public final void w(boolean z) {
        String str = (String) L();
        str.getClass();
        M(str, eh0.a(Boolean.valueOf(z)));
    }

    @Override // defpackage.bz
    public final void x(float f) {
        H(L(), f);
    }

    @Override // defpackage.bz
    public final void y(char c) {
        String str = (String) L();
        str.getClass();
        M(str, eh0.c(String.valueOf(c)));
    }

    @Override // defpackage.yk
    public final void z(int i, int i2, a71 a71Var) {
        a71Var.getClass();
        M(K(a71Var, i), eh0.b(Integer.valueOf(i2)));
    }

    public zh0(rg0 rg0Var, o80 o80Var, char c) {
        this.a = new ArrayList();
        this.b = rg0Var;
        this.c = o80Var;
        this.d = rg0Var.a;
    }
}
