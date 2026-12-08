package defpackage;

import android.os.Bundle;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class vp implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ zp q;

    public vp(zp zpVar, int i, int i2, int i3, int i4, int i5, Bundle bundle) {
        this.p = 2;
        this.q = zpVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        zp zpVar = this.q;
        switch (i) {
            case 0:
                zpVar.q.getClass();
                break;
            case 1:
                zpVar.q.getClass();
                break;
            case 2:
                zpVar.q.getClass();
                break;
            default:
                zpVar.q.getClass();
                break;
        }
    }

    public /* synthetic */ vp(zp zpVar, Bundle bundle, int i) {
        this.p = i;
        this.q = zpVar;
    }
}
