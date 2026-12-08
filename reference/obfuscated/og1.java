package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class og1 extends vs {
    public final /* synthetic */ int w;
    public boolean x;
    public int y;
    public final /* synthetic */ Object z;

    public og1(g21 g21Var) {
        this.w = 1;
        this.z = g21Var;
        this.x = false;
        this.y = 0;
    }

    @Override // defpackage.vs, defpackage.hn1
    public void k() {
        switch (this.w) {
            case 0:
                this.x = true;
                break;
        }
    }

    @Override // defpackage.vs, defpackage.hn1
    public final void p() {
        int i = this.w;
        Object obj = this.z;
        switch (i) {
            case 0:
                ((pg1) obj).a.setVisibility(0);
                break;
            default:
                if (!this.x) {
                    this.x = true;
                    hn1 hn1Var = (hn1) ((g21) obj).e;
                    if (hn1Var != null) {
                        hn1Var.p();
                        break;
                    }
                }
                break;
        }
    }

    @Override // defpackage.hn1
    public final void r() {
        int i = this.w;
        Object obj = this.z;
        switch (i) {
            case 0:
                if (!this.x) {
                    ((pg1) obj).a.setVisibility(this.y);
                    break;
                }
                break;
            default:
                int i2 = this.y + 1;
                this.y = i2;
                g21 g21Var = (g21) obj;
                if (i2 == ((ArrayList) g21Var.c).size()) {
                    hn1 hn1Var = (hn1) g21Var.e;
                    if (hn1Var != null) {
                        hn1Var.r();
                    }
                    this.y = 0;
                    this.x = false;
                    g21Var.b = false;
                    break;
                }
                break;
        }
    }

    public og1(pg1 pg1Var, int i) {
        this.w = 0;
        this.z = pg1Var;
        this.y = i;
        this.x = false;
    }
}
