package defpackage;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class fi implements ji0, di {
    public static final Map q;
    public final Class p;

    static {
        List r0 = gj.r0(d80.class, o80.class, s80.class, t80.class, u80.class, v80.class, w80.class, x80.class, y80.class, z80.class, e80.class, f80.class, g80.class, h80.class, i80.class, j80.class, k80.class, l80.class, m80.class, n80.class, p80.class, q80.class, r80.class);
        ArrayList arrayList = new ArrayList(hj.v0(r0, 10));
        int i = 0;
        for (Object obj : r0) {
            int i2 = i + 1;
            if (i < 0) {
                gj.u0();
                throw null;
            }
            arrayList.add(new xv0((Class) obj, Integer.valueOf(i)));
            i = i2;
        }
        q = zn0.T(arrayList);
    }

    public fi(Class cls) {
        cls.getClass();
        this.p = cls;
    }

    @Override // defpackage.di
    public final Class a() {
        return this.p;
    }

    public final String b() {
        String g;
        Class cls = this.p;
        cls.getClass();
        String str = null;
        if (cls.isAnonymousClass() || cls.isLocalClass()) {
            return null;
        }
        if (!cls.isArray()) {
            String g2 = fu1.g(cls.getName());
            return g2 == null ? cls.getCanonicalName() : g2;
        }
        Class<?> componentType = cls.getComponentType();
        if (componentType.isPrimitive() && (g = fu1.g(componentType.getName())) != null) {
            str = g.concat("Array");
        }
        return str == null ? "kotlin.Array" : str;
    }

    public final String c() {
        String J;
        Class cls = this.p;
        cls.getClass();
        String str = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            if (!cls.isArray()) {
                String J2 = fu1.J(cls.getName());
                return J2 == null ? cls.getSimpleName() : J2;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (J = fu1.J(componentType.getName())) != null) {
                str = J.concat("Array");
            }
            return str == null ? "Array" : str;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return nb1.L0(simpleName, enclosingMethod.getName() + '$');
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor == null) {
            int x0 = nb1.x0(simpleName, '$', 0, 6);
            return x0 == -1 ? simpleName : simpleName.substring(x0 + 1, simpleName.length());
        }
        return nb1.L0(simpleName, enclosingConstructor.getName() + '$');
    }

    public final boolean d(Object obj) {
        Class cls = this.p;
        cls.getClass();
        Map map = q;
        map.getClass();
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return oi1.E(num.intValue(), obj);
        }
        if (cls.isPrimitive()) {
            cls = vs.L(x11.a(cls));
        }
        return cls.isInstance(obj);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof fi) && vs.L(this).equals(vs.L((ji0) obj));
    }

    public final int hashCode() {
        return vs.L(this).hashCode();
    }

    public final String toString() {
        return this.p + " (Kotlin reflection is not available)";
    }
}
