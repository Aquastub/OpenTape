package defpackage;

import com.superwall.sdk.config.Assignments;
import com.superwall.sdk.config.ConfigLogic;
import com.superwall.sdk.paywall.manager.PaywallCacheState;
import com.superwall.sdk.store.EntitlementsState;
import com.superwall.sdk.store.testmode.TestMode;
import com.superwall.sdk.store.testmode.TestModeState;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pa implements o80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ Set q;

    public /* synthetic */ pa(int i, Set set) {
        this.p = i;
        this.q = set;
    }

    @Override // defpackage.o80
    public final Object invoke(Object obj) {
        ConfigLogic.AssignmentOutcome choosePaywallVariants$lambda$0;
        EntitlementsState _init_$lambda$1;
        EntitlementsState _init_$lambda$0;
        EntitlementsState _init_$lambda$02;
        PaywallCacheState _init_$lambda$03;
        TestModeState.TestModeSessionData fakePurchase$lambda$6;
        int i = this.p;
        Set set = this.q;
        switch (i) {
            case 0:
                choosePaywallVariants$lambda$0 = Assignments.choosePaywallVariants$lambda$0(set, (Map) obj);
                return choosePaywallVariants$lambda$0;
            case 1:
                _init_$lambda$1 = EntitlementsState.Updates.SetActive._init_$lambda$1(set, (EntitlementsState) obj);
                return _init_$lambda$1;
            case 2:
                _init_$lambda$0 = EntitlementsState.Updates.SetDeviceEntitlements._init_$lambda$0(set, (EntitlementsState) obj);
                return _init_$lambda$0;
            case 3:
                _init_$lambda$02 = EntitlementsState.Updates.SetWebEntitlements._init_$lambda$0(set, (EntitlementsState) obj);
                return _init_$lambda$02;
            case 4:
                _init_$lambda$03 = PaywallCacheState.Updates.RemoveViews._init_$lambda$0(set, (PaywallCacheState) obj);
                return _init_$lambda$03;
            default:
                fakePurchase$lambda$6 = TestMode.fakePurchase$lambda$6(set, (TestModeState.TestModeSessionData) obj);
                return fakePurchase$lambda$6;
        }
    }
}
