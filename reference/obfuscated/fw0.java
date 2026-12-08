package defpackage;

import android.view.View;
import com.android.billingclient.api.ProductDetails;
import com.superwall.sdk.billing.QueryProductDetailsUseCase;
import com.superwall.sdk.misc.String_SHA256Kt;
import com.superwall.sdk.misc.Task_RetryingKt;
import com.superwall.sdk.network.RequestExecutor;
import com.superwall.sdk.network.SubscriptionService;
import com.superwall.sdk.network.URLQueryItem;
import com.superwall.sdk.paywall.view.PaywallViewState;
import com.superwall.sdk.paywall.view.SuperwallPaywallActivity;
import com.superwall.sdk.paywall.view.webview.PaywallWebUI;
import com.superwall.sdk.paywall.view.webview.SWWebView;
import com.superwall.sdk.paywall.view.webview.WebviewError;
import com.superwall.sdk.store.abstractions.transactions.StoreTransaction;
import com.unity3d.services.core.di.ServiceProvider;
import com.unity3d.services.core.di.ServicesRegistry;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fw0 implements o80 {
    public final /* synthetic */ int p;

    public /* synthetic */ fw0(int i) {
        this.p = i;
    }

    @Override // defpackage.o80
    public final Object invoke(Object obj) {
        PaywallViewState _init_$lambda$0;
        PaywallViewState _init_$lambda$02;
        PaywallViewState _init_$lambda$03;
        PaywallViewState _init_$lambda$04;
        PaywallViewState _init_$lambda$05;
        PaywallViewState _init_$lambda$06;
        PaywallViewState _init_$lambda$07;
        PaywallViewState _init_$lambda$08;
        PaywallViewState _init_$lambda$09;
        PaywallViewState _init_$lambda$010;
        PaywallViewState _init_$lambda$011;
        PaywallViewState _init_$lambda$012;
        PaywallViewState _init_$lambda$013;
        PaywallViewState _init_$lambda$014;
        PaywallViewState _init_$lambda$015;
        PaywallViewState _init_$lambda$016;
        ak1 ak1Var;
        CharSequence onOk$lambda$2;
        CharSequence buildRequest$lambda$1;
        ak1 onLoadFailed$lambda$4;
        ak1 initialize$lambda$246;
        ak1 dictionary$lambda$0;
        CharSequence sha256Hex$lambda$0;
        ak1 json$lambda$0;
        ak1 applyFullscreenEdgeToEdge$lambda$7;
        ak1 onResume$lambda$23;
        ak1 onDestroy$lambda$27;
        ak1 restorePaywallViewAfterCleanup$lambda$29;
        long retryOrNull$lambda$0;
        switch (this.p) {
            case 0:
                _init_$lambda$0 = PaywallViewState.Updates.CallbackInvoked._init_$lambda$0((PaywallViewState) obj);
                return _init_$lambda$0;
            case 1:
                _init_$lambda$02 = PaywallViewState.Updates.CleanupAfterDestroy._init_$lambda$0((PaywallViewState) obj);
                return _init_$lambda$02;
            case 2:
                _init_$lambda$03 = PaywallViewState.Updates.ClearStatePublisher._init_$lambda$0((PaywallViewState) obj);
                return _init_$lambda$03;
            case 3:
                _init_$lambda$04 = PaywallViewState.Updates.ClearUnsavedOccurrence._init_$lambda$0((PaywallViewState) obj);
                return _init_$lambda$04;
            case 4:
                _init_$lambda$05 = PaywallViewState.Updates.ClearViewCreatedCompletion._init_$lambda$0((PaywallViewState) obj);
                return _init_$lambda$05;
            case 5:
                _init_$lambda$06 = PaywallViewState.Updates.CrashRetry._init_$lambda$0((PaywallViewState) obj);
                return _init_$lambda$06;
            case 6:
                _init_$lambda$07 = PaywallViewState.Updates.PresentationWillBegin._init_$lambda$0((PaywallViewState) obj);
                return _init_$lambda$07;
            case 7:
                _init_$lambda$08 = PaywallViewState.Updates.ResetCrashRetry._init_$lambda$0((PaywallViewState) obj);
                return _init_$lambda$08;
            case 8:
                _init_$lambda$09 = PaywallViewState.Updates.ResetPresentationPreparations._init_$lambda$0((PaywallViewState) obj);
                return _init_$lambda$09;
            case 9:
                _init_$lambda$010 = PaywallViewState.Updates.SetLastOpen._init_$lambda$0((PaywallViewState) obj);
                return _init_$lambda$010;
            case 10:
                _init_$lambda$011 = PaywallViewState.Updates.SetPresentedAndFinished._init_$lambda$0((PaywallViewState) obj);
                return _init_$lambda$011;
            case 11:
                _init_$lambda$012 = PaywallViewState.Updates.ShimmerEnded._init_$lambda$0((PaywallViewState) obj);
                return _init_$lambda$012;
            case 12:
                _init_$lambda$013 = PaywallViewState.Updates.ShimmerStarted._init_$lambda$0((PaywallViewState) obj);
                return _init_$lambda$013;
            case 13:
                _init_$lambda$014 = PaywallViewState.Updates.WebLoadingExhausted._init_$lambda$0((PaywallViewState) obj);
                return _init_$lambda$014;
            case 14:
                _init_$lambda$015 = PaywallViewState.Updates.WebLoadingFailed._init_$lambda$0((PaywallViewState) obj);
                return _init_$lambda$015;
            case 15:
                _init_$lambda$016 = PaywallViewState.Updates.WebLoadingStarted._init_$lambda$0((PaywallViewState) obj);
                return _init_$lambda$016;
            case 16:
                ak1Var = PaywallWebUI.DefaultImpls.setup_I6ILcro$lambda$0((WebviewError) obj);
                return ak1Var;
            case 17:
                onOk$lambda$2 = QueryProductDetailsUseCase.onOk$lambda$2((ProductDetails) obj);
                return onOk$lambda$2;
            case 18:
                buildRequest$lambda$1 = RequestExecutor.buildRequest$lambda$1((URLQueryItem) obj);
                return buildRequest$lambda$1;
            case 19:
                onLoadFailed$lambda$4 = SWWebView.onLoadFailed$lambda$4((WebviewError) obj);
                return onLoadFailed$lambda$4;
            case 20:
                obj.getClass();
                return Integer.valueOf(uz0.q.c(2147418112) + 65536);
            case 21:
                initialize$lambda$246 = ServiceProvider.initialize$lambda$246((ServicesRegistry) obj);
                return initialize$lambda$246;
            case 22:
                dictionary$lambda$0 = StoreTransaction.toDictionary$lambda$0((vg0) obj);
                return dictionary$lambda$0;
            case 23:
                sha256Hex$lambda$0 = String_SHA256Kt.sha256Hex$lambda$0(((Byte) obj).byteValue());
                return sha256Hex$lambda$0;
            case 24:
                json$lambda$0 = SubscriptionService.json$lambda$0((vg0) obj);
                return json$lambda$0;
            case 25:
                applyFullscreenEdgeToEdge$lambda$7 = SuperwallPaywallActivity.applyFullscreenEdgeToEdge$lambda$7((View) obj);
                return applyFullscreenEdgeToEdge$lambda$7;
            case 26:
                onResume$lambda$23 = SuperwallPaywallActivity.onResume$lambda$23((View) obj);
                return onResume$lambda$23;
            case 27:
                onDestroy$lambda$27 = SuperwallPaywallActivity.onDestroy$lambda$27((Throwable) obj);
                return onDestroy$lambda$27;
            case 28:
                restorePaywallViewAfterCleanup$lambda$29 = SuperwallPaywallActivity.restorePaywallViewAfterCleanup$lambda$29((Throwable) obj);
                return restorePaywallViewAfterCleanup$lambda$29;
            default:
                retryOrNull$lambda$0 = Task_RetryingKt.retryOrNull$lambda$0(((Integer) obj).intValue());
                return Long.valueOf(retryOrNull$lambda$0);
        }
    }
}
