package defpackage;

import com.superwall.sdk.Superwall;
import com.superwall.sdk.store.Entitlements;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gz0 implements d80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ Superwall q;

    public /* synthetic */ gz0(Superwall superwall, int i) {
        this.p = i;
        this.q = superwall;
    }

    @Override // defpackage.d80
    public final Object invoke() {
        boolean isPaywallPresented;
        Entitlements entitlements_delegate$lambda$2;
        ab1 subscriptionStatus_delegate$lambda$3;
        int i = this.p;
        Superwall superwall = this.q;
        switch (i) {
            case 0:
                isPaywallPresented = superwall.isPaywallPresented();
                return Boolean.valueOf(isPaywallPresented);
            case 1:
                entitlements_delegate$lambda$2 = Superwall.entitlements_delegate$lambda$2(superwall);
                return entitlements_delegate$lambda$2;
            default:
                subscriptionStatus_delegate$lambda$3 = Superwall.subscriptionStatus_delegate$lambda$3(superwall);
                return subscriptionStatus_delegate$lambda$3;
        }
    }
}
