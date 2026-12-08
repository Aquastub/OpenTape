package defpackage;

import com.superwall.sdk.identity.IdentityState;
import com.superwall.sdk.models.config.Config;
import com.superwall.sdk.network.Network;
import com.superwall.sdk.paywall.manager.PaywallCacheState;
import com.superwall.sdk.paywall.view.PaywallViewState;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jd0 implements o80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ String q;

    public /* synthetic */ jd0(String str, int i) {
        this.p = i;
        this.q = str;
    }

    @Override // defpackage.o80
    public final Object invoke(Object obj) {
        IdentityState _init_$lambda$0;
        IdentityState _init_$lambda$02;
        Config config$lambda$1;
        PaywallCacheState _init_$lambda$03;
        PaywallCacheState _init_$lambda$04;
        PaywallViewState _init_$lambda$05;
        int i = this.p;
        String str = this.q;
        switch (i) {
            case 0:
                _init_$lambda$0 = IdentityState.Updates.BeginIdentify._init_$lambda$0(str, (IdentityState) obj);
                return _init_$lambda$0;
            case 1:
                _init_$lambda$02 = IdentityState.Updates.EndIdentify._init_$lambda$0(str, (IdentityState) obj);
                return _init_$lambda$02;
            case 2:
                config$lambda$1 = Network.getConfig$lambda$1(str, (Config) obj);
                return config$lambda$1;
            case 3:
                _init_$lambda$03 = PaywallCacheState.Updates.RemoveView._init_$lambda$0(str, (PaywallCacheState) obj);
                return _init_$lambda$03;
            case 4:
                _init_$lambda$04 = PaywallCacheState.Updates.SetActiveKey._init_$lambda$0(str, (PaywallCacheState) obj);
                return _init_$lambda$04;
            default:
                _init_$lambda$05 = PaywallViewState.Updates.SetPaywallJsVersion._init_$lambda$0(str, (PaywallViewState) obj);
                return _init_$lambda$05;
        }
    }
}
