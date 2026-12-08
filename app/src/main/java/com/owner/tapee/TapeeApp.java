package com.owner.tapee;

import android.app.Application;
import android.hardware.SensorManager;
import android.util.Log;
import android.util.Size;
import com.google.android.gms.internal.ads.zzbtp;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.superwall.sdk.Superwall;
import com.superwall.sdk.config.options.SuperwallOptions;
import com.superwall.sdk.models.entitlements.SubscriptionStatus;
import defpackage.ar0;
import defpackage.gc;
import defpackage.hz0;
import defpackage.io1;
import defpackage.iy0;
import defpackage.j20;
import defpackage.mc1;
import defpackage.o4;
import defpackage.q4;
import defpackage.qv0;
import defpackage.r4;
import defpackage.w31;
import defpackage.wa;
import defpackage.z4;
import java.util.Arrays;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public class TapeeApp extends Application {
    public static final Size p = new Size(426, 240);
    public static final Size q = new Size(854, 480);
    public static final Size r = new Size(1024, 576);
    public static final String[] s = {"sd", "hd", "fhd"};
    public static gc t;
    public static FirebaseAnalytics u;
    public static io1 v;

    public static Size a(String str) {
        return "fhd".equals(str) ? r : "hd".equals(str) ? q : p;
    }

    public static String b(String str) {
        return "fhd".equals(str) ? "FHD" : "hd".equals(str) ? "HD" : "SD";
    }

    @Override // android.app.Application
    public final void onCreate() {
        super.onCreate();
        v = new io1(this);
        SensorManager sensorManager = (SensorManager) getSystemService("sensor");
        ar0.q = Boolean.valueOf((sensorManager == null || (sensorManager.getDefaultSensor(10) == null && sensorManager.getDefaultSensor(1) == null)) ? false : true);
        new Thread(new o4(this, 29), "leftover-cleanup").start();
        zzbtp zzbtpVar = z4.a;
        registerActivityLifecycleCallbacks(new q4());
        iy0.x.u.a(new r4(this));
        u = FirebaseAnalytics.getInstance(this);
        t = new gc(this, Arrays.asList(j20.d), new wa(22));
        qv0.b(this);
        boolean z = mc1.a;
        try {
            SuperwallOptions superwallOptions = new SuperwallOptions();
            superwallOptions.getPaywalls().setShouldPreload(true);
            superwallOptions.getPaywalls().setUseCachedTemplates(true);
            Superwall.configure(this, "pk_OIWAmC0ojPVk_f-mihj-t", null, superwallOptions);
            Superwall companion = Superwall.Companion.getInstance();
            companion.setDelegate(new hz0(6));
            mc1.a((SubscriptionStatus) companion.getSubscriptionStatus().getValue());
            mc1.a = true;
            FirebaseAnalytics.getInstance(this).a().f(new w31(9));
        } catch (Throwable th) {
            mc1.a = false;
            Log.e("SuperwallManager", "Superwall configure failed: " + th.getMessage());
        }
    }
}
