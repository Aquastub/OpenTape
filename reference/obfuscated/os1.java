package defpackage;

import java.io.Serializable;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class os1 extends ps1 implements Serializable {
    public final ks1 p;

    public os1(ks1 ks1Var) {
        this.p = ks1Var;
    }

    @Override // defpackage.ps1
    public final ks1 a(qe0 qe0Var) {
        return this.p;
    }

    @Override // defpackage.ps1
    public final ls1 b(sl0 sl0Var) {
        return null;
    }

    @Override // defpackage.ps1
    public final List c(sl0 sl0Var) {
        return Collections.singletonList(this.p);
    }

    @Override // defpackage.ps1
    public final boolean d(sl0 sl0Var, ks1 ks1Var) {
        return this.p.equals(ks1Var);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        boolean z = obj instanceof os1;
        ks1 ks1Var = this.p;
        if (z) {
            return ks1Var.equals(((os1) obj).p);
        }
        if (obj instanceof wa1) {
            wa1 wa1Var = (wa1) obj;
            if (wa1Var.g() && ks1Var.equals(wa1Var.a(qe0.y))) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i = this.p.q;
        return ((i + 31) ^ (i + 31)) ^ 1;
    }

    public final String toString() {
        return "FixedRules:" + this.p;
    }
}
