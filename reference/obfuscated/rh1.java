package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class rh1 extends nh1 {
    public final /* synthetic */ int a = 1;
    public mh1 b;

    public rh1(mh1 mh1Var) {
        this.b = mh1Var;
    }

    @Override // defpackage.nh1, defpackage.lh1
    public void a(mh1 mh1Var) {
        switch (this.a) {
            case 1:
                bb bbVar = (bb) this.b;
                if (!bbVar.S) {
                    bbVar.I();
                    bbVar.S = true;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.lh1
    public final void c(mh1 mh1Var) {
        switch (this.a) {
            case 0:
                this.b.B();
                mh1Var.z(this);
                break;
            default:
                bb bbVar = (bb) this.b;
                int i = bbVar.R - 1;
                bbVar.R = i;
                if (i == 0) {
                    bbVar.S = false;
                    bbVar.n();
                }
                mh1Var.z(this);
                break;
        }
    }

    public /* synthetic */ rh1() {
    }
}
