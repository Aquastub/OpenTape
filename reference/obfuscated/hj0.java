package defpackage;

import com.unity3d.ads.core.data.model.Listeners;
import com.unity3d.ads.core.domain.LegacyShowUseCase;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hj0 implements d80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ Listeners q;
    public final /* synthetic */ String r;

    public /* synthetic */ hj0(Listeners listeners, String str, int i) {
        this.p = i;
        this.q = listeners;
        this.r = str;
    }

    @Override // defpackage.d80
    public final Object invoke() {
        ak1 showClicked$lambda$7;
        ak1 showStarted$lambda$6;
        ak1 bannerLeftApplication$lambda$4;
        ak1 showReceivedReward$lambda$3;
        int i = this.p;
        String str = this.r;
        Listeners listeners = this.q;
        switch (i) {
            case 0:
                showClicked$lambda$7 = LegacyShowUseCase.showClicked$lambda$7(listeners, str);
                return showClicked$lambda$7;
            case 1:
                showStarted$lambda$6 = LegacyShowUseCase.showStarted$lambda$6(listeners, str);
                return showStarted$lambda$6;
            case 2:
                bannerLeftApplication$lambda$4 = LegacyShowUseCase.bannerLeftApplication$lambda$4(listeners, str);
                return bannerLeftApplication$lambda$4;
            default:
                showReceivedReward$lambda$3 = LegacyShowUseCase.showReceivedReward$lambda$3(listeners, str);
                return showReceivedReward$lambda$3;
        }
    }
}
