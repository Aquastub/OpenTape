package defpackage;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Build;
import android.util.SizeF;
import android.view.View;
import com.google.android.datatransport.Transformer;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseAppLifecycleListener;
import com.google.firebase.FirebaseCommonRegistrar;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import com.google.firebase.perf.FirebasePerfRegistrar;
import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.perf.v1.PerfMetric;
import com.google.firebase.platforminfo.LibraryVersionComponent;
import com.google.firebase.sessions.FirebaseSessions;
import com.google.firebase.sessions.FirebaseSessionsComponent;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import com.owner.tapee.MainActivity;
import com.superwall.sdk.paywall.view.InWindowPaywallHost;
import com.unity3d.ads.adplayer.FullScreenWebViewDisplay;
import com.unity3d.services.UnityAdsConstants;
import java.io.IOException;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class b20 implements h20, d20, rh, LibraryVersionComponent.VersionExtractor, OnFailureListener, ComponentFactory, SuccessContinuation, FirebaseAppLifecycleListener, Transformer, a3, bu0 {
    public final /* synthetic */ int p;

    public /* synthetic */ b20(int i) {
        this.p = i;
    }

    public static /* synthetic */ void d(Object obj) {
        throw new rk1("Unsupported unit: " + obj);
    }

    public static /* synthetic */ void f(Object obj, Object obj2, String str) {
        throw new IllegalStateException(str + obj + obj2);
    }

    public static /* synthetic */ void g(Object obj, String str) {
        throw new IllegalStateException(str + obj);
    }

    public static /* synthetic */ void h(String str) {
        throw new UnsupportedOperationException(str);
    }

    public static /* synthetic */ void i(Throwable th) {
        throw new RuntimeException(th);
    }

    public static /* synthetic */ void k(Object obj, String str) {
        throw new IllegalArgumentException(str + obj);
    }

    public static /* synthetic */ void l(String str) {
        throw new IOException(str);
    }

    public static /* synthetic */ void m(Object obj, String str) {
        throw new IllegalArgumentException((str + obj + '\"').toString());
    }

    @Override // defpackage.h20
    /* renamed from: a */
    public fl1 mo0a(MainActivity mainActivity, String str) {
        switch (this.p) {
            case 0:
                fl1 fl1Var = new fl1(str);
                fl1Var.Y();
                fl1Var.Z();
                fl1Var.U();
                fl1Var.a0(0.003f);
                fl1Var.T();
                fl1Var.K();
                fl1Var.S();
                fl1Var.N();
                fl1Var.E(0.069444f, 0.006944f, 13);
                fl1Var.G();
                fl1Var.e0("tape_noise", false);
                fl1Var.M(0.04f, 0.008333f);
                fl1Var.C(0.12f, 0.1f);
                fl1Var.Q(new SizeF(1.1f, 1.15f));
                fl1Var.O(0.2f);
                fl1Var.L();
                fl1Var.b0();
                return fl1Var;
            case 1:
                fl1 fl1Var2 = new fl1(str);
                fl1Var2.Y();
                fl1Var2.d0("vertical_resolution", 1.0f, 0.85f);
                fl1Var2.Z();
                fl1Var2.a0(0.002f);
                fl1Var2.K();
                fl1Var2.S();
                fl1Var2.G();
                fl1Var2.N();
                fl1Var2.C(0.12f, 0.1f);
                fl1Var2.H(1.0f);
                fl1Var2.Q(new SizeF(1.0f, 0.9f));
                fl1Var2.b0();
                return fl1Var2;
            default:
                fl1 fl1Var3 = new fl1(str);
                fl1Var3.Y();
                fl1Var3.e0("crispy_resolution", true);
                fl1Var3.d0("vertical_resolution", 1.0f, 0.85f);
                fl1Var3.Z();
                fl1Var3.U();
                fl1Var3.a0(0.002f);
                fl1Var3.K();
                fl1Var3.S();
                fl1Var3.D();
                fl1Var3.V("apertureThreshold", 0.04f);
                fl1Var3.Z.a("$E$vzL32bo1wfSbV2qWrfUyrFkTe5pi/kKe0860pq1rkasC8zKt+MqI8HTDBSRYLfz5JiJkD8CxBemLksGB8TcqZShyf1fUYHLYv9QldHxTVoAmh3NddmA2V0jZ3NLfKoir1e7wEkIgAoE4sykbjPNOxGgHO5Z2vVSBvNSczKxQF8zqA0+kMBhnLhZBthaTrKX0c2osQBnVXDug6K+zjQ4aA02DpWEwDiXoIc/TOsQUer8QCHogbLMFkVDEGSIyFry/H4FUgNX4WevHbM482SKEv6eHCtomYhumDNDSArwhcE0lauJ2fTsbci+Cihsr6S6giHlJDowLWqiFQc3sugIuzOd3LmdVK165KdEw8wfM8L0wkDm8Byd485GJ9yu5+Qz478FXNRy9MSzrd3QHK3li4wHQf7vZEEqtKeR1T1kgyWZvYNkGhiSuy9zGRh0pG45iVZmWQUVVWQ79YlYaczQ3Tj+Q9A2sWq6Gh7YOSF+jhnfJw9wv56lilovz9eEZ+pEyVo5z2rjGN2grU0AjDbvDq83LLp3LZOkLxQuXKSPlJL2HWINbuWdxi18GkNnUkKktsNzrbbk3ODZpZyQjlhdmNEMWVEEzV/uyM++JsbrzjAbrFeJgEnzuKftt/7cWdIyNHmxXzNP1qY2gnzTEhfKxYNjUIa9XGVOFuXVWahB8vrr/wJY0pWodkz2diwUVidx6fgT33WmPdPafFEVr4CccA0jxw4S63B0KKMEk+NA2JB+vAazv20f1PKMyFnadHZSveCWyqSEws/5tl0SVcKKdf6jbB/t2DnErb+PWUIhGnfFT/K4l7JKcY9uioe9/dgWjGjP2xhmJiiLjiqUcQBBRyK3t1ruhiS6kviOzHGOPkGSMF/y4DyB6vk77kBnMYmoF3zBkjFKWEITnVf6ftsSSNsARpRWfjGM4t0PKYE4PdFx20y7kLKMsmGOGcoj/a9bCu9LYd24UssYjc9Dx3vmcjhKnpoiicph5kSMqowYS+dvZixuNkMR5iora3o9TXyLurALZhYhA5xBHbGfIt9LcMz4Fm9dBBo3GR7zEQsUp2LyqGw+x4/w+FEIWnfNjvqp15tKXoASb3XzEmJYWSlItUWH4CYvzKM3OO+3M7up+VO96Cmdxb5M1PFp8JhT+jWjFqwFIYJj+e0jCOvqfe2AgUE38f+kDaIEdj3zVvmP8OeXdgudzDMM0pObGkanCf0zoYWd1Y3GOWf/KFQ/yYJBOgXxp7We26Aq+L4i8DONLtf9ZuKWS3TSNmaNOk/o38d407hi2IY576+RSCprTcWnn2IHaj9t3rXs65xSyt2dzitCQ2UCX3W3haejSv9Bt8gtAWy7JLRk4jEHvFpcSTEQYS2t+hBSdrdgXCMipohPEkf10zLqHsdiOEGXD3+YeYvC2jpjvel39G+h1Aks/bd0p7tfUuqJ6bVfjTIRTnyFKxgV+UJNzZo1Bof6BmELi1h/+H/Wo23EfNUE3FSryxhNoySqmFXPtW0isF2NB4I9yl/vNwd98KEK8h0V3WoT/iTrsdNqjjqTp4Ls0j6BwCLYkcyIg6b3n9mWlCBLUd0gKAu8PiX3SuduP+90sMKmzaZns");
                fl1Var3.E(0.019444f, 0.006944f, 13);
                fl1Var3.e0("tape_noise", false);
                fl1Var3.M(0.04f, 0.008333f);
                fl1Var3.C(0.08f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
                fl1Var3.H(1.0f);
                fl1Var3.d0("saturation", 2.0f, 1.5f);
                fl1Var3.P(1.0f);
                fl1Var3.O(0.8f);
                fl1Var3.L();
                fl1Var3.b0();
                return fl1Var3;
        }
    }

    @Override // com.google.android.datatransport.Transformer
    public Object apply(Object obj) {
        return ((PerfMetric) obj).toByteArray();
    }

    @Override // com.google.firebase.platforminfo.LibraryVersionComponent.VersionExtractor
    public String b(Context context) {
        switch (this.p) {
            case 6:
                ApplicationInfo applicationInfo = context.getApplicationInfo();
                return applicationInfo != null ? String.valueOf(applicationInfo.targetSdkVersion) : "";
            case 7:
                ApplicationInfo applicationInfo2 = context.getApplicationInfo();
                return applicationInfo2 != null ? String.valueOf(applicationInfo2.minSdkVersion) : "";
            case 8:
                return context.getPackageManager().hasSystemFeature("android.hardware.type.television") ? "tv" : context.getPackageManager().hasSystemFeature("android.hardware.type.watch") ? "watch" : context.getPackageManager().hasSystemFeature("android.hardware.type.automotive") ? "auto" : (Build.VERSION.SDK_INT < 26 || !context.getPackageManager().hasSystemFeature("android.hardware.type.embedded")) ? "" : "embedded";
            default:
                String installerPackageName = context.getPackageManager().getInstallerPackageName(context.getPackageName());
                return installerPackageName != null ? FirebaseCommonRegistrar.a(installerPackageName) : "";
        }
    }

    @Override // com.google.firebase.components.ComponentFactory
    public Object c(ComponentContainer componentContainer) {
        FirebaseInstallationsApi lambda$getComponents$0;
        FirebasePerformance providesFirebasePerformance;
        FirebaseSessions components$lambda$0;
        FirebaseSessionsComponent components$lambda$1;
        switch (this.p) {
            case 11:
                lambda$getComponents$0 = FirebaseInstallationsRegistrar.lambda$getComponents$0(componentContainer);
                return lambda$getComponents$0;
            case 12:
                providesFirebasePerformance = FirebasePerfRegistrar.providesFirebasePerformance(componentContainer);
                return providesFirebasePerformance;
            case 13:
            case 14:
            default:
                components$lambda$1 = FirebaseSessionsRegistrar.getComponents$lambda$1(componentContainer);
                return components$lambda$1;
            case 15:
                components$lambda$0 = FirebaseSessionsRegistrar.getComponents$lambda$0(componentContainer);
                return components$lambda$0;
        }
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task e(Object obj) {
        return Tasks.e(null);
    }

    @Override // defpackage.rh
    public boolean j(String str) {
        ms[] msVarArr = dy0.a;
        return ag1.d(str).e && !dy0.h("camcorder_title_style");
    }

    @Override // defpackage.a3
    public void onActivityResult(Object obj) {
        FullScreenWebViewDisplay.startForResult$lambda$12((z2) obj);
    }

    @Override // com.google.android.gms.tasks.OnFailureListener
    public void onFailure(Exception exc) {
        Logger.a.c("Error fetching settings.", exc);
    }

    @Override // defpackage.bu0
    public hq1 q(View view, hq1 hq1Var) {
        hq1 attachPopup$lambda$18;
        hq1 attachBottomSheet$lambda$14;
        hq1 attachFullscreen$lambda$5;
        switch (this.p) {
            case 26:
                attachPopup$lambda$18 = InWindowPaywallHost.attachPopup$lambda$18(view, hq1Var);
                return attachPopup$lambda$18;
            case 27:
                attachBottomSheet$lambda$14 = InWindowPaywallHost.attachBottomSheet$lambda$14(view, hq1Var);
                return attachBottomSheet$lambda$14;
            default:
                attachFullscreen$lambda$5 = InWindowPaywallHost.attachFullscreen$lambda$5(view, hq1Var);
                return attachFullscreen$lambda$5;
        }
    }

    @Override // defpackage.d20
    public c30 a(MainActivity mainActivity, String str) {
        switch (this.p) {
            case 2:
                c30 c30Var = new c30(mainActivity, str);
                c30Var.G(0.003f, 0.0038f, 1.0f, 1.0f);
                c30Var.R();
                c30Var.W(xm0.b);
                c30Var.U();
                c30Var.X("grain", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3.0f, 0.5f);
                c30Var.N();
                c30Var.D0.g(new k20("dot_crawl", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, false));
                c30Var.J();
                c30Var.I(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.0f, 0.1f);
                c30Var.H();
                c30Var.V();
                return c30Var;
            default:
                c30 c30Var2 = new c30(mainActivity, str);
                c30Var2.X("size", 0.45f, 1.4f, 0.87f);
                c30Var2.D0.g(new k20("motion", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, true));
                c30Var2.X("motion_strength", UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 2.0f, 1.3f);
                c30Var2.K();
                c30Var2.R();
                c30Var2.U();
                c30Var2.F(0.12f, 0.1f);
                c30Var2.i0.a("$E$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");
                c30Var2.V();
                return c30Var2;
        }
    }
}
