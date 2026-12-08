package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class m31 implements Serializable {
    public final Object p;

    public /* synthetic */ m31(Object obj) {
        this.p = obj;
    }

    public static final /* synthetic */ m31 a(Object obj) {
        return new m31(obj);
    }

    public static final Throwable b(Object obj) {
        if (obj instanceof l31) {
            return ((l31) obj).p;
        }
        return null;
    }

    public static final boolean c(Object obj) {
        return !(obj instanceof l31);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m31) {
            return ef0.J(this.p, ((m31) obj).p);
        }
        return false;
    }

    public final int hashCode() {
        Object obj = this.p;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        Object obj = this.p;
        if (obj instanceof l31) {
            return ((l31) obj).toString();
        }
        return "Success(" + obj + ')';
    }
}
