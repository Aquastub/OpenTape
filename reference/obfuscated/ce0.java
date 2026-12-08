package defpackage;

import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* JADX INFO: loaded from: classes2.dex */
public final class ce0 extends qw0 {
    public final boolean m;

    public ce0(String str, z90 z90Var) {
        super(str, z90Var, 1);
        this.m = true;
    }

    @Override // defpackage.qw0
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ce0) {
            a71 a71Var = (a71) obj;
            if (this.a.equals(a71Var.h())) {
                ce0 ce0Var = (ce0) obj;
                if (ce0Var.m && Arrays.equals((a71[]) this.k.getValue(), (a71[]) ce0Var.k.getValue())) {
                    int iD = a71Var.d();
                    int i = this.c;
                    if (i == iD) {
                        for (int i2 = 0; i2 < i; i2++) {
                            if (ef0.J(g(i2).h(), a71Var.g(i2).h()) && ef0.J(g(i2).getKind(), a71Var.g(i2).getKind())) {
                            }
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
