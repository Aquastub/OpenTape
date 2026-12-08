package defpackage;

import android.R;
import android.animation.ValueAnimator;
import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Typeface;
import android.os.Trace;
import android.util.Log;
import android.util.Size;
import android.view.animation.LinearInterpolator;
import android.widget.TextView;
import androidx.work.CoroutineWorker;
import androidx.work.impl.workers.ConstraintTrackingWorker;
import cn.ezandroid.lib.ezfilter.core.environment.SurfaceFitView;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.QueryPurchasesParams;
import com.google.android.material.carousel.CarouselLayoutManager;
import com.google.common.util.concurrent.ListenableFuture;
import com.owner.tapee.MainActivity;
import com.owner.tapee.Onboarding.BeforeAfterView;
import com.owner.tapee.Onboarding.LoopingVideoView;
import com.owner.tapee.Premium.TwinkleStar;
import com.owner.tapee.SplashActivity;
import com.owner.tapee.TapeeApp;
import com.superwall.sdk.debug.DebugView;
import com.superwall.sdk.paywall.view.InWindowPaywallHost;
import com.unity3d.ads.InitializationListener;
import com.unity3d.services.UnityAdsConstants;
import java.io.File;
import java.lang.reflect.Method;
import java.nio.MappedByteBuffer;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o4 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;

    public /* synthetic */ o4(Object obj, int i) {
        this.p = i;
        this.q = obj;
    }

    private final void a() {
        o50 o50Var = (o50) this.q;
        synchronized (o50Var.d) {
            try {
                if (o50Var.h == null) {
                    return;
                }
                try {
                    y50 c = o50Var.c();
                    int i = c.f;
                    if (i == 2) {
                        synchronized (o50Var.d) {
                        }
                    }
                    if (i != 0) {
                        throw new RuntimeException("fetchFonts result is not OK. (" + i + ")");
                    }
                    try {
                        Method method = dh1.b;
                        Trace.beginSection("EmojiCompat.FontRequestEmojiCompatConfig.buildTypeface");
                        po poVar = o50Var.c;
                        Context context = o50Var.a;
                        poVar.getClass();
                        y50[] y50VarArr = {c};
                        qd qdVar = pi1.a;
                        us1.h("TypefaceCompat.createFromFontInfo");
                        try {
                            Typeface i2 = pi1.a.i(context, y50VarArr, 0);
                            Trace.endSection();
                            MappedByteBuffer W = vs.W(o50Var.a, c.a);
                            if (W == null || i2 == null) {
                                throw new RuntimeException("Unable to open file.");
                            }
                            try {
                                Trace.beginSection("EmojiCompat.MetadataRepo.create");
                                y4 y4Var = new y4(i2, kr1.F(W));
                                Trace.endSection();
                                synchronized (o50Var.d) {
                                    try {
                                        qd qdVar2 = o50Var.h;
                                        if (qdVar2 != null) {
                                            qdVar2.y(y4Var);
                                        }
                                    } finally {
                                    }
                                }
                                o50Var.b();
                            } finally {
                                Method method2 = dh1.b;
                            }
                        } finally {
                            Trace.endSection();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                } catch (Throwable th2) {
                    synchronized (o50Var.d) {
                        try {
                            qd qdVar3 = o50Var.h;
                            if (qdVar3 != null) {
                                qdVar3.x(th2);
                            }
                            o50Var.b();
                        } finally {
                        }
                    }
                }
            } finally {
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        u70 u70Var;
        File[] listFiles;
        int i = 8;
        int i2 = 1;
        switch (this.p) {
            case 0:
                Runnable runnable = (Runnable) this.q;
                if (iy0.x.u.i.d(mj0.s) && fz.e()) {
                    runnable.run();
                    return;
                }
                return;
            case 1:
                p4 p4Var = (p4) this.q;
                Log.w("AdsManager", "Consent info update timeout: si prosegue senza form");
                p4Var.run();
                return;
            case 2:
                y4 y4Var = (y4) this.q;
                if (z4.i == y4Var) {
                    z4.i = null;
                    Log.i("AdsManager", "Rewarded non arrivata in 6000 ms");
                    ((t2) y4Var.r).run();
                    return;
                }
                return;
            case 3:
                BeforeAfterView beforeAfterView = (BeforeAfterView) this.q;
                int i3 = BeforeAfterView.H;
                beforeAfterView.e();
                return;
            case 4:
                ((af) this.q).S();
                return;
            case 5:
                MainActivity mainActivity = ((df) this.q).a;
                Objects.requireNonNull(mainActivity);
                mainActivity.runOnUiThread(new bf(mainActivity, i2));
                return;
            case 6:
                ((CarouselLayoutManager) this.q).Y0();
                return;
            case 7:
                lk lkVar = (lk) this.q;
                Runnable runnable2 = lkVar.q;
                if (runnable2 != null) {
                    runnable2.run();
                    lkVar.q = null;
                    return;
                }
                return;
            case 8:
                rk.a((rk) this.q);
                return;
            case 9:
                ConstraintTrackingWorker constraintTrackingWorker = (ConstraintTrackingWorker) this.q;
                if (constraintTrackingWorker.s.p instanceof n) {
                    return;
                }
                String b = constraintTrackingWorker.getInputData().b("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
                cm0 e = cm0.e();
                e.getClass();
                if (b == null || b.length() == 0) {
                    e.b(um.a, "No worker to delegate to.");
                    f81 f81Var = constraintTrackingWorker.s;
                    f81Var.getClass();
                    f81Var.h(new hl0());
                    return;
                }
                ll0 a = constraintTrackingWorker.getWorkerFactory().a(constraintTrackingWorker.getApplicationContext(), b, constraintTrackingWorker.p);
                constraintTrackingWorker.t = a;
                if (a == null) {
                    e.a(um.a, "No worker to delegate to.");
                    f81 f81Var2 = constraintTrackingWorker.s;
                    f81Var2.getClass();
                    f81Var2.h(new hl0());
                    return;
                }
                ir1 b2 = ir1.b(constraintTrackingWorker.getApplicationContext());
                vr1 workSpecDao = b2.c.workSpecDao();
                String uuid = constraintTrackingWorker.getId().toString();
                uuid.getClass();
                ur1 k = ((wr1) workSpecDao).k(uuid);
                if (k == null) {
                    f81 f81Var3 = constraintTrackingWorker.s;
                    f81Var3.getClass();
                    String str = um.a;
                    f81Var3.h(new hl0());
                    return;
                }
                eh1 eh1Var = b2.j;
                eh1Var.getClass();
                dp1 dp1Var = new dp1(eh1Var);
                lo loVar = ((lr1) b2.d).b;
                loVar.getClass();
                constraintTrackingWorker.s.c0(new o4(uq1.a(dp1Var, k, loVar, constraintTrackingWorker), 10), new tv(2));
                if (!dp1Var.c(k)) {
                    e.a(um.a, "Constraints not met for delegate " + b + ". Requesting retry.");
                    f81 f81Var4 = constraintTrackingWorker.s;
                    f81Var4.getClass();
                    f81Var4.h(new il0());
                    return;
                }
                e.a(um.a, "Constraints met for delegate ".concat(b));
                try {
                    ll0 ll0Var = constraintTrackingWorker.t;
                    ll0Var.getClass();
                    ListenableFuture startWork = ll0Var.startWork();
                    startWork.getClass();
                    startWork.c0(new p4(i, constraintTrackingWorker, startWork), constraintTrackingWorker.getBackgroundExecutor());
                    return;
                } catch (Throwable th) {
                    String str2 = um.a;
                    String p = ev.p("Delegated worker ", b, " threw exception in startWork.");
                    if (e.a <= 3) {
                        Log.d(str2, p, th);
                    }
                    synchronized (constraintTrackingWorker.q) {
                        try {
                            if (!constraintTrackingWorker.r) {
                                f81 f81Var5 = constraintTrackingWorker.s;
                                f81Var5.getClass();
                                f81Var5.h(new hl0());
                                return;
                            } else {
                                e.a(str2, "Constraints were unmet, Retrying.");
                                f81 f81Var6 = constraintTrackingWorker.s;
                                f81Var6.getClass();
                                f81Var6.h(new il0());
                                return;
                            }
                        } finally {
                        }
                    }
                }
            case 10:
                ((fg0) this.q).g(null);
                return;
            case 11:
                CoroutineWorker.a((CoroutineWorker) this.q);
                return;
            case 12:
                DebugView.presentAlert$lambda$47((AlertDialog) this.q);
                return;
            case 13:
                ((SurfaceFitView) this.q).requestLayout();
                return;
            case 14:
                ((y10) this.q).notifyDataSetChanged();
                return;
            case 15:
                ((TextView) this.q).setText(ag1.a(TapeeApp.v.x()).b + " with " + ev.f(ag1.c(ev.e(ag1.c(((SharedPreferences) TapeeApp.v.q).getString("camcorder_title_edge", "outline"))))).toLowerCase(Locale.ROOT));
                return;
            case 16:
                a();
                return;
            case 17:
                ((v5) this.q).invoke();
                return;
            case 18:
                InWindowPaywallHost.requestFocus$lambda$4((InWindowPaywallHost) this.q);
                return;
            case 19:
                TwinkleStar twinkleStar = (TwinkleStar) this.q;
                ValueAnimator valueAnimator = twinkleStar.u;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                    twinkleStar.u = null;
                }
                twinkleStar.setAlpha(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                if (!b91.a()) {
                    twinkleStar.a(1100L);
                    return;
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f);
                twinkleStar.u = ofFloat;
                ofFloat.setDuration(1480L);
                twinkleStar.u.setInterpolator(new LinearInterpolator());
                twinkleStar.u.addUpdateListener(new wb(twinkleStar, 8));
                twinkleStar.a(0L);
                twinkleStar.u.start();
                return;
            case 20:
                gp0 gp0Var = (gp0) this.q;
                if (!gp0Var.q || gp0Var.s || (u70Var = gp0Var.z) == null) {
                    return;
                }
                u70Var.l();
                return;
            case 21:
                ((LoopingVideoView) this.q).b();
                return;
            case 22:
                Set set = (Set) this.q;
                qv0.f = false;
                if (set != null) {
                    Set set2 = fz.a;
                    HashSet hashSet = new HashSet();
                    for (String str3 : j20.d) {
                        if (set.contains(str3)) {
                            hashSet.add(str3);
                        }
                    }
                    boolean equals = fz.d().equals(hashSet);
                    if (!equals || !((SharedPreferences) TapeeApp.v.q).getBoolean("owned_products_known", false)) {
                        ((SharedPreferences) TapeeApp.v.q).edit().putStringSet("owned_products", new HashSet(hashSet)).putBoolean("owned_products_known", true).apply();
                    }
                    fz.a = Collections.unmodifiableSet(hashSet);
                    if (!equals) {
                        fz.b.post(new a5(i2));
                    }
                }
                qv0.a();
                return;
            case 23:
                BillingResult billingResult = (BillingResult) this.q;
                if (billingResult.getResponseCode() == 0) {
                    qv0.f = true;
                    qv0.c.queryPurchasesAsync(QueryPurchasesParams.newBuilder().setProductType(BillingClient.ProductType.INAPP).build(), new te0());
                    return;
                } else {
                    Log.w("OwnedPurchases", "Connessione a Play fallita: " + billingResult.getDebugMessage());
                    qv0.a();
                    return;
                }
            case 24:
                ((nv0) this.q).a();
                return;
            case 25:
                ((Dialog) this.q).dismiss();
                return;
            case 26:
                iy0 iy0Var = (iy0) this.q;
                xj0 xj0Var = iy0Var.u;
                if (iy0Var.q == 0) {
                    iy0Var.r = true;
                    xj0Var.e(lj0.ON_PAUSE);
                }
                if (iy0Var.p == 0 && iy0Var.r) {
                    xj0Var.e(lj0.ON_STOP);
                    iy0Var.s = true;
                    return;
                }
                return;
            case 27:
                ((InitializationListener) this.q).onInitializationComplete(null);
                return;
            case 28:
                SplashActivity splashActivity = (SplashActivity) this.q;
                int i4 = SplashActivity.s;
                if (splashActivity.isFinishing() || splashActivity.isDestroyed()) {
                    return;
                }
                splashActivity.startActivity(new Intent(splashActivity, (Class<?>) MainActivity.class));
                splashActivity.overridePendingTransition(R.anim.fade_in, R.anim.fade_out);
                splashActivity.finish();
                return;
            default:
                TapeeApp tapeeApp = (TapeeApp) this.q;
                Size size = TapeeApp.p;
                File c = bp0.c(tapeeApp);
                if (c == null || (listFiles = c.listFiles()) == null) {
                    return;
                }
                for (File file : listFiles) {
                    if (file.getName().startsWith("Tapee_") && file.delete()) {
                        Log.i("MediaStorage", "Residuo rimosso: " + file.getName());
                    }
                }
                return;
        }
    }
}
