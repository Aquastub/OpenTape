package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public final class je {
    public Object a;
    public me b;
    public y21 c;
    public boolean d;

    public final void a(Object obj) {
        this.d = true;
        me meVar = this.b;
        if (meVar == null || !meVar.q.m(obj)) {
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final void b(Throwable th) {
        this.d = true;
        me meVar = this.b;
        if (meVar == null || !meVar.q.n(th)) {
            return;
        }
        this.a = null;
        this.b = null;
        this.c = null;
    }

    public final void finalize() {
        y21 y21Var;
        me meVar = this.b;
        if (meVar != null) {
            le leVar = meVar.q;
            if (!leVar.isDone()) {
                leVar.n(new o("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a, 2));
            }
        }
        if (this.d || (y21Var = this.c) == null) {
            return;
        }
        y21Var.m(null);
    }
}
