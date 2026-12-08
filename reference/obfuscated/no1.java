package defpackage;

import com.unity3d.ads.adplayer.WebViewAdPlayer;
import com.unity3d.ads.adplayer.model.WebViewEvent;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class no1 implements d80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ byte[] q;

    public /* synthetic */ no1(int i, byte[] bArr) {
        this.p = i;
        this.q = bArr;
    }

    @Override // defpackage.d80
    public final Object invoke() {
        WebViewEvent sendUserConsentChange$lambda$21;
        WebViewEvent sendPrivacyFsmChange$lambda$22;
        WebViewEvent onAllowedPiiChange$lambda$24;
        int i = this.p;
        byte[] bArr = this.q;
        switch (i) {
            case 0:
                sendUserConsentChange$lambda$21 = WebViewAdPlayer.sendUserConsentChange$lambda$21(bArr);
                return sendUserConsentChange$lambda$21;
            case 1:
                sendPrivacyFsmChange$lambda$22 = WebViewAdPlayer.sendPrivacyFsmChange$lambda$22(bArr);
                return sendPrivacyFsmChange$lambda$22;
            default:
                onAllowedPiiChange$lambda$24 = WebViewAdPlayer.onAllowedPiiChange$lambda$24(bArr);
                return onAllowedPiiChange$lambda$24;
        }
    }
}
