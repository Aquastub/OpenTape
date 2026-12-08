package defpackage;

import android.net.Uri;
import android.os.Bundle;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class xp implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ Uri q;
    public final /* synthetic */ boolean r;
    public final /* synthetic */ Bundle s;
    public final /* synthetic */ zp t;

    public xp(zp zpVar, int i, Uri uri, boolean z, Bundle bundle) {
        this.t = zpVar;
        this.p = i;
        this.q = uri;
        this.r = z;
        this.s = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.t.q.g(this.p, this.q, this.r, this.s);
    }
}
