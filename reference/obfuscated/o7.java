package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class o7 {
    public static final d71 p = new d71(new tv(1));
    public static final int q = -100;
    public static ul0 r = null;
    public static ul0 s = null;
    public static Boolean t = null;
    public static boolean u = false;
    public static final ma v = new ma(0);
    public static final Object w = new Object();
    public static final Object x = new Object();

    public static boolean c(Context context) {
        if (t == null) {
            try {
                int i = u9.p;
                Bundle bundle = context.getPackageManager().getServiceInfo(new ComponentName(context, (Class<?>) u9.class), 640).metaData;
                if (bundle != null) {
                    t = Boolean.valueOf(bundle.getBoolean("autoStoreLocales"));
                }
            } catch (PackageManager.NameNotFoundException unused) {
                Log.d("AppCompatDelegate", "Checking for metadata for AppLocalesMetadataHolderService : Service not found");
                t = Boolean.FALSE;
            }
        }
        return t.booleanValue();
    }

    public static void f(z7 z7Var) {
        synchronized (w) {
            try {
                ma maVar = v;
                maVar.getClass();
                fa faVar = new fa(maVar);
                while (faVar.hasNext()) {
                    o7 o7Var = (o7) ((WeakReference) faVar.next()).get();
                    if (o7Var == z7Var || o7Var == null) {
                        faVar.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract void a();

    public abstract void b();

    public abstract void d();

    public abstract void e();

    public abstract boolean g(int i);

    public abstract void h(int i);

    public abstract void j(View view);

    public abstract void k(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void l(CharSequence charSequence);

    public abstract r2 n(q2 q2Var);
}
