package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.initialization.AdapterStatus;
import com.google.android.gms.ads.initialization.InitializationStatus;
import com.google.android.gms.ads.initialization.OnInitializationCompleteListener;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.internal.ads.zzbtp;
import com.google.android.gms.internal.consent_sdk.zza;
import com.google.android.gms.internal.consent_sdk.zzj;
import com.google.android.ump.ConsentRequestParameters;
import com.owner.tapee.TapeeApp;
import com.superwall.sdk.customercenter.CatalogueCache;
import java.util.ArrayList;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class z4 {
    public static zzbtp a;
    public static RewardedAd b;
    public static boolean c;
    public static boolean d;
    public static int f;
    public static int g;
    public static y4 i;
    public static boolean j;
    public static boolean k;
    public static boolean l;
    public static Activity m;
    public static long n;
    public static long o;
    public static boolean p;
    public static int q;
    public static long r;
    public static long s;
    public static final ArrayList e = new ArrayList();
    public static final Handler h = new Handler(Looper.getMainLooper());

    public static void a(String str, LoadAdError loadAdError, int i2, Runnable runnable) {
        int i3 = loadAdError.a;
        if ((i3 == 3 || i3 == 9 || i3 == 2 || i3 == 0) && i2 <= 6) {
            long min = Math.min(CatalogueCache.TTL_MS, 5000 << (i2 - 1));
            StringBuilder w = ev.w(str, ": nuovo tentativo fra ");
            w.append(min / 1000);
            w.append(" s (");
            w.append(i2);
            w.append("/6)");
            Log.d("AdsManager", w.toString());
            h.postDelayed(new o4(runnable, 0), min);
        }
    }

    public static void b(Activity activity, Runnable runnable) {
        if (!fz.e()) {
            runnable.run();
            return;
        }
        zzj b2 = zza.a(activity).b();
        if (b2.a()) {
            d(activity);
            b2.c(activity, new ConsentRequestParameters(), new t0(2), new t0(3));
            runnable.run();
        } else {
            AtomicBoolean atomicBoolean = new AtomicBoolean(false);
            p4 p4Var = new p4(0, atomicBoolean, runnable);
            o4 o4Var = new o4(p4Var, 1);
            h.postDelayed(o4Var, 6000L);
            b2.c(activity, new ConsentRequestParameters(), new i4(o4Var, atomicBoolean, activity, p4Var, b2), new j4(o4Var, b2, activity, p4Var));
        }
    }

    public static void c(Context context) {
        if (fz.e() && zza.a(context).b().a()) {
            d(context);
        }
    }

    public static void d(Context context) {
        if (c) {
            return;
        }
        c = true;
        final Context applicationContext = context.getApplicationContext();
        MobileAds.initialize(applicationContext, new OnInitializationCompleteListener() { // from class: h4
            @Override // com.google.android.gms.ads.initialization.OnInitializationCompleteListener
            public final void onInitializationComplete(InitializationStatus initializationStatus) {
                for (Map.Entry<String, AdapterStatus> entry : initializationStatus.getAdapterStatusMap().entrySet()) {
                    AdapterStatus value = entry.getValue();
                    Log.d("AdsManager", "Adapter " + entry.getKey() + ": " + value.getInitializationState() + " — " + value.getDescription());
                }
                z4.d = true;
                ArrayList arrayList = z4.e;
                ArrayList arrayList2 = new ArrayList(arrayList);
                arrayList.clear();
                int size = arrayList2.size();
                int i2 = 0;
                while (i2 < size) {
                    Object obj = arrayList2.get(i2);
                    i2++;
                    ((Runnable) obj).run();
                }
                boolean z = z4.d;
                Context context2 = applicationContext;
                if (z && fz.e()) {
                    z4.g(context2);
                }
                if (z4.i != null) {
                    z4.h(context2);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean e(Activity activity) {
        return activity != 0 && !activity.isFinishing() && !activity.isDestroyed() && (activity instanceof uj0) && ((xj0) ((uj0) activity).getLifecycle()).i.compareTo(mj0.t) >= 0 && iy0.x.u.i.d(mj0.s);
    }

    public static long f(io1 io1Var) {
        long j2 = ((SharedPreferences) io1Var.q).getLong("last_interstitial_time", 0L);
        SharedPreferences sharedPreferences = (SharedPreferences) io1Var.q;
        return Math.max(Math.max(j2, sharedPreferences.getLong("last_app_open_ad_time", 0L)), Math.max(sharedPreferences.getLong("last_rewarded_time", 0L), sharedPreferences.getLong("last_auto_paywall_time", 0L)));
    }

    public static void g(Context context) {
        if (!j && a == null && d) {
            j = true;
            InterstitialAd.b(context, "ca-app-pub-3316458424964034/5007475165", new AdRequest(new AdRequest.Builder()), new w4(context));
        }
    }

    public static void h(Context context) {
        if (!k && b == null && d) {
            k = true;
            RewardedAd.b(context, "ca-app-pub-3316458424964034/2832715883", new AdRequest(new AdRequest.Builder()), new v4(context));
        }
    }

    public static long i() {
        long[] E = TapeeApp.v.E();
        if (E.length < 3) {
            return 0L;
        }
        long j2 = E[E.length - 3];
        long currentTimeMillis = System.currentTimeMillis();
        if (j2 > currentTimeMillis) {
            return 0L;
        }
        return Math.max(0L, (j2 + 3600000) - currentTimeMillis);
    }

    public static boolean j(Context context) {
        return fz.e() && !zza.a(context).b().a();
    }

    public static void k(Activity activity, RewardedAd rewardedAd, fy0 fy0Var) {
        b = null;
        Context applicationContext = activity.getApplicationContext();
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        rewardedAd.c(new t4(applicationContext, atomicBoolean, fy0Var));
        rewardedAd.d(activity, new n4(atomicBoolean, 0));
    }
}
