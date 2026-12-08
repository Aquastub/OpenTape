package defpackage;

import java.util.ArrayList;
import java.util.Set;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class dg {
    public static final dg c = new dg(fj.c1(new ArrayList()), null);
    public final Set a;
    public final sc b;

    public dg(Set set, sc scVar) {
        this.a = set;
        this.b = scVar;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof dg)) {
            return false;
        }
        dg dgVar = (dg) obj;
        return dgVar.a.equals(this.a) && ef0.J(dgVar.b, this.b);
    }

    public final int hashCode() {
        int hashCode = (this.a.hashCode() + 1517) * 41;
        sc scVar = this.b;
        return hashCode + (scVar != null ? scVar.hashCode() : 0);
    }
}
