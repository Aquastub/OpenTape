package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes2.dex */
public final class gb implements mf {
    public final fb[] p;

    public gb(fb[] fbVarArr) {
        this.p = fbVarArr;
    }

    @Override // defpackage.mf
    public final void a(Throwable th) {
        b();
    }

    public final void b() {
        for (fb fbVar : this.p) {
            gw gwVar = fbVar.u;
            if (gwVar == null) {
                ef0.J0("handle");
                throw null;
            }
            gwVar.e();
        }
    }

    public final String toString() {
        return "DisposeHandlersOnCancel[" + this.p + ']';
    }
}
