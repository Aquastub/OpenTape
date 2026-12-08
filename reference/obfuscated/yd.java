package defpackage;

import com.superwall.sdk.customercenter.CustomerCenterActivity;
import com.superwall.sdk.customercenter.CustomerCenterSessionHost;
import com.superwall.sdk.dependencies.DependencyContainer;
import com.superwall.sdk.identity.IdentityManager;
import com.superwall.sdk.models.entitlements.Entitlement;
import com.superwall.sdk.models.paywall.IntroOfferEligibility;
import com.superwall.sdk.models.product.CrossplatformProduct;
import com.superwall.sdk.models.triggers.Experiment;
import com.superwall.sdk.network.NetworkError;
import com.superwall.sdk.network.device.DeviceHelper;
import com.superwall.sdk.paywall.presentation.internal.DefaultGetPaywallComponentsFactory;
import com.superwall.sdk.paywall.presentation.rule_logic.cel.models.ast.CELUnaryOp;
import com.superwall.sdk.paywall.view.PaywallView;
import com.superwall.sdk.storage.core_data.Converters;
import com.superwall.sdk.store.abstractions.product.receipt.LatestPeriodType;
import com.superwall.sdk.store.testmode.FreeTrialOverride;
import com.superwall.sdk.store.testmode.ui.EntitlementStateOption;
import com.unity3d.ads.adplayer.ExposedFunction;
import com.unity3d.ads.core.domain.exposure.CommonAdViewerExposedFunctionsKt;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class yd implements d80 {
    public final /* synthetic */ int p;

    public /* synthetic */ yd(int i) {
        this.p = i;
    }

    @Override // defpackage.d80
    public final Object invoke() {
        vi0 _init_$_anonymous_;
        vi0 _init_$_anonymous_2;
        vi0 _init_$_anonymous_3;
        rg0 jsonParser_delegate$lambda$2;
        vi0 _init_$_anonymous_4;
        CustomerCenterSessionHost sessionHost$lambda$81;
        PaywallView makePaywallView$lambda$40;
        DefaultGetPaywallComponentsFactory paywallComponentsFactory_delegate$lambda$0;
        String kotlinVersion_delegate$lambda$14;
        NetworkError networkError;
        vi0 _init_$_anonymous_5;
        vi0 _init_$_anonymous_6;
        vi0 _init_$_anonymous_7;
        vi0 _init_$_anonymous_8;
        ExposedFunction writeStorage;
        ExposedFunction readStorage;
        ExposedFunction showOfferwallAd;
        ExposedFunction deleteStorage;
        ExposedFunction clearStorage;
        ExposedFunction keysStorage;
        ExposedFunction storage;
        ExposedFunction storage2;
        ak1 _init_$lambda$1;
        vi0 _init_$_anonymous_9;
        vi0 _init_$_anonymous_10;
        switch (this.p) {
            case 0:
                _init_$_anonymous_ = CELUnaryOp.DoubleNot._init_$_anonymous_();
                return _init_$_anonymous_;
            case 1:
                _init_$_anonymous_2 = CELUnaryOp.Minus._init_$_anonymous_();
                return _init_$_anonymous_2;
            case 2:
                _init_$_anonymous_3 = CELUnaryOp.Not._init_$_anonymous_();
                return _init_$_anonymous_3;
            case 3:
                jsonParser_delegate$lambda$2 = Converters.jsonParser_delegate$lambda$2();
                return jsonParser_delegate$lambda$2;
            case 4:
                _init_$_anonymous_4 = CrossplatformProduct.StoreProduct._init_$_anonymous_();
                return _init_$_anonymous_4;
            case 5:
                sessionHost$lambda$81 = CustomerCenterActivity.sessionHost$lambda$81();
                return sessionHost$lambda$81;
            case 6:
                makePaywallView$lambda$40 = DependencyContainer.makePaywallView$lambda$40();
                return makePaywallView$lambda$40;
            case 7:
                paywallComponentsFactory_delegate$lambda$0 = DependencyContainer.getPaywallComponentsFactory_delegate$lambda$0();
                return paywallComponentsFactory_delegate$lambda$0;
            case 8:
                kotlinVersion_delegate$lambda$14 = DeviceHelper.kotlinVersion_delegate$lambda$14();
                return kotlinVersion_delegate$lambda$14;
            case 9:
                networkError = NetworkError.Timeout.INSTANCE;
                return networkError;
            case 10:
                _init_$_anonymous_5 = Entitlement.Type._init_$_anonymous_();
                return _init_$_anonymous_5;
            case 11:
                _init_$_anonymous_6 = EntitlementStateOption._init_$_anonymous_();
                return _init_$_anonymous_6;
            case 12:
                _init_$_anonymous_7 = Experiment.Variant.VariantType._init_$_anonymous_();
                return _init_$_anonymous_7;
            case 13:
                _init_$_anonymous_8 = FreeTrialOverride._init_$_anonymous_();
                return _init_$_anonymous_8;
            case 14:
                writeStorage = CommonAdViewerExposedFunctionsKt.writeStorage();
                return writeStorage;
            case 15:
                readStorage = CommonAdViewerExposedFunctionsKt.readStorage();
                return readStorage;
            case 16:
                showOfferwallAd = CommonAdViewerExposedFunctionsKt.showOfferwallAd();
                return showOfferwallAd;
            case 17:
                deleteStorage = CommonAdViewerExposedFunctionsKt.deleteStorage();
                return deleteStorage;
            case 18:
                clearStorage = CommonAdViewerExposedFunctionsKt.clearStorage();
                return clearStorage;
            case 19:
                keysStorage = CommonAdViewerExposedFunctionsKt.getKeysStorage();
                return keysStorage;
            case 20:
                storage = CommonAdViewerExposedFunctionsKt.getStorage();
                return storage;
            case 21:
                storage2 = CommonAdViewerExposedFunctionsKt.setStorage();
                return storage2;
            case 22:
                _init_$lambda$1 = IdentityManager._init_$lambda$1();
                return _init_$lambda$1;
            case 23:
                _init_$_anonymous_9 = IntroOfferEligibility._init_$_anonymous_();
                return _init_$_anonymous_9;
            case 24:
                return ai0.b;
            case 25:
                return sh0.b;
            case 26:
                return ph0.b;
            case 27:
                return wh0.b;
            case 28:
                return ug0.b;
            default:
                _init_$_anonymous_10 = LatestPeriodType._init_$_anonymous_();
                return _init_$_anonymous_10;
        }
    }
}
