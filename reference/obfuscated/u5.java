package defpackage;

import android.app.Activity;
import android.view.KeyEvent;
import android.view.MotionEvent;
import com.google.android.play.core.review.ReviewManager;
import com.google.firebase.sessions.UuidGenerator;
import com.superwall.sdk.analytics.DeviceClassifier;
import com.superwall.sdk.billing.GoogleBillingWrapper;
import com.superwall.sdk.debug.localizations.SWLocalizationActivity;
import com.superwall.sdk.dependencies.DependencyContainer;
import com.superwall.sdk.game.PublicGameControllerKt;
import com.superwall.sdk.misc.CurrentActivityTracker;
import com.superwall.sdk.paywall.manager.PaywallManager;
import com.superwall.sdk.paywall.manager.PaywallViewRegistry;
import com.superwall.sdk.paywall.presentation.internal.DefaultGetPaywallComponentsFactory;
import com.superwall.sdk.paywall.view.InWindowPaywallHost;
import com.superwall.sdk.permissions.PermissionRequestActivityKt;
import com.superwall.sdk.review.ReviewManagerImpl;
import com.superwall.sdk.web.RedemptionStoreProduct;
import com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer;
import com.unity3d.ads.core.data.datasource.AndroidAdQualityVersionDataSource;
import com.unity3d.ads.core.data.datasource.AndroidGoogleAppIdDataSource;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.AndroidDiagnosticEventRepository;
import com.unity3d.ads.core.data.repository.AndroidMediationRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.AndroidGetClientInfo;
import com.unity3d.ads.core.domain.AndroidGetInitModuleListeners;
import com.unity3d.ads.core.domain.AndroidGetIsAdActivity;
import com.unity3d.ads.core.domain.CommonInitAwaitingGetHeaderBiddingToken;
import com.unity3d.ads.core.domain.adquality.AndroidInitializeAdQuality;
import com.unity3d.ads.core.domain.capability.AndroidGatherQuickCapabilities;
import gatewayprotocol.v1.ClientInfoOuterClass;
import gatewayprotocol.v1.InitializationRequestOuterClass;
import java.util.Date;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u5 implements d80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;

    public /* synthetic */ u5(Object obj, int i) {
        this.p = i;
        this.q = obj;
    }

    @Override // defpackage.d80
    public final Object invoke() {
        String cachedVersion_delegate$lambda$4$lambda$1;
        String cachedVersion_delegate$lambda$4$lambda$2;
        String cachedVersion_delegate$lambda$4$lambda$3;
        String cachedVersion_delegate$lambda$4;
        ak1 configure$lambda$9;
        AdObject adObject_delegate$lambda$1;
        InitializationRequestOuterClass.QuickCapabilities.Android capabilities_delegate$lambda$2;
        ClientInfoOuterClass.ClientInfo baseClientInfo_delegate$lambda$2;
        List discover;
        List activities_delegate$lambda$1;
        String googleAppId_delegate$lambda$3;
        String reportLoadFailure$lambda$3;
        ClientInfoOuterClass.MediationProvider _get_mediationProvider_$lambda$0;
        ak1 ak1Var;
        int headerBiddingTokenCounter;
        Activity presenterIfNecessary$lambda$0;
        CurrentActivityTracker _init_$lambda$5;
        List videoCodecs_delegate$lambda$1;
        ak1 startConnectionOnMainThread$lambda$6;
        boolean onBackPressed$lambda$28;
        PaywallViewRegistry viewRegistry_delegate$lambda$0;
        ak1 requestPermissionFrom$lambda$1;
        ak1 dispatchMotionEvent$lambda$1;
        ak1 dispatchKeyEvent$lambda$0;
        Date trialPeriodEndDate_delegate$lambda$0;
        ReviewManager playReviewManager_delegate$lambda$0;
        List allRowModels_delegate$lambda$0;
        int i = this.p;
        Object obj = this.q;
        switch (i) {
            case 0:
                cachedVersion_delegate$lambda$4$lambda$1 = AndroidAdQualityVersionDataSource.cachedVersion_delegate$lambda$4$lambda$1((NoClassDefFoundError) obj);
                return cachedVersion_delegate$lambda$4$lambda$1;
            case 1:
                cachedVersion_delegate$lambda$4$lambda$2 = AndroidAdQualityVersionDataSource.cachedVersion_delegate$lambda$4$lambda$2((ClassNotFoundException) obj);
                return cachedVersion_delegate$lambda$4$lambda$2;
            case 2:
                cachedVersion_delegate$lambda$4$lambda$3 = AndroidAdQualityVersionDataSource.cachedVersion_delegate$lambda$4$lambda$3((NoSuchMethodError) obj);
                return cachedVersion_delegate$lambda$4$lambda$3;
            case 3:
                cachedVersion_delegate$lambda$4 = AndroidAdQualityVersionDataSource.cachedVersion_delegate$lambda$4((AndroidAdQualityVersionDataSource) obj);
                return cachedVersion_delegate$lambda$4;
            case 4:
                configure$lambda$9 = AndroidDiagnosticEventRepository.configure$lambda$9((AndroidDiagnosticEventRepository) obj);
                return configure$lambda$9;
            case 5:
                adObject_delegate$lambda$1 = AndroidFullscreenWebViewAdPlayer.adObject_delegate$lambda$1((AndroidFullscreenWebViewAdPlayer) obj);
                return adObject_delegate$lambda$1;
            case 6:
                capabilities_delegate$lambda$2 = AndroidGatherQuickCapabilities.capabilities_delegate$lambda$2((AndroidGatherQuickCapabilities) obj);
                return capabilities_delegate$lambda$2;
            case 7:
                baseClientInfo_delegate$lambda$2 = AndroidGetClientInfo.baseClientInfo_delegate$lambda$2((AndroidGetClientInfo) obj);
                return baseClientInfo_delegate$lambda$2;
            case 8:
                discover = ((AndroidGetInitModuleListeners) obj).discover();
                return discover;
            case 9:
                activities_delegate$lambda$1 = AndroidGetIsAdActivity.activities_delegate$lambda$1((AndroidGetIsAdActivity) obj);
                return activities_delegate$lambda$1;
            case 10:
                googleAppId_delegate$lambda$3 = AndroidGoogleAppIdDataSource.googleAppId_delegate$lambda$3((AndroidGoogleAppIdDataSource) obj);
                return googleAppId_delegate$lambda$3;
            case 11:
                reportLoadFailure$lambda$3 = AndroidInitializeAdQuality.reportLoadFailure$lambda$3((Throwable) obj);
                return reportLoadFailure$lambda$3;
            case 12:
                _get_mediationProvider_$lambda$0 = AndroidMediationRepository._get_mediationProvider_$lambda$0((AndroidMediationRepository) obj);
                return _get_mediationProvider_$lambda$0;
            case 13:
                Object[] objArr = (Object[]) obj;
                objArr.getClass();
                return new b0(objArr);
            case 14:
                ak1Var = CommonInitAwaitingGetHeaderBiddingToken.tokenFailure$lambda$4((CommonInitAwaitingGetHeaderBiddingToken) obj);
                return ak1Var;
            case 15:
                headerBiddingTokenCounter = ((SessionRepository) obj).getHeaderBiddingTokenCounter();
                return Integer.valueOf(headerBiddingTokenCounter);
            case 16:
                presenterIfNecessary$lambda$0 = DefaultGetPaywallComponentsFactory.getPresenterIfNecessary$lambda$0((DefaultGetPaywallComponentsFactory) obj);
                return presenterIfNecessary$lambda$0;
            case 17:
                _init_$lambda$5 = DependencyContainer._init_$lambda$5((CurrentActivityTracker) obj);
                return _init_$lambda$5;
            case 18:
                videoCodecs_delegate$lambda$1 = DeviceClassifier.videoCodecs_delegate$lambda$1((DeviceClassifier) obj);
                return videoCodecs_delegate$lambda$1;
            case 19:
                startConnectionOnMainThread$lambda$6 = GoogleBillingWrapper.startConnectionOnMainThread$lambda$6((GoogleBillingWrapper) obj);
                return startConnectionOnMainThread$lambda$6;
            case 20:
                onBackPressed$lambda$28 = InWindowPaywallHost.onBackPressed$lambda$28((InWindowPaywallHost) obj);
                return Boolean.valueOf(onBackPressed$lambda$28);
            case 21:
                viewRegistry_delegate$lambda$0 = PaywallManager.viewRegistry_delegate$lambda$0((PaywallManager) obj);
                return viewRegistry_delegate$lambda$0;
            case 22:
                requestPermissionFrom$lambda$1 = PermissionRequestActivityKt.requestPermissionFrom$lambda$1((w11) obj);
                return requestPermissionFrom$lambda$1;
            case 23:
                tw0 tw0Var = (tw0) obj;
                c71 M = ef0.M("kotlinx.serialization.Polymorphic", sw0.s, new a71[0], new rw0(tw0Var, 1));
                ji0 ji0Var = tw0Var.a;
                ji0Var.getClass();
                return new ln(M, ji0Var);
            case 24:
                return ((UuidGenerator) obj).next().toString();
            case 25:
                dispatchMotionEvent$lambda$1 = PublicGameControllerKt.dispatchMotionEvent$lambda$1((MotionEvent) obj);
                return dispatchMotionEvent$lambda$1;
            case 26:
                dispatchKeyEvent$lambda$0 = PublicGameControllerKt.dispatchKeyEvent$lambda$0((KeyEvent) obj);
                return dispatchKeyEvent$lambda$0;
            case 27:
                trialPeriodEndDate_delegate$lambda$0 = RedemptionStoreProduct.trialPeriodEndDate_delegate$lambda$0((RedemptionStoreProduct) obj);
                return trialPeriodEndDate_delegate$lambda$0;
            case 28:
                playReviewManager_delegate$lambda$0 = ReviewManagerImpl.playReviewManager_delegate$lambda$0((ReviewManagerImpl) obj);
                return playReviewManager_delegate$lambda$0;
            default:
                allRowModels_delegate$lambda$0 = SWLocalizationActivity.allRowModels_delegate$lambda$0((SWLocalizationActivity) obj);
                return allRowModels_delegate$lambda$0;
        }
    }
}
