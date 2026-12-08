package defpackage;

import android.view.View;
import com.android.billingclient.api.BillingClient;
import com.android.billingclient.api.QueryPurchasesParams;
import com.superwall.sdk.billing.BillingError;
import com.superwall.sdk.billing.GoogleBillingWrapper;
import com.superwall.sdk.billing.QueryProductDetailsUseCase;
import com.superwall.sdk.config.Assignments;
import com.superwall.sdk.config.ConfigLogic;
import com.superwall.sdk.misc.primitives.Reducer;
import com.superwall.sdk.misc.primitives.StateActor;
import com.superwall.sdk.models.assignment.ConfirmableAssignment;
import com.superwall.sdk.models.paywall.PaywallPresentationStyle;
import com.superwall.sdk.network.Network;
import com.superwall.sdk.network.NetworkError;
import com.superwall.sdk.paywall.manager.PaywallCacheState;
import com.superwall.sdk.paywall.view.PaywallView;
import com.superwall.sdk.paywall.view.PaywallViewState;
import com.superwall.sdk.paywall.view.survey.SurveyPresentationResult;
import com.superwall.sdk.paywall.view.webview.messaging.PaywallMessageHandler;
import com.superwall.sdk.store.testmode.TestMode;
import com.superwall.sdk.store.testmode.TestModeState;
import com.unity3d.ads.core.data.datasource.AndroidUnityBootConfigDataSource;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j6 implements o80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;
    public final /* synthetic */ Object r;

    public /* synthetic */ j6(int i, Object obj, Object obj2) {
        this.p = i;
        this.q = obj;
        this.r = obj2;
    }

    @Override // defpackage.o80
    public final Object invoke(Object obj) {
        ak1 value$lambda$2$lambda$1$lambda$0;
        ConfigLogic.AssignmentOutcome confirmAssignment$lambda$2$lambda$1;
        ak1 storefrontCountryCode$lambda$23;
        ak1 queryType_gIAlu_s$lambda$34;
        ak1 logError$lambda$7;
        PaywallCacheState _init_$lambda$0;
        ak1 launchTemplateSendLocked$lambda$3;
        ak1 dismiss$lambda$8;
        PaywallViewState _init_$lambda$02;
        ak1 executeAsync$lambda$1;
        ak1 onUpdate$lambda$2;
        TestModeState.TestModeSessionData entitlements$lambda$9;
        int i = this.p;
        Object obj2 = this.r;
        Object obj3 = this.q;
        switch (i) {
            case 0:
                value$lambda$2$lambda$1$lambda$0 = AndroidUnityBootConfigDataSource.getValue$lambda$2$lambda$1$lambda$0((String) obj3, (w11) obj2, (String) obj);
                return value$lambda$2$lambda$1$lambda$0;
            case 1:
                confirmAssignment$lambda$2$lambda$1 = Assignments.confirmAssignment$lambda$2$lambda$1((ConfirmableAssignment) obj3, (Assignments) obj2, (Map) obj);
                return confirmAssignment$lambda$2$lambda$1;
            case 2:
                storefrontCountryCode$lambda$23 = GoogleBillingWrapper.getStorefrontCountryCode$lambda$23((xj) obj3, (GoogleBillingWrapper) obj2, (BillingError) obj);
                return storefrontCountryCode$lambda$23;
            case 3:
                queryType_gIAlu_s$lambda$34 = GoogleBillingWrapper.queryType_gIAlu_s$lambda$34((QueryPurchasesParams) obj3, (xj) obj2, (BillingClient) obj);
                return queryType_gIAlu_s$lambda$34;
            case 4:
                ((ab0) obj3).q.removeCallbacks((p4) obj2);
                return ak1.a;
            case 5:
                logError$lambda$7 = Network.logError$lambda$7((String) obj3, (Map) obj2, (NetworkError) obj);
                return logError$lambda$7;
            case 6:
                _init_$lambda$0 = PaywallCacheState.Updates.StoreView._init_$lambda$0((String) obj3, (View) obj2, (PaywallCacheState) obj);
                return _init_$lambda$0;
            case 7:
                launchTemplateSendLocked$lambda$3 = PaywallMessageHandler.launchTemplateSendLocked$lambda$3((PaywallMessageHandler) obj3, (ta1) obj2, (Throwable) obj);
                return launchTemplateSendLocked$lambda$3;
            case 8:
                dismiss$lambda$8 = PaywallView.dismiss$lambda$8((PaywallView) obj3, (ew0) obj2, (SurveyPresentationResult) obj);
                return dismiss$lambda$8;
            case 9:
                _init_$lambda$02 = PaywallViewState.Updates.SetPresentationConfig._init_$lambda$0((PaywallPresentationStyle) obj3, (o80) obj2, (PaywallViewState) obj);
                return _init_$lambda$02;
            case 10:
                executeAsync$lambda$1 = QueryProductDetailsUseCase.executeAsync$lambda$1((QueryProductDetailsUseCase) obj3, (Set) obj2, (BillingClient) obj);
                return executeAsync$lambda$1;
            case 11:
                onUpdate$lambda$2 = StateActor.onUpdate$lambda$2((s80) obj3, (o80) obj2, (Reducer) obj);
                return onUpdate$lambda$2;
            default:
                entitlements$lambda$9 = TestMode.setEntitlements$lambda$9((Set) obj3, (List) obj2, (TestModeState.TestModeSessionData) obj);
                return entitlements$lambda$9;
        }
    }
}
