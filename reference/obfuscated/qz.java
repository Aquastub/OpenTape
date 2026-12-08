package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class qz extends rz {
    public final Runnable r;

    public qz(Runnable runnable, long j) {
        super(j);
        this.r = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.r.run();
    }

    @Override // defpackage.rz
    public final String toString() {
        return super.toString() + this.r;
    }
}
