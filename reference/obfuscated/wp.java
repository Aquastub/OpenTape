package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class wp implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ String q;
    public final /* synthetic */ Bundle r;
    public final /* synthetic */ zp s;

    public /* synthetic */ wp(zp zpVar, String str, Bundle bundle, int i) {
        this.p = i;
        this.s = zpVar;
        this.q = str;
        this.r = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        Bundle bundle = this.r;
        String str = this.q;
        zp zpVar = this.s;
        switch (i) {
            case 0:
                zpVar.q.a(str, bundle);
                break;
            default:
                zpVar.q.f(str, bundle);
                break;
        }
    }
}
