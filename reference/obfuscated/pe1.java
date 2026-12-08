package defpackage;

import android.content.Context;
import android.provider.Settings;
import com.gun0912.tedpermission.provider.TedPermissionProvider;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class pe1 {
    public static final Context a = TedPermissionProvider.p;

    public static boolean a(String str) {
        boolean equals = str.equals("android.permission.SYSTEM_ALERT_WINDOW");
        Context context = a;
        return equals ? Settings.canDrawOverlays(context) : kr1.k(context, str) == 0;
    }
}
