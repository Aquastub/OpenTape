package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class tv0 implements di {
    public final Class p;

    public tv0(Class cls) {
        cls.getClass();
        this.p = cls;
    }

    @Override // defpackage.di
    public final Class a() {
        return this.p;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof tv0) {
            return ef0.J(this.p, ((tv0) obj).p);
        }
        return false;
    }

    public final int hashCode() {
        return this.p.hashCode();
    }

    public final String toString() {
        return this.p + " (Kotlin reflection is not available)";
    }
}
