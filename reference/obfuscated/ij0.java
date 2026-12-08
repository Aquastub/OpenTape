package defpackage;

import android.content.Context;
import com.superwall.sdk.models.paywall.PaywallPresentationStyle;
import com.superwall.sdk.paywall.view.PaywallView;
import com.superwall.sdk.paywall.view.SuperwallPaywallActivity;
import com.unity3d.ads.adplayer.model.ShowStatus;
import com.unity3d.ads.core.data.model.Listeners;
import com.unity3d.ads.core.domain.LegacyShowUseCase;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ij0 implements d80 {
    public final /* synthetic */ int p = 1;
    public final /* synthetic */ String q;
    public final /* synthetic */ Object r;
    public final /* synthetic */ Object s;
    public final /* synthetic */ Object t;

    public /* synthetic */ ij0(Context context, PaywallView paywallView, String str, PaywallPresentationStyle paywallPresentationStyle) {
        this.r = context;
        this.s = paywallView;
        this.q = str;
        this.t = paywallPresentationStyle;
    }

    @Override // defpackage.d80
    public final Object invoke() {
        ak1 showCompleted$lambda$12;
        m31 startWithView$lambda$1;
        int i = this.p;
        Object obj = this.t;
        String str = this.q;
        Object obj2 = this.s;
        Object obj3 = this.r;
        switch (i) {
            case 0:
                showCompleted$lambda$12 = LegacyShowUseCase.showCompleted$lambda$12((Listeners) obj3, str, (ShowStatus) obj2, (LegacyShowUseCase) obj);
                return showCompleted$lambda$12;
            default:
                startWithView$lambda$1 = SuperwallPaywallActivity.Companion.startWithView$lambda$1((Context) obj3, (PaywallView) obj2, str, (PaywallPresentationStyle) obj);
                return startWithView$lambda$1;
        }
    }

    public /* synthetic */ ij0(Listeners listeners, String str, ShowStatus showStatus, LegacyShowUseCase legacyShowUseCase) {
        this.r = listeners;
        this.q = str;
        this.s = showStatus;
        this.t = legacyShowUseCase;
    }
}
