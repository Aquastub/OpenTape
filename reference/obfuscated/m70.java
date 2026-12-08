package defpackage;

import android.util.Log;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class m70 {
    public static final l70 a = l70.a;

    public static l70 a(h60 h60Var) {
        while (h60Var != null) {
            if (h60Var.n()) {
                h60Var.i();
            }
            h60Var = h60Var.K;
        }
        return a;
    }

    public static void b(xn1 xn1Var) {
        if (c70.G(3)) {
            Log.d("FragmentManager", "StrictMode violation in ".concat(xn1Var.p.getClass().getName()), xn1Var);
        }
    }

    public static final void c(h60 h60Var, String str) {
        h60Var.getClass();
        str.getClass();
        b(new i70(h60Var, "Attempting to reuse fragment " + h60Var + " with previous ID " + str));
        a(h60Var).getClass();
    }
}
