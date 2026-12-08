package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class zr1 implements Runnable {
    public final as1 p;
    public final cr1 q;

    public zr1(as1 as1Var, cr1 cr1Var) {
        this.p = as1Var;
        this.q = cr1Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        synchronized (this.p.d) {
            try {
                if (((zr1) this.p.b.remove(this.q)) != null) {
                    pu puVar = (pu) this.p.c.remove(this.q);
                    if (puVar != null) {
                        cr1 cr1Var = this.q;
                        cm0.e().a(pu.D, "Exceeded time limits on execution for " + cr1Var);
                        puVar.w.execute(new ou(puVar, 0));
                    }
                } else {
                    cm0.e().a("WrkTimerRunnable", "Timer with " + this.q + " is already marked as complete.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
