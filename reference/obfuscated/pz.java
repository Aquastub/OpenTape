package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class pz extends rz {
    public final tf r;
    public final /* synthetic */ tz s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz(tz tzVar, long j, tf tfVar) {
        super(j);
        this.s = tzVar;
        this.r = tfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.r.B(this.s);
    }

    @Override // defpackage.rz
    public final String toString() {
        return super.toString() + this.r;
    }
}
