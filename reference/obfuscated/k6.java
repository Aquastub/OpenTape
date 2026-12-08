package defpackage;

import com.unity3d.ads.adplayer.WebViewAdPlayer;
import com.unity3d.ads.adplayer.model.WebViewEvent;
import com.unity3d.ads.core.domain.adquality.AndroidUpdateAdQualitySessionToken;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k6 implements d80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ String q;

    public /* synthetic */ k6(String str, int i) {
        this.p = i;
        this.q = str;
    }

    @Override // defpackage.d80
    public final Object invoke() {
        String invoke$lambda$0;
        WebViewEvent onBroadcastEvent$lambda$23;
        int i = this.p;
        String str = this.q;
        switch (i) {
            case 0:
                invoke$lambda$0 = AndroidUpdateAdQualitySessionToken.invoke$lambda$0(str);
                return invoke$lambda$0;
            default:
                onBroadcastEvent$lambda$23 = WebViewAdPlayer.onBroadcastEvent$lambda$23(str);
                return onBroadcastEvent$lambda$23;
        }
    }
}
