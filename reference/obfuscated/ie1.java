package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ie1 extends ge1 {
    public final Runnable r;

    public ie1(Runnable runnable, long j, boolean z) {
        super(j, z);
        this.r = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.r.run();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Task[");
        Runnable runnable = this.r;
        sb.append(runnable.getClass().getSimpleName());
        sb.append('@');
        sb.append(vs.J(runnable));
        sb.append(", ");
        sb.append(this.p);
        sb.append(", ");
        return ev.r(sb, this.q ? "Blocking" : "Non-blocking", ']');
    }
}
