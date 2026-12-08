package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class l31 implements Serializable {
    public final Throwable p;

    public l31(Throwable th) {
        th.getClass();
        this.p = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l31) {
            return ef0.J(this.p, ((l31) obj).p);
        }
        return false;
    }

    public final int hashCode() {
        return this.p.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.p + ')';
    }
}
