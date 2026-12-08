package defpackage;

import com.superwall.sdk.web.DeepLinkReferrer;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bt implements d80 {
    public final /* synthetic */ int p;
    public final /* synthetic */ DeepLinkReferrer q;
    public final /* synthetic */ int r;

    public /* synthetic */ bt(DeepLinkReferrer deepLinkReferrer, int i, int i2) {
        this.p = i2;
        this.q = deepLinkReferrer;
        this.r = i;
    }

    @Override // defpackage.d80
    public final Object invoke() {
        ak1 tryConnecting$lambda$2;
        ak1 tryConnecting$lambda$2$lambda$1;
        int i = this.p;
        int i2 = this.r;
        DeepLinkReferrer deepLinkReferrer = this.q;
        switch (i) {
            case 0:
                tryConnecting$lambda$2 = DeepLinkReferrer.tryConnecting$lambda$2(deepLinkReferrer, i2);
                return tryConnecting$lambda$2;
            default:
                tryConnecting$lambda$2$lambda$1 = DeepLinkReferrer.tryConnecting$lambda$2$lambda$1(deepLinkReferrer, i2);
                return tryConnecting$lambda$2$lambda$1;
        }
    }
}
