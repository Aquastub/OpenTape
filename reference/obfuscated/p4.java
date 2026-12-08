package defpackage;

import android.app.Activity;
import android.app.job.JobParameters;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import com.google.android.gms.internal.ads.zzbtp;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.firebase.events.Event;
import com.google.firebase.events.EventHandler;
import com.google.firebase.perf.config.DeviceCacheManager;
import com.google.firebase.perf.metrics.AppStartTrace;
import com.google.firebase.perf.v1.ApplicationProcessState;
import com.google.firebase.perf.v1.TraceMetric;
import com.owner.tapee.MainActivity;
import com.owner.tapee.Onboarding.OnboardingActivity;
import com.owner.tapee.SettingsActivity;
import com.owner.tapee.TapeeApp;
import com.superwall.sdk.paywall.presentation.internal.state.PaywallResult;
import com.superwall.sdk.paywall.presentation.internal.state.PaywallSkippedReason;
import com.unity3d.ads.IUnityAdsInitializationListener;
import com.unity3d.ads.InitializationListener;
import com.unity3d.services.core.properties.SdkProperties;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p4 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ p4(Runnable runnable, d71 d71Var) {
        this.p = 29;
        this.r = runnable;
        this.q = d71Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d71 d71Var;
        Runnable runnable;
        Runnable runnable2;
        int i = 1;
        switch (this.p) {
            case 0:
                AtomicBoolean atomicBoolean = (AtomicBoolean) this.q;
                Runnable runnable3 = (Runnable) this.r;
                if (atomicBoolean.compareAndSet(false, true)) {
                    runnable3.run();
                    return;
                }
                return;
            case 1:
                Activity activity = (Activity) this.q;
                fn0 fn0Var = (fn0) this.r;
                zzbtp zzbtpVar = z4.a;
                if (!fz.e()) {
                    fn0Var.run();
                    return;
                }
                if (!(activity instanceof MainActivity) || !z4.e(activity)) {
                    fn0Var.run();
                    return;
                }
                SharedPreferences sharedPreferences = (SharedPreferences) TapeeApp.v.q;
                int i2 = sharedPreferences.getInt("upsell_ads_shown", 0) + 1;
                sharedPreferences.edit().putInt("upsell_ads_shown", i2).apply();
                if (i2 % 1 != 0) {
                    fn0Var.run();
                    return;
                }
                TapeeApp.u.b(null, "ads_upsell_shown");
                z4.s = SystemClock.elapsedRealtime();
                us1.d0(activity, "Tired of ads?", new t2(activity, i), null, null, "I prefer ads", fn0Var, null);
                return;
            case 2:
                d71Var = (d71) this.q;
                try {
                    ((Runnable) this.r).run();
                    return;
                } finally {
                }
            case 3:
                ((AppStartTrace) this.q).q.c(((TraceMetric.Builder) this.r).build(), ApplicationProcessState.FOREGROUND_BACKGROUND);
                return;
            case 4:
                EditText editText = (EditText) this.q;
                p20 p20Var = (p20) this.r;
                String P = iv0.P(editText.getText().toString());
                io1 io1Var = TapeeApp.v;
                if (P == null) {
                    P = "Home Video";
                }
                ((SharedPreferences) io1Var.q).edit().putString("camcorder_title_text", P).apply();
                p20Var.run();
                return;
            case 5:
                nv0 nv0Var = (nv0) this.q;
                p4 p4Var = (p4) this.r;
                nv0Var.a();
                p4Var.run();
                return;
            case 6:
                r0.getLifecycle().a(new gk(0, (ju0) this.r, (qk) this.q));
                return;
            case 7:
                List list = (List) this.q;
                sm smVar = (sm) this.r;
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    ((zl) it.next()).a(smVar.e);
                }
                return;
            case 8:
                ConstraintTrackingWorker constraintTrackingWorker = (ConstraintTrackingWorker) this.q;
                ListenableFuture listenableFuture = (ListenableFuture) this.r;
                synchronized (constraintTrackingWorker.q) {
                    try {
                        boolean z = constraintTrackingWorker.r;
                        f81 f81Var = constraintTrackingWorker.s;
                        if (z) {
                            f81Var.getClass();
                            String str = um.a;
                            f81Var.h(new il0());
                        } else {
                            f81Var.j(listenableFuture);
                        }
                    } finally {
                    }
                }
                return;
            case 9:
                DeviceCacheManager deviceCacheManager = (DeviceCacheManager) this.q;
                Context context = (Context) this.r;
                if (deviceCacheManager.a != null || context == null) {
                    return;
                }
                SharedPreferences sharedPreferences2 = context.getSharedPreferences("FirebasePerfSharedPrefs", 0);
                sharedPreferences2.contains("");
                deviceCacheManager.a = sharedPreferences2;
                return;
            case 10:
                ((EventHandler) ((Map.Entry) this.q).getKey()).a((Event) this.r);
                throw null;
            case 11:
                ((tf) this.q).B((ab0) this.r);
                return;
            case 12:
                JobInfoSchedulerService jobInfoSchedulerService = (JobInfoSchedulerService) this.q;
                JobParameters jobParameters = (JobParameters) this.r;
                int i3 = JobInfoSchedulerService.p;
                jobInfoSchedulerService.jobFinished(jobParameters, false);
                return;
            case 13:
                MainActivity mainActivity = (MainActivity) this.q;
                Bitmap bitmap = (Bitmap) this.r;
                byte[] bArr = MainActivity.U1;
                if (mainActivity.f0(new gl(4, mainActivity, mainActivity.m1, bitmap))) {
                    return;
                }
                Log.w("Photo", "Executor chiuso, scatto scartato");
                return;
            case 14:
                bp0.h((Context) this.q, new File((String) this.r), true);
                return;
            case 15:
                ((l61) this.q).h((pu0) this.r, ak1.a);
                return;
            case 16:
                OnboardingActivity onboardingActivity = (OnboardingActivity) this.q;
                View view = (View) this.r;
                int i4 = OnboardingActivity.L;
                if (view.getWidth() > 0) {
                    onboardingActivity.k();
                    return;
                }
                return;
            case 17:
                ms msVar = (ms) this.q;
                Runnable runnable4 = (Runnable) this.r;
                ((SharedPreferences) TapeeApp.v.q).edit().putBoolean((String) msVar.d, msVar.b).apply();
                runnable4.run();
                return;
            case 18:
                mc1.b((Activity) this.q, "unlock_prompt", (String) this.r);
                return;
            case 19:
                my0 my0Var = (my0) this.q;
                cr1 cr1Var = (cr1) this.r;
                synchronized (my0Var.k) {
                    try {
                        ArrayList arrayList = my0Var.j;
                        int size = arrayList.size();
                        int i5 = 0;
                        while (i5 < size) {
                            Object obj = arrayList.get(i5);
                            i5++;
                            ((zz) obj).a(cr1Var, false);
                        }
                    } finally {
                    }
                }
                return;
            case 20:
                ((zu0) this.q).a0((Typeface) this.r);
                return;
            case 21:
                SdkProperties.lambda$notifyInitializationFailed$1((InitializationListener) this.q, (String) this.r);
                return;
            case 22:
                SdkProperties.lambda$notifyInitializationFailed$2((IUnityAdsInitializationListener) this.q, (String) this.r);
                return;
            case 23:
                SettingsActivity settingsActivity = (SettingsActivity) this.q;
                ms msVar2 = (ms) this.r;
                int i6 = SettingsActivity.s;
                settingsActivity.i();
                if ("custom_date_full".equals((String) msVar2.d)) {
                    us1.c0(settingsActivity, new h81(settingsActivity, 2));
                    return;
                }
                return;
            case 24:
                SettingsActivity settingsActivity2 = (SettingsActivity) this.q;
                String str2 = (String) this.r;
                int i7 = SettingsActivity.s;
                TapeeApp.v.R(str2);
                settingsActivity2.i();
                return;
            case 25:
                ((lc1) this.q).a("dismiss: ".concat(((PaywallResult) this.r).getClass().getSimpleName()));
                return;
            case 26:
                lc1 lc1Var = (lc1) this.q;
                String str3 = "error: " + ((Throwable) this.r).getMessage();
                if (!lc1Var.g && !lc1Var.i && (runnable = lc1Var.d) != null) {
                    runnable.run();
                }
                lc1Var.a(str3);
                return;
            case 27:
                lc1 lc1Var2 = (lc1) this.q;
                String concat = "skip: ".concat(((PaywallSkippedReason) this.r).getClass().getSimpleName());
                if (!lc1Var2.g && !lc1Var2.i && (runnable2 = lc1Var2.c) != null) {
                    runnable2.run();
                }
                lc1Var2.a(concat);
                return;
            case 28:
                ((fr1) ((y4) this.q).q).c((xa1) this.r, 3);
                return;
            default:
                Runnable runnable5 = (Runnable) this.r;
                d71Var = (d71) this.q;
                try {
                    runnable5.run();
                    return;
                } finally {
                }
        }
    }

    public /* synthetic */ p4(int i, Object obj, Object obj2) {
        this.p = i;
        this.q = obj;
        this.r = obj2;
    }
}
