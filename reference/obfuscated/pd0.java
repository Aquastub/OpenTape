package defpackage;

import android.animation.ValueAnimator;
import com.superwall.sdk.paywall.view.InWindowPaywallHost;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pd0 implements ValueAnimator.AnimatorUpdateListener {
    public final /* synthetic */ int a;
    public final /* synthetic */ InWindowPaywallHost b;

    public /* synthetic */ pd0(InWindowPaywallHost inWindowPaywallHost, int i) {
        this.a = i;
        this.b = inWindowPaywallHost;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        int i = this.a;
        InWindowPaywallHost inWindowPaywallHost = this.b;
        switch (i) {
            case 0:
                InWindowPaywallHost.fadeOutScrim$lambda$26$lambda$25(inWindowPaywallHost, valueAnimator);
                break;
            default:
                InWindowPaywallHost.fadeInScrim$lambda$24$lambda$23(inWindowPaywallHost, valueAnimator);
                break;
        }
    }
}
