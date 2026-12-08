package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class ml0 {
    public final io1 a;
    public boolean b;
    public int c = -1;
    public final /* synthetic */ pr0 d;

    public ml0(pr0 pr0Var, io1 io1Var) {
        this.d = pr0Var;
        this.a = io1Var;
    }

    public final void a(boolean z) {
        if (z == this.b) {
            return;
        }
        this.b = z;
        int i = z ? 1 : -1;
        pr0 pr0Var = this.d;
        int i2 = pr0Var.c;
        pr0Var.c = i + i2;
        if (!pr0Var.d) {
            pr0Var.d = true;
            while (true) {
                try {
                    int i3 = pr0Var.c;
                    if (i2 == i3) {
                        break;
                    } else {
                        i2 = i3;
                    }
                } finally {
                    pr0Var.d = false;
                }
            }
        }
        if (this.b) {
            pr0Var.c(this);
        }
    }
}
