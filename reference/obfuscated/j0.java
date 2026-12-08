package defpackage;

import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class j0 implements vi0 {
    public vi0 a(xk xkVar, String str) {
        p21 c = xkVar.c();
        ji0 c2 = c();
        c.getClass();
        c2.getClass();
        Map map = (Map) ((Map) c.e).get(c2);
        vi0 vi0Var = map != null ? (vi0) map.get(str) : null;
        if (!(vi0Var instanceof vi0)) {
            vi0Var = null;
        }
        if (vi0Var != null) {
            return vi0Var;
        }
        Object obj = c.a.get(c2);
        o80 o80Var = oi1.E(1, obj) ? (o80) obj : null;
        if (o80Var != null) {
            return (vi0) o80Var.invoke(str);
        }
        return null;
    }

    public vi0 b(bz bzVar, Object obj) {
        obj.getClass();
        p21 c = bzVar.c();
        ji0 c2 = c();
        c.getClass();
        c2.getClass();
        if (((fi) c2).d(obj)) {
            Map map = (Map) ((Map) c.c).get(c2);
            vi0 vi0Var = map != null ? (vi0) map.get(x11.a(obj.getClass())) : null;
            vi0 vi0Var2 = vi0Var instanceof vi0 ? vi0Var : null;
            if (vi0Var2 != null) {
                return vi0Var2;
            }
            Object obj2 = ((Map) c.d).get(c2);
            o80 o80Var = oi1.E(1, obj2) ? (o80) obj2 : null;
            if (o80Var != null) {
                return (vi0) o80Var.invoke(obj);
            }
        }
        return null;
    }

    public abstract ji0 c();

    @Override // defpackage.vi0
    public final Object deserialize(zs zsVar) {
        a71 descriptor = getDescriptor();
        xk b = zsVar.b(descriptor);
        Object obj = null;
        String str = null;
        while (true) {
            int w = b.w(getDescriptor());
            if (w == -1) {
                if (obj != null) {
                    b.a(descriptor);
                    return obj;
                }
                t0.h(fo.l("Polymorphic value has not been read for class ", str));
                return null;
            }
            if (w == 0) {
                str = b.i(getDescriptor(), w);
            } else {
                if (w != 1) {
                    StringBuilder sb = new StringBuilder("Invalid index in polymorphic deserialization of ");
                    if (str == null) {
                        str = "unknown class";
                    }
                    sb.append(str);
                    sb.append("\n Expected 0, 1 or DECODE_DONE(-1), but found ");
                    sb.append(w);
                    throw new h71(sb.toString());
                }
                if (str == null) {
                    t0.k("Cannot read polymorphic value before its type token");
                    return null;
                }
                obj = b.y(getDescriptor(), w, ef0.h0(this, b, str), null);
            }
        }
    }

    @Override // defpackage.vi0
    public final void serialize(bz bzVar, Object obj) {
        obj.getClass();
        vi0 i0 = ef0.i0(this, bzVar, obj);
        a71 descriptor = getDescriptor();
        yk b = bzVar.b(descriptor);
        b.p(getDescriptor(), 0, i0.getDescriptor().h());
        b.k(getDescriptor(), 1, i0, obj);
        b.a(descriptor);
    }
}
