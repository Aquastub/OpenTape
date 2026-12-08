package defpackage;

import android.content.ClipData;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.Log;
import android.view.View;
import com.android.billingclient.api.AcknowledgePurchaseResponseListener;
import com.android.billingclient.api.BillingResult;
import com.android.billingclient.api.ConsumeResponseListener;
import com.android.billingclient.api.ProductDetailsResponseListener;
import com.android.billingclient.api.QueryProductDetailsResult;
import com.google.android.datatransport.runtime.TransportContext;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.Uploader;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.WorkInitializer;
import com.google.android.datatransport.runtime.synchronization.SynchronizationGuard;
import com.google.android.gms.ads.OnUserEarnedRewardListener;
import com.google.android.gms.tasks.Continuation;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.analytics.connector.AnalyticsConnector;
import com.google.firebase.components.ComponentContainer;
import com.google.firebase.components.ComponentFactory;
import com.google.firebase.crashlytics.AnalyticsDeferredProxy;
import com.google.firebase.crashlytics.CrashlyticsRegistrar;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponent;
import com.google.firebase.crashlytics.internal.CrashlyticsNativeComponentDeferredProxy;
import com.google.firebase.crashlytics.internal.CrashlyticsRemoteConfigListener;
import com.google.firebase.crashlytics.internal.DevelopmentPlatformProvider;
import com.google.firebase.crashlytics.internal.Logger;
import com.google.firebase.crashlytics.internal.RemoteConfigDeferredProxy;
import com.google.firebase.crashlytics.internal.common.AppData;
import com.google.firebase.crashlytics.internal.common.BuildIdInfo;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import com.google.firebase.crashlytics.internal.common.CrashlyticsAppQualitySessionsSubscriber;
import com.google.firebase.crashlytics.internal.common.CrashlyticsCore;
import com.google.firebase.crashlytics.internal.common.DataCollectionArbiter;
import com.google.firebase.crashlytics.internal.common.IdManager;
import com.google.firebase.crashlytics.internal.common.Utils;
import com.google.firebase.crashlytics.internal.concurrency.CrashlyticsWorkers;
import com.google.firebase.crashlytics.internal.network.HttpRequestFactory;
import com.google.firebase.crashlytics.internal.persistence.FileStore;
import com.google.firebase.crashlytics.internal.settings.SettingsController;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import com.google.firebase.installations.FirebaseInstallationsApi;
import com.google.firebase.remoteconfig.internal.ConfigFetchHandler;
import com.google.firebase.remoteconfig.interop.FirebaseRemoteConfigInterop;
import com.google.firebase.sessions.api.FirebaseSessionsDependencies;
import com.owner.tapee.Onboarding.OnboardingActivity;
import com.owner.tapee.SettingsActivity;
import com.owner.tapee.TapeeApp;
import com.superwall.sdk.billing.BillingClientUseCase;
import com.superwall.sdk.billing.ConsumePurchaseUseCase;
import com.superwall.sdk.billing.QueryProductDetailsUseCase;
import com.superwall.sdk.customercenter.CustomerCenterActivity;
import com.superwall.sdk.paywall.view.PaywallView;
import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n4 implements OnUserEarnedRewardListener, OnSuccessListener, bu0, AcknowledgePurchaseResponseListener, v1, SuccessContinuation, ConsumeResponseListener, Deferred.DeferredHandler, ComponentFactory, Continuation, rh, a3, ProductDetailsResponseListener, th, SynchronizationGuard.CriticalSection, vc1 {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;

    public /* synthetic */ n4(Object obj, int i) {
        this.p = i;
        this.q = obj;
    }

    @Override // defpackage.th
    public void a(String str, String str2) {
        SettingsActivity settingsActivity = (SettingsActivity) this.q;
        int i = SettingsActivity.s;
        TapeeApp.v.R(str);
        settingsActivity.q.run();
        gl glVar = settingsActivity.r;
        if (glVar != null) {
            glVar.run();
        }
    }

    @Override // defpackage.vc1
    public wc1 b(ms msVar) {
        Context context = (Context) this.q;
        context.getClass();
        String str = (String) msVar.e;
        mh mhVar = (mh) msVar.f;
        mhVar.getClass();
        if (str != null && str.length() != 0) {
            return new y70(context, str, mhVar, true, true);
        }
        t0.k("Must set a non-null database name to a configuration that uses the no backup directory.");
        return null;
    }

    @Override // com.google.firebase.components.ComponentFactory
    public Object c(ComponentContainer componentContainer) {
        long j;
        IdManager idManager;
        IOException iOException;
        FirebaseCrashlytics firebaseCrashlytics;
        String num;
        long longVersionCode;
        CrashlyticsRegistrar crashlyticsRegistrar = (CrashlyticsRegistrar) this.q;
        int i = CrashlyticsRegistrar.d;
        long currentTimeMillis = System.currentTimeMillis();
        FirebaseApp firebaseApp = (FirebaseApp) componentContainer.a(FirebaseApp.class);
        FirebaseInstallationsApi firebaseInstallationsApi = (FirebaseInstallationsApi) componentContainer.a(FirebaseInstallationsApi.class);
        Deferred i2 = componentContainer.i(CrashlyticsNativeComponent.class);
        Deferred i3 = componentContainer.i(AnalyticsConnector.class);
        Deferred i4 = componentContainer.i(FirebaseRemoteConfigInterop.class);
        ExecutorService executorService = (ExecutorService) componentContainer.e(crashlyticsRegistrar.a);
        ExecutorService executorService2 = (ExecutorService) componentContainer.e(crashlyticsRegistrar.b);
        ExecutorService executorService3 = (ExecutorService) componentContainer.e(crashlyticsRegistrar.c);
        firebaseApp.a();
        Context context = firebaseApp.a;
        String packageName = context.getPackageName();
        Logger logger = Logger.a;
        logger.d("Initializing Firebase Crashlytics 21.0.0 for " + packageName);
        CrashlyticsWorkers crashlyticsWorkers = new CrashlyticsWorkers(executorService, executorService2);
        FileStore fileStore = new FileStore(context);
        DataCollectionArbiter dataCollectionArbiter = new DataCollectionArbiter(firebaseApp);
        IdManager idManager2 = new IdManager(context, packageName, firebaseInstallationsApi, dataCollectionArbiter);
        CrashlyticsNativeComponentDeferredProxy crashlyticsNativeComponentDeferredProxy = new CrashlyticsNativeComponentDeferredProxy(i2);
        AnalyticsDeferredProxy analyticsDeferredProxy = new AnalyticsDeferredProxy(i3);
        CrashlyticsAppQualitySessionsSubscriber crashlyticsAppQualitySessionsSubscriber = new CrashlyticsAppQualitySessionsSubscriber(dataCollectionArbiter, fileStore);
        FirebaseSessionsDependencies.d(crashlyticsAppQualitySessionsSubscriber);
        IdManager idManager3 = idManager2;
        CrashlyticsCore crashlyticsCore = new CrashlyticsCore(firebaseApp, idManager3, crashlyticsNativeComponentDeferredProxy, dataCollectionArbiter, new q5(analyticsDeferredProxy), new q5(analyticsDeferredProxy), fileStore, crashlyticsAppQualitySessionsSubscriber, new RemoteConfigDeferredProxy(i4), crashlyticsWorkers);
        firebaseApp.a();
        String str = firebaseApp.c.b;
        int e = CommonUtils.e(context, "com.google.firebase.crashlytics.mapping_file_id", "string");
        if (e == 0) {
            e = CommonUtils.e(context, "com.crashlytics.android.build_id", "string");
        }
        String string = e != 0 ? context.getResources().getString(e) : null;
        ArrayList arrayList = new ArrayList();
        int e2 = CommonUtils.e(context, "com.google.firebase.crashlytics.build_ids_lib", "array");
        int e3 = CommonUtils.e(context, "com.google.firebase.crashlytics.build_ids_arch", "array");
        int e4 = CommonUtils.e(context, "com.google.firebase.crashlytics.build_ids_build_id", "array");
        if (e2 == 0 || e3 == 0 || e4 == 0) {
            j = currentTimeMillis;
            idManager = idManager3;
            iOException = null;
            logger.b(String.format("Could not find resources: %d %d %d", Integer.valueOf(e2), Integer.valueOf(e3), Integer.valueOf(e4)), null);
        } else {
            String[] stringArray = context.getResources().getStringArray(e2);
            String[] stringArray2 = context.getResources().getStringArray(e3);
            String[] stringArray3 = context.getResources().getStringArray(e4);
            if (stringArray.length == stringArray3.length && stringArray2.length == stringArray3.length) {
                int i5 = 0;
                while (i5 < stringArray3.length) {
                    arrayList.add(new BuildIdInfo(stringArray[i5], stringArray2[i5], stringArray3[i5]));
                    i5++;
                    idManager3 = idManager3;
                    currentTimeMillis = currentTimeMillis;
                }
                j = currentTimeMillis;
                idManager = idManager3;
                iOException = null;
            } else {
                j = currentTimeMillis;
                idManager = idManager3;
                iOException = null;
                logger.b(String.format("Lengths did not match: %d %d %d", Integer.valueOf(stringArray.length), Integer.valueOf(stringArray2.length), Integer.valueOf(stringArray3.length)), null);
            }
        }
        logger.b("Mapping file ID is: " + string, iOException);
        int size = arrayList.size();
        int i6 = 0;
        while (i6 < size) {
            Object obj = arrayList.get(i6);
            i6++;
            BuildIdInfo buildIdInfo = (BuildIdInfo) obj;
            String str2 = buildIdInfo.a;
            String str3 = buildIdInfo.b;
            String str4 = buildIdInfo.c;
            StringBuilder w = fo.w("Build id for ", str2, " on ", str3, ": ");
            w.append(str4);
            logger.b(w.toString(), null);
        }
        DevelopmentPlatformProvider developmentPlatformProvider = new DevelopmentPlatformProvider(context);
        try {
            String packageName2 = context.getPackageName();
            String d = idManager.d();
            int i7 = 0;
            PackageInfo packageInfo = context.getPackageManager().getPackageInfo(packageName2, 0);
            if (Build.VERSION.SDK_INT >= 28) {
                longVersionCode = packageInfo.getLongVersionCode();
                num = Long.toString(longVersionCode);
            } else {
                num = Integer.toString(packageInfo.versionCode);
            }
            String str5 = num;
            String str6 = packageInfo.versionName;
            if (str6 == null) {
                str6 = "0.0";
            }
            String str7 = str6;
            AppData appData = new AppData(str, string, arrayList, d, packageName2, str5, str7, developmentPlatformProvider);
            logger.e("Installer package name is: " + d);
            SettingsController a = SettingsController.a(context, str, idManager, new HttpRequestFactory(), str5, str7, fileStore, dataCollectionArbiter);
            a.e(crashlyticsWorkers).e(executorService3, new b20(10));
            if (crashlyticsCore.d(appData, a)) {
                crashlyticsCore.o.a.a(new jp(crashlyticsCore, a, i7));
            }
            firebaseCrashlytics = new FirebaseCrashlytics(crashlyticsCore);
        } catch (PackageManager.NameNotFoundException e5) {
            logger.c("Error retrieving app package info.", e5);
            firebaseCrashlytics = null;
        }
        long currentTimeMillis2 = System.currentTimeMillis() - j;
        if (currentTimeMillis2 > 16) {
            logger.b("Initializing Crashlytics blocked main for " + currentTimeMillis2 + " ms", null);
        }
        return firebaseCrashlytics;
    }

    @Override // com.google.android.gms.ads.OnUserEarnedRewardListener
    public void d() {
        ((AtomicBoolean) this.q).set(true);
    }

    @Override // com.google.android.gms.tasks.SuccessContinuation
    public Task e(Object obj) {
        return Tasks.e((ConfigFetchHandler.FetchResponse) this.q);
    }

    @Override // com.google.android.gms.tasks.Continuation
    public Object f(Task task) {
        int i = this.p;
        Object obj = this.q;
        switch (i) {
            case 9:
                return (Task) ((Callable) obj).call();
            case 10:
                ((Runnable) obj).run();
                return Tasks.e(null);
            default:
                ExecutorService executorService = Utils.a;
                ((CountDownLatch) obj).countDown();
                return null;
        }
    }

    @Override // com.google.firebase.inject.Deferred.DeferredHandler
    public void g(Provider provider) {
        int i = this.p;
        Logger logger = Logger.a;
        Object obj = this.q;
        switch (i) {
            case 7:
                logger.b("Crashlytics native component now available.", null);
                ((CrashlyticsNativeComponentDeferredProxy) obj).b.set((CrashlyticsNativeComponent) provider.get());
                break;
            default:
                ((FirebaseRemoteConfigInterop) provider.get()).a((CrashlyticsRemoteConfigListener) obj);
                logger.b("Registering RemoteConfig Rollouts subscriber", null);
                break;
        }
    }

    @Override // com.google.android.datatransport.runtime.synchronization.SynchronizationGuard.CriticalSection
    public Object h() {
        int i = this.p;
        Object obj = this.q;
        switch (i) {
            case 21:
                break;
            case 22:
                break;
            case 23:
                ((Uploader) obj).i.g();
                break;
            default:
                WorkInitializer workInitializer = (WorkInitializer) obj;
                Iterator it = workInitializer.b.z().iterator();
                while (it.hasNext()) {
                    workInitializer.c.a((TransportContext) it.next(), 1);
                }
                break;
        }
        return null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0017, code lost:
    
        if (r0 == false) goto L19;
     */
    @Override // defpackage.v1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean i(android.view.View r6) {
        /*
            r5 = this;
            java.lang.Object r5 = r5.q
            com.google.android.material.bottomsheet.BottomSheetDragHandleView r5 = (com.google.android.material.bottomsheet.BottomSheetDragHandleView) r5
            int r6 = com.google.android.material.bottomsheet.BottomSheetDragHandleView.w
            boolean r6 = r5.u
            if (r6 != 0) goto Lc
            r5 = 0
            return r5
        Lc:
            com.google.android.material.bottomsheet.BottomSheetBehavior r6 = r5.s
            boolean r0 = r6.q
            int r1 = r6.a0
            r2 = 6
            r3 = 3
            r4 = 4
            if (r1 != r4) goto L1a
            if (r0 != 0) goto L27
            goto L28
        L1a:
            if (r1 != r3) goto L21
            if (r0 != 0) goto L1f
            goto L28
        L1f:
            r2 = r4
            goto L28
        L21:
            boolean r5 = r5.v
            if (r5 == 0) goto L26
            goto L27
        L26:
            r3 = r4
        L27:
            r2 = r3
        L28:
            r6.d(r2)
            r5 = 1
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.n4.i(android.view.View):boolean");
    }

    @Override // defpackage.rh
    public boolean j(String str) {
        String str2 = (String) this.q;
        f20 c = j20.c(str2);
        return (c == null || str == null || !str.equals(c.f) || !dy0.e(str2)) && dy0.c(str);
    }

    public boolean k(u70 u70Var, int i, Bundle bundle) {
        gn gnVar;
        g8 g8Var = (g8) this.q;
        int i2 = Build.VERSION.SDK_INT;
        if (i2 >= 25 && (i & 1) != 0) {
            try {
                ((he0) u70Var.q).c();
                Parcelable parcelable = (Parcelable) ((he0) u70Var.q).a();
                bundle = bundle == null ? new Bundle() : new Bundle(bundle);
                bundle.putParcelable("androidx.core.view.extra.INPUT_CONTENT_INFO", parcelable);
            } catch (Exception e) {
                Log.w("InputConnectionCompat", "Can't insert content from IME; requestPermission() failed", e);
                return false;
            }
        }
        he0 he0Var = (he0) u70Var.q;
        ClipData clipData = new ClipData(he0Var.getDescription(), new ClipData.Item(he0Var.b()));
        if (i2 >= 31) {
            gnVar = new io1(clipData, 2);
        } else {
            hn hnVar = new hn();
            hnVar.q = clipData;
            hnVar.r = 2;
            gnVar = hnVar;
        }
        gnVar.d(he0Var.d());
        gnVar.setExtras(bundle);
        return pm1.i(g8Var, gnVar.build()) == null;
    }

    @Override // com.android.billingclient.api.AcknowledgePurchaseResponseListener
    public void onAcknowledgePurchaseResponse(BillingResult billingResult) {
        gc gcVar = (gc) this.q;
        billingResult.getClass();
        gc.f(gcVar, billingResult.getResponseCode() == 0 ? bc.z : bc.A, billingResult.getDebugMessage(), Integer.valueOf(billingResult.getResponseCode()), 8);
    }

    @Override // defpackage.a3
    public void onActivityResult(Object obj) {
        int i = this.p;
        Object obj2 = this.q;
        switch (i) {
            case 16:
                OnboardingActivity onboardingActivity = (OnboardingActivity) obj2;
                Map map = (Map) obj;
                HashSet hashSet = onboardingActivity.H;
                onboardingActivity.I = false;
                for (String str : map.keySet()) {
                    boolean m = onboardingActivity.m(str);
                    HashSet hashSet2 = onboardingActivity.G;
                    if (m) {
                        hashSet2.remove(str);
                        hashSet.remove(str);
                        p5.c("granted", str);
                    } else {
                        hashSet2.add(str);
                        boolean shouldShowRequestPermissionRationale = onboardingActivity.shouldShowRequestPermissionRationale(str);
                        if (shouldShowRequestPermissionRationale) {
                            hashSet.remove(str);
                        } else {
                            hashSet.add(str);
                        }
                        p5.c(!shouldShowRequestPermissionRationale ? "blocked" : "denied", str);
                    }
                }
                vu0 h = onboardingActivity.h();
                vu0 vu0Var = vu0.PERMISSIONS;
                if (h == vu0Var) {
                    onboardingActivity.r(map.keySet());
                    if (OnboardingActivity.l(onboardingActivity)) {
                        onboardingActivity.f();
                        break;
                    } else {
                        onboardingActivity.g(vu0Var);
                        break;
                    }
                }
                break;
            default:
                ((PaywallView) obj2).onCheckoutClosed$superwall_release(((Integer) obj).intValue());
                break;
        }
    }

    @Override // com.android.billingclient.api.ConsumeResponseListener
    public void onConsumeResponse(BillingResult billingResult, String str) {
        ConsumePurchaseUseCase.executeAsync$lambda$1$lambda$0((ConsumePurchaseUseCase) this.q, billingResult, str);
    }

    @Override // com.android.billingclient.api.ProductDetailsResponseListener
    public void onProductDetailsResponse(BillingResult billingResult, QueryProductDetailsResult queryProductDetailsResult) {
        BillingClientUseCase.processResult$default((QueryProductDetailsUseCase) this.q, billingResult, queryProductDetailsResult, null, null, 12, null);
    }

    @Override // com.google.android.gms.tasks.OnSuccessListener
    public void onSuccess(Object obj) {
        ((c) this.q).invoke(obj);
    }

    @Override // defpackage.bu0
    public hq1 q(View view, hq1 hq1Var) {
        hq1 applySafeAreaInsets$lambda$6;
        hq1 buildLayout$lambda$7;
        int i = this.p;
        Object obj = this.q;
        switch (i) {
            case 2:
                applySafeAreaInsets$lambda$6 = AndroidWebViewContainer.applySafeAreaInsets$lambda$6((AndroidWebViewContainer) obj, view, hq1Var);
                return applySafeAreaInsets$lambda$6;
            default:
                buildLayout$lambda$7 = CustomerCenterActivity.buildLayout$lambda$7((CustomerCenterActivity) obj, view, hq1Var);
                return buildLayout$lambda$7;
        }
    }
}
