package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class gt {
    public static final nu a;

    static {
        String str;
        nu nuVar;
        int i = zd1.a;
        try {
            str = System.getProperty("kotlinx.coroutines.main.delay");
        } catch (SecurityException unused) {
            str = null;
        }
        if (str != null ? Boolean.parseBoolean(str) : false) {
            au auVar = aw.a;
            ab0 ab0Var = nn0.a;
            ab0 ab0Var2 = ab0Var.s;
            nuVar = ab0Var;
            if (ab0Var == null) {
                nuVar = ft.x;
            }
        } else {
            nuVar = ft.x;
        }
        a = nuVar;
    }
}
