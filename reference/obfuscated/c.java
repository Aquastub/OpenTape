package defpackage;

import android.os.Bundle;
import android.util.Log;
import com.android.billingclient.api.BillingClient;
import com.google.android.gms.appset.AppSetIdInfo;
import com.google.firebase.sessions.SessionData;
import com.google.firebase.sessions.SessionDataSerializer;
import com.superwall.sdk.billing.BillingClientUseCase;
import com.superwall.sdk.billing.BillingError;
import com.superwall.sdk.billing.ConsumePurchaseUseCase;
import com.superwall.sdk.billing.GoogleBillingWrapper;
import com.superwall.sdk.config.ConfigState;
import com.superwall.sdk.contrib.threeteen.AmountFormats;
import com.superwall.sdk.debug.DebugView;
import com.superwall.sdk.models.config.Config;
import com.superwall.sdk.models.customer.CustomerInfo;
import com.superwall.sdk.models.paywall.Paywall;
import com.superwall.sdk.paywall.presentation.rule_logic.cel.ASTEvaluatorKt;
import com.superwall.sdk.paywall.presentation.rule_logic.cel.models.ast.CELExpression;
import com.superwall.sdk.paywall.view.InWindowPaywallHost;
import com.superwall.sdk.paywall.view.PaywallViewState;
import com.superwall.sdk.paywall.view.delegate.PaywallLoadingState;
import com.superwall.sdk.paywall.view.survey.SurveyPresentationResult;
import com.superwall.sdk.web.DeepLinkReferrer;
import com.unity3d.ads.adplayer.AndroidFullscreenWebViewAdPlayer;
import com.unity3d.ads.core.data.datasource.AndroidAppSetIdDataSource;
import com.unity3d.ads.core.data.datasource.CachedFIdDataSource;
import com.unity3d.ads.core.data.datasource.MaxAdRevenueListener;
import com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires;
import com.unity3d.ads.core.domain.events.AdRevenueObserver;
import com.unity3d.ads.core.domain.events.LifecycleEventObserver;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import kotlinx.serialization.json.JsonElement;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class c implements o80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;

    public /* synthetic */ c(xr0 xr0Var, wr0 wr0Var) {
        this.p = 23;
        this.q = xr0Var;
    }

    @Override // defpackage.o80
    public final Object invoke(Object obj) {
        CELExpression rewriteASTWith$lambda$1;
        ak1 invoke$lambda$1;
        bx applyTo$lambda$0;
        bx applyTo$lambda$02;
        ak1 invoke$lambda$12;
        ak1 show$lambda$7;
        ak1 run$lambda$0;
        ak1 _init_$lambda$1;
        ak1 invoke$lambda$2;
        ConfigState _init_$lambda$0;
        ConfigState _init_$lambda$02;
        ak1 executeAsync$lambda$1;
        ak1 showLocalizationPicker$lambda$42;
        ak1 tryConnecting$lambda$2$lambda$0;
        ak1 storefrontCountryCode$lambda$23$lambda$22;
        ak1 notifications$lambda$32;
        ak1 invoke$lambda$13;
        CharSequence bundleToTraceString$lambda$1;
        PaywallViewState _init_$lambda$03;
        PaywallViewState _init_$lambda$04;
        PaywallViewState _init_$lambda$05;
        PaywallViewState _init_$lambda$06;
        PaywallViewState _init_$lambda$07;
        int i = this.p;
        ak1 ak1Var = ak1.a;
        Object obj2 = this.q;
        switch (i) {
            case 0:
                rewriteASTWith$lambda$1 = ASTEvaluatorKt.rewriteASTWith$lambda$1((s80) obj2, (CELExpression) obj);
                return rewriteASTWith$lambda$1;
            case 1:
                return obj == ((i) obj2) ? "(this Collection)" : String.valueOf(obj);
            case 2:
                zh0 zh0Var = (zh0) obj2;
                JsonElement jsonElement = (JsonElement) obj;
                jsonElement.getClass();
                zh0Var.M((String) fj.O0(zh0Var.a), jsonElement);
                return ak1Var;
            case 3:
                invoke$lambda$1 = AdRevenueObserver.invoke$lambda$1((AdRevenueObserver) obj2, (Throwable) obj);
                return invoke$lambda$1;
            case 4:
                applyTo$lambda$0 = AmountFormats.FractionScalarPart.applyTo$lambda$0((AmountFormats.FractionScalarPart) obj2, (bx) obj);
                return applyTo$lambda$0;
            case 5:
                applyTo$lambda$02 = AmountFormats.IntegerScalarPart.applyTo$lambda$0((AmountFormats.IntegerScalarPart) obj2, (bx) obj);
                return applyTo$lambda$02;
            case 6:
                invoke$lambda$12 = AndroidAppSetIdDataSource.invoke$lambda$1((AndroidAppSetIdDataSource) obj2, (AppSetIdInfo) obj);
                return invoke$lambda$12;
            case 7:
                show$lambda$7 = AndroidFullscreenWebViewAdPlayer.show$lambda$7((AndroidFullscreenWebViewAdPlayer) obj2, (Throwable) obj);
                return show$lambda$7;
            case 8:
                run$lambda$0 = BillingClientUseCase.run$lambda$0((BillingClientUseCase) obj2, (BillingError) obj);
                return run$lambda$0;
            case 9:
                _init_$lambda$1 = CachedFIdDataSource._init_$lambda$1((CachedFIdDataSource) obj2, (Throwable) obj);
                return _init_$lambda$1;
            case 10:
                invoke$lambda$2 = CleanUpWhenOpportunityExpires.invoke$lambda$2((ta1) obj2, (Throwable) obj);
                return invoke$lambda$2;
            case 11:
                _init_$lambda$0 = ConfigState.Updates.Set._init_$lambda$0((ConfigState) obj2, (ConfigState) obj);
                return _init_$lambda$0;
            case 12:
                _init_$lambda$02 = ConfigState.Updates.SetRetrieved._init_$lambda$0((Config) obj2, (ConfigState) obj);
                return _init_$lambda$02;
            case 13:
                executeAsync$lambda$1 = ConsumePurchaseUseCase.executeAsync$lambda$1((ConsumePurchaseUseCase) obj2, (BillingClient) obj);
                return executeAsync$lambda$1;
            case 14:
                showLocalizationPicker$lambda$42 = DebugView.showLocalizationPicker$lambda$42((DebugView) obj2, (String) obj);
                return showLocalizationPicker$lambda$42;
            case 15:
                tryConnecting$lambda$2$lambda$0 = DeepLinkReferrer.tryConnecting$lambda$2$lambda$0((DeepLinkReferrer) obj2, ((Integer) obj).intValue());
                return tryConnecting$lambda$2$lambda$0;
            case 16:
                String str = (String) obj;
                str.getClass();
                ((ArrayList) obj2).add(str);
                return ak1Var;
            case 17:
                cp cpVar = (cp) obj;
                cpVar.getClass();
                Log.w("FirebaseSessions", "CorruptionException in session data DataStore", cpVar);
                return new SessionData(((SessionDataSerializer) obj2).p.a(null), null, null);
            case 18:
                storefrontCountryCode$lambda$23$lambda$22 = GoogleBillingWrapper.getStorefrontCountryCode$lambda$23$lambda$22((wj) obj2, (BillingClient) obj);
                return storefrontCountryCode$lambda$23$lambda$22;
            case 19:
                notifications$lambda$32 = InWindowPaywallHost.notifications$lambda$32((InWindowPaywallHost) obj2, (o80) obj);
                return notifications$lambda$32;
            case 20:
                invoke$lambda$13 = LifecycleEventObserver.invoke$lambda$1((LifecycleEventObserver) obj2, (Throwable) obj);
                return invoke$lambda$13;
            case 21:
                return ((co0) obj2).d(((Integer) obj).intValue());
            case 22:
                bundleToTraceString$lambda$1 = MaxAdRevenueListener.bundleToTraceString$lambda$1((Bundle) obj2, (String) obj);
                return bundleToTraceString$lambda$1;
            case 23:
                ((xr0) obj2).f(null);
                return ak1Var;
            case 24:
                gi giVar = (gi) obj;
                giVar.getClass();
                List list = (List) ((mz) obj2).c;
                list.getClass();
                giVar.b = list;
                return ak1Var;
            case 25:
                _init_$lambda$03 = PaywallViewState.Updates.MergePaywall._init_$lambda$0((Paywall) obj2, (PaywallViewState) obj);
                return _init_$lambda$03;
            case 26:
                _init_$lambda$04 = PaywallViewState.Updates.SetCustomerInfo._init_$lambda$0((CustomerInfo) obj2, (PaywallViewState) obj);
                return _init_$lambda$04;
            case 27:
                _init_$lambda$05 = PaywallViewState.Updates.SetLoadingState._init_$lambda$0((PaywallLoadingState) obj2, (PaywallViewState) obj);
                return _init_$lambda$05;
            case 28:
                _init_$lambda$06 = PaywallViewState.Updates.UpdateSurveyState._init_$lambda$0((SurveyPresentationResult) obj2, (PaywallViewState) obj);
                return _init_$lambda$06;
            default:
                _init_$lambda$07 = PaywallViewState.Updates.WebLoadingEnded._init_$lambda$0((Date) obj2, (PaywallViewState) obj);
                return _init_$lambda$07;
        }
    }

    public /* synthetic */ c(Object obj, int i) {
        this.p = i;
        this.q = obj;
    }
}
