package defpackage;

import com.unity3d.ads.adplayer.WebViewAdPlayer;
import com.unity3d.ads.adplayer.model.WebViewEvent;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class po1 implements d80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ boolean q;

    public /* synthetic */ po1(int i, boolean z) {
        this.p = i;
        this.q = z;
    }

    @Override // defpackage.d80
    public final Object invoke() {
        WebViewEvent sendFocusChange$lambda$18;
        WebViewEvent sendVisibilityChange$lambda$17;
        WebViewEvent sendMuteChange$lambda$16;
        int i = this.p;
        boolean z = this.q;
        switch (i) {
            case 0:
                sendFocusChange$lambda$18 = WebViewAdPlayer.sendFocusChange$lambda$18(z);
                return sendFocusChange$lambda$18;
            case 1:
                sendVisibilityChange$lambda$17 = WebViewAdPlayer.sendVisibilityChange$lambda$17(z);
                return sendVisibilityChange$lambda$17;
            default:
                sendMuteChange$lambda$16 = WebViewAdPlayer.sendMuteChange$lambda$16(z);
                return sendMuteChange$lambda$16;
        }
    }
}
