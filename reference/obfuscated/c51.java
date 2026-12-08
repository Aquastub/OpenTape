package defpackage;

import com.superwall.sdk.misc.primitives.StateActor;
import com.unity3d.ads.adplayer.WebViewAdPlayer;
import com.unity3d.ads.adplayer.model.WebViewEvent;
import com.unity3d.ads.core.data.datasource.UniversalRequestDataStoreProvider;
import com.unity3d.services.ads.offerwall.OfferwallEvent;
import java.io.File;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class c51 implements d80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ Object q;

    public /* synthetic */ c51(Object obj, int i) {
        this.p = i;
        this.q = obj;
    }

    @Override // defpackage.d80
    public final Object invoke() {
        ak1 immediate$lambda$4;
        File createDataStore$lambda$3;
        WebViewEvent sendOfferwallEvent$lambda$15;
        int i = this.p;
        Object obj = this.q;
        switch (i) {
            case 0:
                return ef0.l0((en1) obj);
            case 1:
                k51 k51Var = (k51) obj;
                k51Var.getLifecycle().a(new p01(k51Var, 0));
                return ak1.a;
            case 2:
                c71 c71Var = (c71) obj;
                return Integer.valueOf(qd.t(c71Var, c71Var.k));
            case 3:
                immediate$lambda$4 = StateActor.immediate$lambda$4((s11) obj);
                return immediate$lambda$4;
            case 4:
                createDataStore$lambda$3 = UniversalRequestDataStoreProvider.createDataStore$lambda$3((UniversalRequestDataStoreProvider) obj);
                return createDataStore$lambda$3;
            default:
                sendOfferwallEvent$lambda$15 = WebViewAdPlayer.sendOfferwallEvent$lambda$15((OfferwallEvent) obj);
                return sendOfferwallEvent$lambda$15;
        }
    }
}
