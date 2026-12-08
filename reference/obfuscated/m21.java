package defpackage;

import android.app.Activity;
import android.app.FragmentManager;
import android.os.Build;
import defpackage.o21;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class m21 {
    /* JADX WARN: Multi-variable type inference failed */
    public static void a(Activity activity, lj0 lj0Var) {
        lj0Var.getClass();
        if (activity instanceof uj0) {
            nj0 lifecycle = ((uj0) activity).getLifecycle();
            if (lifecycle instanceof xj0) {
                ((xj0) lifecycle).e(lj0Var);
            }
        }
    }

    public static void b(Activity activity) {
        if (Build.VERSION.SDK_INT >= 29) {
            o21.a.Companion.getClass();
            activity.registerActivityLifecycleCallbacks(new o21.a());
        }
        FragmentManager fragmentManager = activity.getFragmentManager();
        if (fragmentManager.findFragmentByTag("androidx.lifecycle.LifecycleDispatcher.report_fragment_tag") == null) {
            fragmentManager.beginTransaction().add(new o21(), "androidx.lifecycle.LifecycleDispatcher.report_fragment_tag").commit();
            fragmentManager.executePendingTransactions();
        }
    }
}
