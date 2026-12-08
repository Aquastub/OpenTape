package defpackage;

import com.google.firebase.sessions.ProcessData$$serializer;
import com.google.firebase.sessions.SessionData;
import com.superwall.sdk.analytics.Tier;
import com.superwall.sdk.models.customer.CustomerInfo;
import com.superwall.sdk.models.entitlements.SubscriptionStatus;
import com.superwall.sdk.models.entitlements.TransactionReceipt;
import com.superwall.sdk.models.internal.StoreIdentifiers;
import com.superwall.sdk.models.product.StripeProductType;
import com.superwall.sdk.models.triggers.TriggerPreloadBehavior;
import com.superwall.sdk.models.triggers.TriggerResult;
import com.superwall.sdk.store.abstractions.transactions.StoreTransactionState;
import com.superwall.sdk.store.testmode.TestMode;
import com.superwall.sdk.store.testmode.models.SuperwallProductPlatform;
import com.superwall.sdk.store.testmode.models.SuperwallSubscriptionPeriod;
import com.superwall.sdk.store.testmode.models.TestStoreUserType;
import com.superwall.sdk.store.transactions.TransactionManager;
import com.unity3d.ads.core.domain.privacy.FlattenerRulesUseCase;
import com.unity3d.services.core.device.VolumeChange;
import com.unity3d.services.core.di.ServiceProvider;
import java.util.Set;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class x71 implements d80 {
    public final /* synthetic */ int p;

    public /* synthetic */ x71(int i) {
        this.p = i;
    }

    @Override // defpackage.d80
    public final Object invoke() {
        FlattenerRulesUseCase initialize$lambda$246$lambda$183;
        VolumeChange initialize$lambda$246$lambda$188;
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
        vi0 _init_$_anonymous_14;
        boolean _init_$lambda$0;
        String _init_$lambda$1;
        String _init_$lambda$2;
        boolean isTestEnvironment_delegate$lambda$19;
        vi0 _init_$_anonymous_15;
        vi0 _init_$_anonymous_16;
        ak1 askToRestoreFromWeb$lambda$17;
        SubscriptionStatus _init_$lambda$02;
        Set _init_$lambda$12;
        CustomerInfo _init_$lambda$22;
        vi0 _init_$_anonymous_17;
        vi0 _init_$_anonymous_18;
        vi0 _init_$_anonymous_19;
        switch (this.p) {
            case 0:
                initialize$lambda$246$lambda$183 = ServiceProvider.initialize$lambda$246$lambda$183();
                return initialize$lambda$246$lambda$183;
            case 1:
                initialize$lambda$246$lambda$188 = ServiceProvider.initialize$lambda$246$lambda$188();
                return initialize$lambda$246$lambda$188;
            case 2:
                SessionData.Companion companion = SessionData.Companion;
                return new ok0(mb1.a, ProcessData$$serializer.a);
            case 3:
                _init_$_anonymous_ = StoreIdentifiers._init_$_anonymous_();
                return _init_$_anonymous_;
            case 4:
                _init_$_anonymous_2 = StoreTransactionState.Deferred._init_$_anonymous_();
                return _init_$_anonymous_2;
            case 5:
                _init_$_anonymous_3 = StoreTransactionState.Failed._init_$_anonymous_();
                return _init_$_anonymous_3;
            case 6:
                _init_$_anonymous_4 = StoreTransactionState.Purchased._init_$_anonymous_();
                return _init_$_anonymous_4;
            case 7:
                _init_$_anonymous_5 = StoreTransactionState.Purchasing._init_$_anonymous_();
                return _init_$_anonymous_5;
            case 8:
                _init_$_anonymous_6 = StoreTransactionState.Restored._init_$_anonymous_();
                return _init_$_anonymous_6;
            case 9:
                _init_$_anonymous_7 = StripeProductType.StripeSubscriptionPeriod.Unit._init_$_anonymous_();
                return _init_$_anonymous_7;
            case 10:
                _init_$_anonymous_8 = StripeProductType.SubscriptionIntroductoryOffer.PaymentMethod._init_$_anonymous_();
                return _init_$_anonymous_8;
            case 11:
                _init_$_anonymous_9 = SubscriptionStatus._init_$_anonymous_();
                return _init_$_anonymous_9;
            case 12:
                _init_$_anonymous_10 = com.superwall.sdk.delegate.SubscriptionStatus._init_$_anonymous_();
                return _init_$_anonymous_10;
            case 13:
                _init_$_anonymous_11 = SubscriptionStatus.Inactive._init_$_anonymous_();
                return _init_$_anonymous_11;
            case 14:
                _init_$_anonymous_12 = SubscriptionStatus.Unknown._init_$_anonymous_();
                return _init_$_anonymous_12;
            case 15:
                _init_$_anonymous_13 = SuperwallProductPlatform._init_$_anonymous_();
                return _init_$_anonymous_13;
            case 16:
                _init_$_anonymous_14 = SuperwallSubscriptionPeriod._init_$_anonymous_();
                return _init_$_anonymous_14;
            case 17:
                _init_$lambda$0 = TestMode._init_$lambda$0();
                return Boolean.valueOf(_init_$lambda$0);
            case 18:
                _init_$lambda$1 = TestMode._init_$lambda$1();
                return _init_$lambda$1;
            case 19:
                _init_$lambda$2 = TestMode._init_$lambda$2();
                return _init_$lambda$2;
            case 20:
                isTestEnvironment_delegate$lambda$19 = TestMode.isTestEnvironment_delegate$lambda$19();
                return Boolean.valueOf(isTestEnvironment_delegate$lambda$19);
            case 21:
                _init_$_anonymous_15 = TestStoreUserType._init_$_anonymous_();
                return _init_$_anonymous_15;
            case 22:
                _init_$_anonymous_16 = Tier._init_$_anonymous_();
                return _init_$_anonymous_16;
            case 23:
                askToRestoreFromWeb$lambda$17 = TransactionManager.askToRestoreFromWeb$lambda$17();
                return askToRestoreFromWeb$lambda$17;
            case 24:
                _init_$lambda$02 = TransactionManager._init_$lambda$0();
                return _init_$lambda$02;
            case 25:
                _init_$lambda$12 = TransactionManager._init_$lambda$1();
                return _init_$lambda$12;
            case 26:
                _init_$lambda$22 = TransactionManager._init_$lambda$2();
                return _init_$lambda$22;
            case 27:
                _init_$_anonymous_17 = TransactionReceipt.ProductType._init_$_anonymous_();
                return _init_$_anonymous_17;
            case 28:
                _init_$_anonymous_18 = TriggerPreloadBehavior._init_$_anonymous_();
                return _init_$_anonymous_18;
            default:
                _init_$_anonymous_19 = TriggerResult._init_$_anonymous_();
                return _init_$_anonymous_19;
        }
    }
}
