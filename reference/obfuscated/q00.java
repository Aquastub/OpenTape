package defpackage;

import java.util.Collections;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class q00 {
    public static volatile q00 b;
    public static final q00 c = new q00();
    public final Map a = Collections.EMPTY_MAP;

    public static q00 a() {
        q00 q00Var;
        az0 az0Var = az0.c;
        q00 q00Var2 = b;
        if (q00Var2 != null) {
            return q00Var2;
        }
        synchronized (q00.class) {
            try {
                q00Var = b;
                if (q00Var == null) {
                    Class cls = p00.a;
                    q00 q00Var3 = null;
                    if (cls != null) {
                        try {
                            q00Var3 = (q00) cls.getDeclaredMethod("getEmptyRegistry", null).invoke(null, null);
                        } catch (Exception unused) {
                        }
                    }
                    q00Var = q00Var3 != null ? q00Var3 : c;
                    b = q00Var;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return q00Var;
    }
}
