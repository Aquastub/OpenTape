package defpackage;

import android.app.Activity;
import android.content.Context;
import com.superwall.sdk.config.ConfigManager;
import com.superwall.sdk.customer.CustomerInfoManager;
import com.superwall.sdk.customercenter.CustomerCenterManager;
import com.superwall.sdk.dependencies.DependencyContainer;
import com.superwall.sdk.identity.IdentityManager;
import com.superwall.sdk.misc.ActivityProvider;
import com.superwall.sdk.models.entitlements.SubscriptionStatus;
import com.superwall.sdk.paywall.presentation.rule_logic.expression_evaluator.CombinedExpressionEvaluator;
import com.superwall.sdk.store.Entitlements;
import com.superwall.sdk.store.abstractions.product.receipt.ReceiptManager;
import com.superwall.sdk.web.WebPaywallRedeemer;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wu implements d80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ DependencyContainer q;

    public /* synthetic */ wu(DependencyContainer dependencyContainer, int i) {
        this.p = i;
        this.q = dependencyContainer;
    }

    @Override // defpackage.d80
    public final Object invoke() {
        CustomerInfoManager customerInfoManager$superwall_release;
        Context context;
        ConfigManager configManager;
        WebPaywallRedeemer reedemer;
        IdentityManager identityManager;
        CustomerCenterManager customerCenterManager_delegate$lambda$1;
        WebPaywallRedeemer reedemer2;
        Context context2;
        Map _init_$lambda$30;
        Set _init_$lambda$31;
        ak1 _init_$lambda$32;
        CombinedExpressionEvaluator evaluator_delegate$lambda$3;
        boolean makeIsSandbox;
        ak1 _init_$lambda$36;
        ActivityProvider activityProvider;
        String _init_$lambda$7;
        Activity makePaywallView$lambda$42;
        SubscriptionStatus _init_$lambda$11;
        Entitlements entitlements;
        ReceiptManager _init_$lambda$14;
        int i = this.p;
        DependencyContainer dependencyContainer = this.q;
        switch (i) {
            case 0:
                customerInfoManager$superwall_release = dependencyContainer.getCustomerInfoManager$superwall_release();
                return customerInfoManager$superwall_release;
            case 1:
                context = dependencyContainer.context;
                return context;
            case 2:
                configManager = dependencyContainer.getConfigManager();
                return configManager;
            case 3:
                reedemer = dependencyContainer.getReedemer();
                return reedemer;
            case 4:
                identityManager = dependencyContainer.getIdentityManager();
                return identityManager;
            case 5:
                customerCenterManager_delegate$lambda$1 = DependencyContainer.customerCenterManager_delegate$lambda$1(dependencyContainer);
                return customerCenterManager_delegate$lambda$1;
            case 6:
                reedemer2 = dependencyContainer.getReedemer();
                return reedemer2;
            case 7:
                context2 = dependencyContainer.context;
                return context2;
            case 8:
                _init_$lambda$30 = DependencyContainer._init_$lambda$30(dependencyContainer);
                return _init_$lambda$30;
            case 9:
                _init_$lambda$31 = DependencyContainer._init_$lambda$31(dependencyContainer);
                return _init_$lambda$31;
            case 10:
                _init_$lambda$32 = DependencyContainer._init_$lambda$32(dependencyContainer);
                return _init_$lambda$32;
            case 11:
                evaluator_delegate$lambda$3 = DependencyContainer.evaluator_delegate$lambda$3(dependencyContainer);
                return evaluator_delegate$lambda$3;
            case 12:
                makeIsSandbox = dependencyContainer.makeIsSandbox();
                break;
            case 13:
                _init_$lambda$36 = DependencyContainer._init_$lambda$36(dependencyContainer);
                return _init_$lambda$36;
            case 14:
                activityProvider = dependencyContainer.activityProvider;
                return activityProvider;
            case 15:
                makeIsSandbox = dependencyContainer.makeHasExternalPurchaseController();
                break;
            case 16:
                _init_$lambda$7 = DependencyContainer._init_$lambda$7(dependencyContainer);
                return _init_$lambda$7;
            case 17:
                makeIsSandbox = DependencyContainer._init_$lambda$10(dependencyContainer);
                break;
            case 18:
                makePaywallView$lambda$42 = DependencyContainer.makePaywallView$lambda$42(dependencyContainer);
                return makePaywallView$lambda$42;
            case 19:
                _init_$lambda$11 = DependencyContainer._init_$lambda$11(dependencyContainer);
                return _init_$lambda$11;
            case 20:
                entitlements = dependencyContainer.entitlements;
                return entitlements;
            default:
                _init_$lambda$14 = DependencyContainer._init_$lambda$14(dependencyContainer);
                return _init_$lambda$14;
        }
        return Boolean.valueOf(makeIsSandbox);
    }
}
