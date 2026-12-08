package defpackage;

import java.util.LinkedHashMap;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class qp {
    public final LinkedHashMap a = new LinkedHashMap();

    public abstract Object a(hz0 hz0Var);

    public final boolean equals(Object obj) {
        if (obj instanceof qp) {
            return ef0.J(this.a, ((qp) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "CreationExtras(extras=" + this.a + ")";
    }
}
