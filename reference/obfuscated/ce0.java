package defpackage;

import java.util.Arrays;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ce0 extends qw0 {
    public final boolean m;

    public ce0(String str, z90 z90Var) {
        super(str, z90Var, 1);
        this.m = true;
    }

    @Override // defpackage.qw0
    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj instanceof ce0) {
            a71 a71Var = (a71) obj;
            if (this.a.equals(a71Var.h())) {
                ce0 ce0Var = (ce0) obj;
                if (ce0Var.m && Arrays.equals((a71[]) this.k.getValue(), (a71[]) ce0Var.k.getValue())) {
                    int d = a71Var.d();
                    int i2 = this.c;
                    if (i2 == d) {
                        for (0; i < i2; i + 1) {
                            i = (ef0.J(g(i).h(), a71Var.g(i).h()) && ef0.J(g(i).getKind(), a71Var.g(i).getKind())) ? i + 1 : 0;
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.qw0
    public final int hashCode() {
        return super.hashCode() * 31;
    }

    @Override // defpackage.a71
    public final boolean isInline() {
        return this.m;
    }
}
