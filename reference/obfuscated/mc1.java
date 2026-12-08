package defpackage;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;

/**
 * Local app-side purchase-access placeholder.
 * The app no longer initializes or calls a third-party paywall SDK.
 */
public abstract class mc1 {
    public static boolean a = false;
    public static final Handler b = new Handler(Looper.getMainLooper());
    public static boolean c = false;

    /** No external subscription provider is connected. */
    public static void a(Object subscriptionStatus) {
        Log.d("ProAccess", "External paywall entitlement updates are disabled");
    }

    /** Paywall entry point retained for binary/source compatibility. */
    public static void b(Activity activity, String source, String feature) {
        d(activity);
    }

    /** Automatic paywall entry point; disabled without an external provider. */
    public static boolean c(Activity activity, String source, Runnable onPresent,
            a5 onDismiss, a5 onSkip, qu0 callback) {
        return false;
    }

    public static void d(Activity activity) {
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        kr1.I(activity, "Tapee Pro purchasing is currently unavailable", false);
    }
}
