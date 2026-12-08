package defpackage;

import com.superwall.sdk.identity.IdentityState;
import com.superwall.sdk.paywall.manager.PaywallCacheState;
import com.superwall.sdk.paywall.view.PaywallViewState;
import com.superwall.sdk.store.EntitlementsState;
import com.superwall.sdk.store.testmode.TestMode;
import com.superwall.sdk.store.testmode.TestModeState;
import java.util.Map;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gz implements o80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ Map q;

    public /* synthetic */ gz(int i, Map map) {
        this.p = i;
        this.q = map;
    }

    @Override // defpackage.o80
    public final Object invoke(Object obj) {
        EntitlementsState _init_$lambda$1;
        IdentityState _init_$lambda$0;
        PaywallCacheState _init_$lambda$02;
        PaywallViewState _init_$lambda$12;
        TestModeState.TestModeSessionData testProducts$lambda$4;
        int i = this.p;
        Map map = this.q;
        switch (i) {
            case 0:
                _init_$lambda$1 = EntitlementsState.Updates.AddProductEntitlements._init_$lambda$1(map, (EntitlementsState) obj);
                return _init_$lambda$1;
            case 1:
                _init_$lambda$0 = IdentityState.Updates.AttributesMerged._init_$lambda$0(map, (IdentityState) obj);
                return _init_$lambda$0;
            case 2:
                _init_$lambda$02 = PaywallCacheState.Updates.Hydrate._init_$lambda$0(map, (PaywallCacheState) obj);
                return _init_$lambda$02;
            case 3:
                _init_$lambda$12 = PaywallViewState.Updates.SetPaywallState._init_$lambda$1(map, (PaywallViewState) obj);
                return _init_$lambda$12;
            default:
                testProducts$lambda$4 = TestMode.setTestProducts$lambda$4(map, (TestModeState.TestModeSessionData) obj);
                return testProducts$lambda$4;
        }
    }
}
