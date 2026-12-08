package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class p20 implements Runnable {
    public final /* synthetic */ int p;
    public final /* synthetic */ a30 q;

    public /* synthetic */ p20(a30 a30Var, int i) {
        this.p = i;
        this.q = a30Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.p;
        a30 a30Var = this.q;
        switch (i) {
            case 0:
                a30Var.k();
                break;
            case 1:
                us1.c0(a30Var.a, new p20(a30Var, 2));
                break;
            case 2:
                a30Var.j();
                break;
            case 3:
                a30Var.j();
                a30Var.x();
                break;
            case 4:
                if (!a30Var.m) {
                    a30Var.c.setVisibility(8);
                    break;
                }
                break;
            case 5:
                a30Var.a.q();
                a30Var.f.post(new p20(a30Var, 0));
                break;
            default:
                a30Var.n = null;
                a30Var.o = null;
                a30Var.i.removeCallbacks(a30Var.p);
                a30Var.x();
                break;
        }
    }
}
