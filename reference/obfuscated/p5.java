package defpackage;

import android.os.Bundle;
import com.owner.tapee.TapeeApp;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class p5 {
    public static long a;

    public static void a(String str) {
        TapeeApp.u.b(tg1.i("issue", str), "camera_issue");
    }

    public static void b(String str) {
        TapeeApp.u.b(tg1.i("issue", str), "import_issue");
    }

    public static void c(String str, String str2) {
        Bundle i = tg1.i("result", str);
        i.putString("permission", str2.substring(str2.lastIndexOf(46) + 1));
        TapeeApp.u.b(i, "onboarding_permission_single");
    }
}
