package defpackage;

import com.superwall.sdk.dependencies.DependencyContainer;
import com.superwall.sdk.models.entitlements.SubscriptionStatus;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class xu implements o80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ DependencyContainer q;

    public /* synthetic */ xu(DependencyContainer dependencyContainer, int i) {
        this.p = i;
        this.q = dependencyContainer;
    }

    @Override // defpackage.o80
    public final Object invoke(Object obj) {
        ak1 _init_$lambda$21;
        ak1 _init_$lambda$24;
        Set _init_$lambda$29;
        ak1 makePaywallView$lambda$39;
        ak1 _init_$lambda$34;
        int i = this.p;
        DependencyContainer dependencyContainer = this.q;
        switch (i) {
            case 0:
                _init_$lambda$21 = DependencyContainer._init_$lambda$21(dependencyContainer, (SubscriptionStatus) obj);
                return _init_$lambda$21;
            case 1:
                _init_$lambda$24 = DependencyContainer._init_$lambda$24(dependencyContainer, (Map) obj);
                return _init_$lambda$24;
            case 2:
                _init_$lambda$29 = DependencyContainer._init_$lambda$29(dependencyContainer, (String) obj);
                return _init_$lambda$29;
            case 3:
                makePaywallView$lambda$39 = DependencyContainer.makePaywallView$lambda$39(dependencyContainer, (Map) obj);
                return makePaywallView$lambda$39;
            default:
                _init_$lambda$34 = DependencyContainer._init_$lambda$34(dependencyContainer, (SubscriptionStatus) obj);
                return _init_$lambda$34;
        }
    }
}
