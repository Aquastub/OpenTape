package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class bv0 extends zu0 {
    public final Throwable s;

    public bv0(Throwable th) {
        super(18);
        this.s = th;
    }

    @Override // defpackage.zu0
    public final String toString() {
        return "FAILURE (" + this.s.getMessage() + ")";
    }
}
