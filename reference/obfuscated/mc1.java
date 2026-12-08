package defpackage;

import android.app.Activity;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Parcelable;
import android.util.Log;
import com.owner.tapee.TapeeApp;
import com.superwall.sdk.Superwall;
import com.superwall.sdk.models.entitlements.SubscriptionStatus;
import com.superwall.sdk.paywall.presentation.PaywallPresentationHandler;
import com.superwall.sdk.paywall.presentation.PublicPresentationKt;
import com.superwall.sdk.paywall.presentation.internal.state.PaywallSkippedReason;
import java.util.Collections;
import java.util.HashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class mc1 {
    public static boolean a;
    public static final Handler b = new Handler(Looper.getMainLooper());
    public static boolean c;

    public static void a(SubscriptionStatus subscriptionStatus) {
        if (subscriptionStatus == null || (subscriptionStatus instanceof SubscriptionStatus.Unknown)) {
            return;
        }
        boolean isActive = subscriptionStatus.isActive();
        int i = 1;
        boolean z = isActive != ((SharedPreferences) TapeeApp.v.q).getBoolean("pro_access_active", false);
        ((SharedPreferences) TapeeApp.v.q).edit().putBoolean("pro_access_active", isActive).apply();
        Log.d("SuperwallManager", "Subscription status → ".concat(isActive ? "ACTIVE" : "inactive"));
        if (z) {
            fz.b.post(new a5(i));
        }
    }

    public static void b(final Activity activity, String str, String str2) {
        final int i = 1;
        final int i2 = 0;
        if (fz.a()) {
            if (activity != null) {
                kr1.I(activity, "You already have Tapee Pro", false);
            }
            fz.b.post(new a5(i));
            return;
        }
        Bundle i3 = tg1.i("item_id", "unlock");
        Bundle bundle = new Bundle();
        bundle.putParcelableArray("items", new Parcelable[]{i3});
        TapeeApp.u.b(bundle, "begin_checkout");
        if (!a) {
            Log.e("SuperwallManager", "Paywall richiesto ma Superwall non configurato: nessun flusso (NO fallback billing)");
            d(activity);
            return;
        }
        try {
            PaywallPresentationHandler paywallPresentationHandler = new PaywallPresentationHandler();
            paywallPresentationHandler.onSkip(new o80() { // from class: jc1
                @Override // defpackage.o80
                public final Object invoke(Object obj) {
                    int i4 = i2;
                    ak1 ak1Var = ak1.a;
                    Activity activity2 = activity;
                    switch (i4) {
                        case 0:
                            Log.w("SuperwallManager", "Paywall cta skipped: ".concat(((PaywallSkippedReason) obj).getClass().getSimpleName()));
                            mc1.d(activity2);
                            break;
                        default:
                            Log.w("SuperwallManager", "Paywall cta error: " + ((Throwable) obj).getMessage());
                            mc1.d(activity2);
                            break;
                    }
                    return ak1Var;
                }
            });
            paywallPresentationHandler.onError(new o80() { // from class: jc1
                @Override // defpackage.o80
                public final Object invoke(Object obj) {
                    int i4 = i;
                    ak1 ak1Var = ak1.a;
                    Activity activity2 = activity;
                    switch (i4) {
                        case 0:
                            Log.w("SuperwallManager", "Paywall cta skipped: ".concat(((PaywallSkippedReason) obj).getClass().getSimpleName()));
                            mc1.d(activity2);
                            break;
                        default:
                            Log.w("SuperwallManager", "Paywall cta error: " + ((Throwable) obj).getMessage());
                            mc1.d(activity2);
                            break;
                    }
                    return ak1Var;
                }
            });
            HashMap hashMap = new HashMap();
            hashMap.put("source", str);
            if (str2 != null) {
                hashMap.put("feature", str2);
            }
            PublicPresentationKt.register(Superwall.Companion.getInstance(), "pro_paywall", hashMap, paywallPresentationHandler);
        } catch (Throwable th) {
            Log.e("SuperwallManager", "Paywall register failed (NO fallback billing): " + th.getMessage());
            d(activity);
        }
    }

    public static boolean c(Activity activity, String str, Runnable runnable, a5 a5Var, a5 a5Var2, qu0 qu0Var) {
        final int i = 0;
        if (a && !fz.a() && !z4.l && System.currentTimeMillis() - z4.f(TapeeApp.v) >= 180000 && !c && !activity.isFinishing() && !activity.isDestroyed()) {
            final lc1 lc1Var = new lc1(str, runnable, a5Var, a5Var2, qu0Var);
            PaywallPresentationHandler paywallPresentationHandler = new PaywallPresentationHandler();
            paywallPresentationHandler.onPresent(new o80() { // from class: kc1
                @Override // defpackage.o80
                public final Object invoke(Object obj) {
                    int i2 = i;
                    ak1 ak1Var = ak1.a;
                    lc1 lc1Var2 = lc1Var;
                    switch (i2) {
                        case 0:
                            mc1.b.post(new ic1(lc1Var2, 0));
                            break;
                        case 1:
                            mc1.b.post(new p4(27, lc1Var2, (PaywallSkippedReason) obj));
                            break;
                        default:
                            mc1.b.post(new p4(26, lc1Var2, (Throwable) obj));
                            break;
                    }
                    return ak1Var;
                }
            });
            paywallPresentationHandler.onDismiss(new hd0(lc1Var, 5));
            final int i2 = 1;
            paywallPresentationHandler.onSkip(new o80() { // from class: kc1
                @Override // defpackage.o80
                public final Object invoke(Object obj) {
                    int i22 = i2;
                    ak1 ak1Var = ak1.a;
                    lc1 lc1Var2 = lc1Var;
                    switch (i22) {
                        case 0:
                            mc1.b.post(new ic1(lc1Var2, 0));
                            break;
                        case 1:
                            mc1.b.post(new p4(27, lc1Var2, (PaywallSkippedReason) obj));
                            break;
                        default:
                            mc1.b.post(new p4(26, lc1Var2, (Throwable) obj));
                            break;
                    }
                    return ak1Var;
                }
            });
            final int i3 = 2;
            paywallPresentationHandler.onError(new o80() { // from class: kc1
                @Override // defpackage.o80
                public final Object invoke(Object obj) {
                    int i22 = i3;
                    ak1 ak1Var = ak1.a;
                    lc1 lc1Var2 = lc1Var;
                    switch (i22) {
                        case 0:
                            mc1.b.post(new ic1(lc1Var2, 0));
                            break;
                        case 1:
                            mc1.b.post(new p4(27, lc1Var2, (PaywallSkippedReason) obj));
                            break;
                        default:
                            mc1.b.post(new p4(26, lc1Var2, (Throwable) obj));
                            break;
                    }
                    return ak1Var;
                }
            });
            c = true;
            try {
                PublicPresentationKt.register(Superwall.Companion.getInstance(), "pro_paywall", Collections.singletonMap("source", str), paywallPresentationHandler);
                b.postDelayed(lc1Var.f, 6000L);
                return true;
            } catch (Throwable th) {
                c = false;
                StringBuilder v = fo.v("Paywall ", str, " register failed: ");
                v.append(th.getMessage());
                Log.e("SuperwallManager", v.toString());
            }
        }
        return false;
    }

    public static void d(Activity activity) {
        if (activity == null || activity.isFinishing() || activity.isDestroyed()) {
            return;
        }
        kr1.I(activity, "Couldn't load Tapee Pro. Check your connection and try again", false);
    }
}
