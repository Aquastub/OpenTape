package defpackage;

import android.os.SystemClock;
import com.superwall.sdk.models.triggers.TriggerResult;
import com.superwall.sdk.paywall.view.webview.WebviewChecker;
import com.unity3d.ads.adplayer.WebViewAdPlayer;
import com.unity3d.ads.adplayer.model.WebViewEvent;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class wh1 implements d80 {
    public final /* synthetic */ int p;

    public /* synthetic */ wh1(int i) {
        this.p = i;
    }

    @Override // defpackage.d80
    public final Object invoke() {
        vi0 _init_$_anonymous_;
        vi0 _init_$_anonymous_2;
        WebViewEvent sendActivityDestroyed$lambda$19;
        long elapsedRealtime;
        boolean webviewExists_delegate$lambda$1;
        switch (this.p) {
            case 0:
                _init_$_anonymous_ = TriggerResult.NoAudienceMatch._init_$_anonymous_();
                return _init_$_anonymous_;
            case 1:
                _init_$_anonymous_2 = TriggerResult.PlacementNotFound._init_$_anonymous_();
                return _init_$_anonymous_2;
            case 2:
                sendActivityDestroyed$lambda$19 = WebViewAdPlayer.sendActivityDestroyed$lambda$19();
                return sendActivityDestroyed$lambda$19;
            case 3:
                elapsedRealtime = SystemClock.elapsedRealtime();
                return Long.valueOf(elapsedRealtime);
            default:
                webviewExists_delegate$lambda$1 = WebviewChecker.webviewExists_delegate$lambda$1();
                return Boolean.valueOf(webviewExists_delegate$lambda$1);
        }
    }
}
