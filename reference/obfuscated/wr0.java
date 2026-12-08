package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class wr0 implements rf, do1 {
    public final tf p;
    public final /* synthetic */ xr0 q;

    public wr0(xr0 xr0Var, tf tfVar) {
        this.q = xr0Var;
        this.p = tfVar;
    }

    @Override // defpackage.rf
    public final my a(Object obj, t80 t80Var) {
        xr0 xr0Var = this.q;
        sf sfVar = new sf(xr0Var, this);
        my D = this.p.D((ak1) obj, sfVar);
        if (D != null) {
            xr0.g.set(xr0Var, null);
        }
        return D;
    }

    @Override // defpackage.do1
    public final void b(g61 g61Var, int i) {
        this.p.b(g61Var, i);
    }

    @Override // defpackage.rf
    public final boolean c(Throwable th) {
        return this.p.c(th);
    }

    @Override // defpackage.rf
    public final void f(Object obj) {
        this.p.f(obj);
    }

    @Override // defpackage.rn
    public final jo getContext() {
        return this.p.t;
    }

    @Override // defpackage.rf
    public final boolean isActive() {
        return this.p.isActive();
    }

    @Override // defpackage.rn
    public final void resumeWith(Object obj) {
        this.p.resumeWith(obj);
    }
}
