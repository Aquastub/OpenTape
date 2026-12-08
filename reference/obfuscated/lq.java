package defpackage;

import com.superwall.sdk.customercenter.CustomerCenterConfiguration;
import com.superwall.sdk.customercenter.CustomerCenterDependencies;
import com.superwall.sdk.customercenter.CustomerCenterManager;
import com.superwall.sdk.dependencies.DependencyContainer;
import com.superwall.sdk.paywall.view.PaywallViewState;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class lq implements s80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ DependencyContainer q;

    public /* synthetic */ lq(DependencyContainer dependencyContainer, int i) {
        this.p = i;
        this.q = dependencyContainer;
    }

    @Override // defpackage.s80
    public final Object invoke(Object obj, Object obj2) {
        CustomerCenterDependencies _init_$lambda$3;
        ak1 _init_$lambda$33;
        int i = this.p;
        DependencyContainer dependencyContainer = this.q;
        switch (i) {
            case 0:
                _init_$lambda$3 = CustomerCenterManager._init_$lambda$3(dependencyContainer, (CustomerCenterConfiguration) obj, (d80) obj2);
                return _init_$lambda$3;
            default:
                _init_$lambda$33 = DependencyContainer._init_$lambda$33(dependencyContainer, (String) obj, (PaywallViewState.Updates) obj2);
                return _init_$lambda$33;
        }
    }
}
