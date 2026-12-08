package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class x11 {
    public static final y11 a;

    static {
        y11 y11Var = null;
        try {
            y11Var = (y11) Class.forName("kotlin.reflect.jvm.internal.ReflectionFactoryImpl").newInstance();
        } catch (ClassCastException | ClassNotFoundException | IllegalAccessException | InstantiationException unused) {
        }
        if (y11Var == null) {
            y11Var = new y11();
        }
        a = y11Var;
    }

    public static fi a(Class cls) {
        a.getClass();
        return new fi(cls);
    }
}
