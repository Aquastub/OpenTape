package defpackage;

import android.graphics.Bitmap;
import com.superwall.sdk.models.internal.RedemptionOwnership;
import com.superwall.sdk.models.internal.RedemptionOwnershipType;
import com.superwall.sdk.models.internal.RedemptionResult;
import com.superwall.sdk.models.paywall.Paywall;
import com.superwall.sdk.models.paywall.PaywallPresentationStyle;
import com.superwall.sdk.models.product.Offer;
import com.superwall.sdk.models.product.ProductItem;
import com.superwall.sdk.models.product.ProductType;
import com.superwall.sdk.models.triggers.RawInterval;
import com.superwall.sdk.paywall.presentation.PaywallCloseReason;
import com.superwall.sdk.paywall.presentation.rule_logic.cel.models.PassableValue;
import com.superwall.sdk.paywall.request.PaywallRequestManager;
import com.superwall.sdk.paywall.view.PaywallView;
import com.superwall.sdk.paywall.view.webview.SWWebView;
import com.superwall.sdk.paywall.view.webview.messaging.PaywallWebEvent;
import com.superwall.sdk.store.abstractions.product.OfferType;
import com.superwall.sdk.store.abstractions.product.RawStoreProduct;
import com.superwall.sdk.store.abstractions.product.receipt.LatestSubscriptionState;
import com.superwall.sdk.store.testmode.ui.OfferTypeOption;
import com.unity3d.ads.core.data.datasource.FIdExistenceDataSource;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.unity3d.services.core.di.ServiceProvider;
import com.unity3d.services.store.core.StoreExceptionHandler;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bj0 implements d80 {
    public final /* synthetic */ int p;

    public /* synthetic */ bj0(int i) {
        this.p = i;
    }

    @Override // defpackage.d80
    public final Object invoke() {
        vi0 _init_$_anonymous_;
        vi0 _init_$_anonymous_2;
        vi0 _init_$_anonymous_3;
        vi0 _init_$_anonymous_4;
        vi0 _init_$_anonymous_5;
        vi0 _init_$_anonymous_6;
        vi0 _init_$_anonymous_7;
        vi0 _init_$_anonymous_8;
        vi0 _init_$_anonymous_9;
        vi0 _init_$_anonymous_10;
        vi0 _init_$_anonymous_11;
        vi0 _init_$_anonymous_12;
        vi0 _init_$_anonymous_13;
        Map _init_$lambda$0;
        rg0 gameControllerJson_delegate$lambda$24;
        vi0 _init_$_anonymous_14;
        vi0 _init_$_anonymous_15;
        vi0 _init_$_anonymous_16;
        vi0 _init_$_anonymous_17;
        String locale_delegate$lambda$89;
        String languageCode_delegate$lambda$90;
        String regionCode_delegate$lambda$94;
        vi0 _init_$_anonymous_18;
        vi0 _init_$_anonymous_19;
        vi0 _init_$_anonymous_20;
        Map localResourceHandler_delegate$lambda$2$lambda$1;
        Bitmap posterBmp_delegate$lambda$14;
        StoreExceptionHandler initialize$lambda$246$lambda$190;
        HandleInvocationsFromAdViewer initialize$lambda$246$lambda$201;
        FIdExistenceDataSource initialize$lambda$246$lambda$229;
        switch (this.p) {
            case 0:
                _init_$_anonymous_ = LatestSubscriptionState._init_$_anonymous_();
                return _init_$_anonymous_;
            case 1:
                _init_$_anonymous_2 = Offer.NoOffer._init_$_anonymous_();
                return _init_$_anonymous_2;
            case 2:
                _init_$_anonymous_3 = OfferType._init_$_anonymous_();
                return _init_$_anonymous_3;
            case 3:
                _init_$_anonymous_4 = OfferTypeOption._init_$_anonymous_();
                return _init_$_anonymous_4;
            case 4:
                _init_$_anonymous_5 = PassableValue.NullValue._init_$_anonymous_();
                return _init_$_anonymous_5;
            case 5:
                _init_$_anonymous_6 = Paywall.ToggleMode._init_$_anonymous_();
                return _init_$_anonymous_6;
            case 6:
                _init_$_anonymous_7 = PaywallCloseReason._init_$_anonymous_();
                return _init_$_anonymous_7;
            case 7:
                _init_$_anonymous_8 = PaywallPresentationStyle._init_$_anonymous_();
                return _init_$_anonymous_8;
            case 8:
                _init_$_anonymous_9 = PaywallPresentationStyle.Fullscreen._init_$_anonymous_();
                return _init_$_anonymous_9;
            case 9:
                _init_$_anonymous_10 = PaywallPresentationStyle.FullscreenNoAnimation._init_$_anonymous_();
                return _init_$_anonymous_10;
            case 10:
                _init_$_anonymous_11 = PaywallPresentationStyle.Modal._init_$_anonymous_();
                return _init_$_anonymous_11;
            case 11:
                _init_$_anonymous_12 = PaywallPresentationStyle.None._init_$_anonymous_();
                return _init_$_anonymous_12;
            case 12:
                _init_$_anonymous_13 = PaywallPresentationStyle.Push._init_$_anonymous_();
                return _init_$_anonymous_13;
            case 13:
                _init_$lambda$0 = PaywallRequestManager._init_$lambda$0();
                return _init_$lambda$0;
            case 14:
                gameControllerJson_delegate$lambda$24 = PaywallView.gameControllerJson_delegate$lambda$24();
                return gameControllerJson_delegate$lambda$24;
            case 15:
                _init_$_anonymous_14 = PaywallWebEvent._init_$_anonymous_();
                return _init_$_anonymous_14;
            case 16:
                _init_$_anonymous_15 = ProductItem.StoreProductType._init_$_anonymous_();
                return _init_$_anonymous_15;
            case 17:
                _init_$_anonymous_16 = ProductType._init_$_anonymous_();
                return _init_$_anonymous_16;
            case 18:
                _init_$_anonymous_17 = RawInterval.IntervalType._init_$_anonymous_();
                return _init_$_anonymous_17;
            case 19:
                locale_delegate$lambda$89 = RawStoreProduct.locale_delegate$lambda$89();
                return locale_delegate$lambda$89;
            case 20:
                languageCode_delegate$lambda$90 = RawStoreProduct.languageCode_delegate$lambda$90();
                return languageCode_delegate$lambda$90;
            case 21:
                regionCode_delegate$lambda$94 = RawStoreProduct.regionCode_delegate$lambda$94();
                return regionCode_delegate$lambda$94;
            case 22:
                _init_$_anonymous_18 = RedemptionOwnership._init_$_anonymous_();
                return _init_$_anonymous_18;
            case 23:
                _init_$_anonymous_19 = RedemptionOwnershipType._init_$_anonymous_();
                return _init_$_anonymous_19;
            case 24:
                _init_$_anonymous_20 = RedemptionResult._init_$_anonymous_();
                return _init_$_anonymous_20;
            case 25:
                localResourceHandler_delegate$lambda$2$lambda$1 = SWWebView.localResourceHandler_delegate$lambda$2$lambda$1();
                return localResourceHandler_delegate$lambda$2$lambda$1;
            case 26:
                posterBmp_delegate$lambda$14 = SWWebView.posterBmp_delegate$lambda$14();
                return posterBmp_delegate$lambda$14;
            case 27:
                initialize$lambda$246$lambda$190 = ServiceProvider.initialize$lambda$246$lambda$190();
                return initialize$lambda$246$lambda$190;
            case 28:
                initialize$lambda$246$lambda$201 = ServiceProvider.initialize$lambda$246$lambda$201();
                return initialize$lambda$246$lambda$201;
            default:
                initialize$lambda$246$lambda$229 = ServiceProvider.initialize$lambda$246$lambda$229();
                return initialize$lambda$246$lambda$229;
        }
    }
}
