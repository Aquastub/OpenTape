package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class qo extends l {
    public static final po q = new po(0);
    public final String p;

    public qo(String str) {
        super(q);
        this.p = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof qo) && ef0.J(this.p, ((qo) obj).p);
    }

    public final int hashCode() {
        return this.p.hashCode();
    }

    public final String toString() {
        return ev.r(new StringBuilder("CoroutineName("), this.p, ')');
    }
}
