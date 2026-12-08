package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public abstract class oz extends lo {
    public static final /* synthetic */ int t = 0;
    public long q;
    public boolean r;
    public aa s;

    public final void Y(boolean z) {
        long j = this.q - (z ? 4294967296L : 1L);
        this.q = j;
        if (j <= 0 && this.r) {
            shutdown();
        }
    }

    public final void b0(yv yvVar) {
        aa aaVar = this.s;
        if (aaVar == null) {
            aaVar = new aa();
            this.s = aaVar;
        }
        aaVar.addLast(yvVar);
    }

    public final void c0(boolean z) {
        this.q = (z ? 4294967296L : 1L) + this.q;
        if (z) {
            return;
        }
        this.r = true;
    }

    public abstract long f0();

    public final boolean g0() {
        aa aaVar = this.s;
        if (aaVar == null) {
            return false;
        }
        yv yvVar = (yv) (aaVar.isEmpty() ? null : aaVar.removeFirst());
        if (yvVar == null) {
            return false;
        }
        yvVar.run();
        return true;
    }

    public abstract void shutdown();
}
