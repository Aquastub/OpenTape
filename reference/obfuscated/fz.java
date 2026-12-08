package defpackage;

import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import com.owner.tapee.TapeeApp;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class fz {
    public static volatile Set a;
    public static final Handler b = new Handler(Looper.getMainLooper());
    public static bf c;
    public static boolean d;

    public static boolean a() {
        if (d().contains("unlock")) {
            return true;
        }
        boolean z = mc1.a;
        return ((SharedPreferences) TapeeApp.v.q).getBoolean("pro_access_active", false);
    }

    public static boolean b(String str) {
        if (a()) {
            return true;
        }
        if ("broke".equals(str) && TapeeApp.v.G()) {
            return true;
        }
        if (Arrays.asList(j20.c).contains(str)) {
            return ((SharedPreferences) TapeeApp.v.q).contains("instaunlock");
        }
        if (Arrays.asList(j20.d).contains(str)) {
            return d().contains(str);
        }
        return true;
    }

    public static boolean c(n8 n8Var, n8 n8Var2, String str) {
        if (n8Var != null) {
            if (n8Var2 == null) {
                n8Var2 = xm0.a;
            }
            if (n8Var == n8Var2 || dy0.d(str)) {
                return true;
            }
            return a();
        }
        return true;
    }

    public static Set d() {
        Set set = a;
        if (set != null) {
            return set;
        }
        io1 io1Var = TapeeApp.v;
        io1Var.getClass();
        Set unmodifiableSet = Collections.unmodifiableSet(new HashSet(((SharedPreferences) io1Var.q).getStringSet("owned_products", Collections.EMPTY_SET)));
        a = unmodifiableSet;
        return unmodifiableSet;
    }

    public static boolean e() {
        return !a();
    }
}
