package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final /* synthetic */ class ou implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ pu q;

    public /* synthetic */ ou(pu puVar, int i) {
        this.p = i;
        this.q = puVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        pu puVar = this.q;
        switch (i) {
            case 0:
                pu.a(puVar);
                break;
            default:
                pu.b(puVar);
                break;
        }
    }
}
