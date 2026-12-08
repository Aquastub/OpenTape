package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ty implements td0 {
    public final boolean p;

    public ty(boolean z) {
        this.p = z;
    }

    @Override // defpackage.td0
    public final us0 a() {
        return null;
    }

    @Override // defpackage.td0
    public final boolean isActive() {
        return this.p;
    }

    public final String toString() {
        return ev.r(new StringBuilder("Empty{"), this.p ? "Active" : "New", '}');
    }
}
