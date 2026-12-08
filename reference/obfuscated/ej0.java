package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class ej0 extends ta1 {
    public final rn s;

    /* JADX WARN: Multi-variable type inference failed */
    public ej0(jo joVar, s80 s80Var) {
        super(joVar, false);
        this.s = ((nb) s80Var).create(this, this);
    }

    @Override // defpackage.pg0
    public final void U() {
        try {
            ef0.x0(oi1.D(this.s), ak1.a);
        } catch (Throwable th) {
            th = th;
            if (th instanceof vv) {
                th = ((vv) th).p;
            }
            resumeWith(kr1.n(th));
            throw th;
        }
    }
}
