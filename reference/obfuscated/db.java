package defpackage;

import android.webkit.WebView;
import com.superwall.sdk.config.ConfigLogic;
import com.superwall.sdk.config.ConfigState;
import com.superwall.sdk.customercenter.CustomerCenterStrings;
import com.superwall.sdk.dependencies.DependencyContainer;
import com.superwall.sdk.misc.AlertControllerFactory;
import com.superwall.sdk.models.customer.CustomerInfo;
import com.superwall.sdk.models.entitlements.Entitlement;
import com.superwall.sdk.models.internal.DirectSuccessSerializer;
import com.superwall.sdk.network.device.Capability;
import com.superwall.sdk.network.device.CapabilityKt;
import com.superwall.sdk.network.device.DeviceHelper;
import com.superwall.sdk.paywall.presentation.rule_logic.cel.models.ast.CELAtom;
import com.superwall.sdk.paywall.presentation.rule_logic.cel.models.ast.CELExpression;
import com.superwall.sdk.paywall.presentation.rule_logic.cel.models.ast.CELMember;
import com.superwall.sdk.paywall.view.webview.DefaultWebviewClient;
import com.superwall.sdk.storage.core_data.Converters;
import com.superwall.sdk.store.AutomaticPurchaseController;
import com.superwall.sdk.store.EntitlementsState;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class db implements o80 {
    public final /* synthetic */ int p;

    public /* synthetic */ db(int i) {
        this.p = i;
    }

    @Override // defpackage.o80
    public final Object invoke(Object obj) {
        CharSequence syncSubscriptionStatusAndWait$lambda$20$lambda$18;
        CharSequence statusForEmptyRead$lambda$24;
        CharSequence exprString$lambda$0;
        CharSequence exprString$lambda$1;
        CharSequence exprString$lambda$12;
        CharSequence exprString$lambda$13;
        CharSequence exprString$lambda$02;
        CharSequence namesCommaSeparated$lambda$4;
        int chooseVariant$lambda$0;
        ConfigState _init_$lambda$0;
        ConfigState _init_$lambda$02;
        ak1 jsonParser_delegate$lambda$2$lambda$1;
        String english$lambda$0;
        ak1 _init_$lambda$1;
        ak1 _init_$lambda$15;
        ak1 _init_$lambda$16;
        String _init_$lambda$23;
        ak1 evaluator_delegate$lambda$3$lambda$2;
        ak1 _init_$lambda$28;
        ak1 paywallJson$lambda$38;
        ak1 _init_$lambda$9;
        String makePaywallView$lambda$41;
        CharSequence preloadFingerprint$lambda$16;
        CharSequence templateFingerprint$lambda$21;
        ak1 json$lambda$1;
        ak1 deserialize$lambda$2;
        ak1 serialize$lambda$1;
        EntitlementsState _init_$lambda$03;
        EntitlementsState _init_$lambda$04;
        switch (this.p) {
            case 0:
                syncSubscriptionStatusAndWait$lambda$20$lambda$18 = AutomaticPurchaseController.syncSubscriptionStatusAndWait$lambda$20$lambda$18((Entitlement) obj);
                return syncSubscriptionStatusAndWait$lambda$20$lambda$18;
            case 1:
                statusForEmptyRead$lambda$24 = AutomaticPurchaseController.statusForEmptyRead$lambda$24((Entitlement) obj);
                return statusForEmptyRead$lambda$24;
            case 2:
                exprString$lambda$0 = CELAtom.Bytes.toExprString$lambda$0(((Byte) obj).byteValue());
                return exprString$lambda$0;
            case 3:
                exprString$lambda$1 = CELExpression.FunctionCall.toExprString$lambda$1((CELExpression) obj);
                return exprString$lambda$1;
            case 4:
                exprString$lambda$12 = CELExpression.List.toExprString$lambda$1((CELExpression) obj);
                return exprString$lambda$12;
            case 5:
                exprString$lambda$13 = CELExpression.Map.toExprString$lambda$1((xv0) obj);
                return exprString$lambda$13;
            case 6:
                exprString$lambda$02 = CELMember.Fields.toExprString$lambda$0((xv0) obj);
                return exprString$lambda$02;
            case 7:
                namesCommaSeparated$lambda$4 = CapabilityKt.namesCommaSeparated$lambda$4((Capability) obj);
                return namesCommaSeparated$lambda$4;
            case 8:
                chooseVariant$lambda$0 = ConfigLogic.chooseVariant$lambda$0((xe0) obj);
                return Integer.valueOf(chooseVariant$lambda$0);
            case 9:
                _init_$lambda$0 = ConfigState.Updates.SetRetrieving._init_$lambda$0((ConfigState) obj);
                return _init_$lambda$0;
            case 10:
                _init_$lambda$02 = ConfigState.Updates.SetRetrying._init_$lambda$0((ConfigState) obj);
                return _init_$lambda$02;
            case 11:
                jsonParser_delegate$lambda$2$lambda$1 = Converters.jsonParser_delegate$lambda$2$lambda$1((vg0) obj);
                return jsonParser_delegate$lambda$2$lambda$1;
            case 12:
                ho hoVar = (ho) obj;
                if (hoVar instanceof lo) {
                    return (lo) hoVar;
                }
                return null;
            case 13:
                english$lambda$0 = CustomerCenterStrings.english$lambda$0((String) obj);
                return english$lambda$0;
            case 14:
                _init_$lambda$1 = DefaultWebviewClient._init_$lambda$1((WebView) obj);
                return _init_$lambda$1;
            case 15:
                _init_$lambda$15 = DependencyContainer._init_$lambda$15((vg0) obj);
                return _init_$lambda$15;
            case 16:
                _init_$lambda$16 = DependencyContainer._init_$lambda$16((vg0) obj);
                return _init_$lambda$16;
            case 17:
                _init_$lambda$23 = DependencyContainer._init_$lambda$23((String) obj);
                return _init_$lambda$23;
            case 18:
                evaluator_delegate$lambda$3$lambda$2 = DependencyContainer.evaluator_delegate$lambda$3$lambda$2((vg0) obj);
                return evaluator_delegate$lambda$3$lambda$2;
            case 19:
                _init_$lambda$28 = DependencyContainer._init_$lambda$28((AlertControllerFactory.AlertProps) obj);
                return _init_$lambda$28;
            case 20:
                paywallJson$lambda$38 = DependencyContainer.paywallJson$lambda$38((vg0) obj);
                return paywallJson$lambda$38;
            case 21:
                _init_$lambda$9 = DependencyContainer._init_$lambda$9((CustomerInfo) obj);
                return _init_$lambda$9;
            case 22:
                makePaywallView$lambda$41 = DependencyContainer.makePaywallView$lambda$41((String) obj);
                return makePaywallView$lambda$41;
            case 23:
                preloadFingerprint$lambda$16 = DeviceHelper.preloadFingerprint$lambda$16((Entitlement) obj);
                return preloadFingerprint$lambda$16;
            case 24:
                templateFingerprint$lambda$21 = DeviceHelper.templateFingerprint$lambda$21((Entitlement) obj);
                return templateFingerprint$lambda$21;
            case 25:
                json$lambda$1 = DeviceHelper.json$lambda$1((vg0) obj);
                return json$lambda$1;
            case 26:
                deserialize$lambda$2 = DirectSuccessSerializer.deserialize$lambda$2((vg0) obj);
                return deserialize$lambda$2;
            case 27:
                serialize$lambda$1 = DirectSuccessSerializer.serialize$lambda$1((vg0) obj);
                return serialize$lambda$1;
            case 28:
                _init_$lambda$03 = EntitlementsState.Updates.SetInactive._init_$lambda$0((EntitlementsState) obj);
                return _init_$lambda$03;
            default:
                _init_$lambda$04 = EntitlementsState.Updates.SetUnknown._init_$lambda$0((EntitlementsState) obj);
                return _init_$lambda$04;
        }
    }
}
