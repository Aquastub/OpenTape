package defpackage;

import com.superwall.sdk.identity.IdentityState;
import com.superwall.sdk.paywall.view.PaywallViewState;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kd0 implements o80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ boolean q;

    public /* synthetic */ kd0(int i, boolean z) {
        this.p = i;
        this.q = z;
    }

    @Override // defpackage.o80
    public final Object invoke(Object obj) {
        IdentityState _init_$lambda$0;
        PaywallViewState _init_$lambda$02;
        PaywallViewState _init_$lambda$03;
        PaywallViewState _init_$lambda$04;
        PaywallViewState _init_$lambda$05;
        int i = this.p;
        boolean z = this.q;
        switch (i) {
            case 0:
                _init_$lambda$0 = IdentityState.Updates.Configure._init_$lambda$0(z, (IdentityState) obj);
                return _init_$lambda$0;
            case 1:
                _init_$lambda$02 = PaywallViewState.Updates.SetBrowserPresented._init_$lambda$0(z, (PaywallViewState) obj);
                return _init_$lambda$02;
            case 2:
                _init_$lambda$03 = PaywallViewState.Updates.SetClosedForBackground._init_$lambda$0(z, (PaywallViewState) obj);
                return _init_$lambda$03;
            case 3:
                _init_$lambda$04 = PaywallViewState.Updates.SetInterceptTouchEvents._init_$lambda$0(z, (PaywallViewState) obj);
                return _init_$lambda$04;
            default:
                _init_$lambda$05 = PaywallViewState.Updates.ToggleSpinner._init_$lambda$0(z, (PaywallViewState) obj);
                return _init_$lambda$05;
        }
    }
}
