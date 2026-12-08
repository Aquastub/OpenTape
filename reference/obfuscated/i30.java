package defpackage;

import com.google.firebase.installations.FirebaseInstallations;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class i30 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ FirebaseInstallations q;

    public /* synthetic */ i30(FirebaseInstallations firebaseInstallations, int i) {
        this.p = i;
        this.q = firebaseInstallations;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        FirebaseInstallations firebaseInstallations = this.q;
        switch (i) {
            case 0:
                Object obj = FirebaseInstallations.m;
                firebaseInstallations.a();
                break;
            default:
                Object obj2 = FirebaseInstallations.m;
                firebaseInstallations.a();
                break;
        }
    }
}
