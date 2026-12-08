package defpackage;

import android.view.View;
import com.superwall.sdk.paywall.view.InWindowPaywallHost;
import com.superwall.sdk.paywall.view.SuperwallPaywallActivity;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nd0 implements View.OnClickListener {
    public final /* synthetic */ int p;

    public /* synthetic */ nd0(int i) {
        this.p = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.p) {
            case 0:
                InWindowPaywallHost.attachPopup$lambda$20(view);
                break;
            case 1:
                InWindowPaywallHost.attachBottomSheet$lambda$12(view);
                break;
            default:
                SuperwallPaywallActivity.setupPopupLayout$lambda$12(view);
                break;
        }
    }
}
