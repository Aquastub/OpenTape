package defpackage;

/* compiled from: r8-map-id-80ece2cfbefdfdea78632048435d77f21ae6fe66c2534d01dcbae257c49405d9 */
/* loaded from: classes.dex */
public abstract class w90 implements Cloneable {
    public final y90 p;
    public y90 q;

    public w90(y90 y90Var) {
        this.p = y90Var;
        if (y90Var.g()) {
            t0.k("Default instance must be immutable.");
            throw null;
        }
        this.q = y90Var.i();
    }

    public final y90 a() {
        y90 b = b();
        b.getClass();
        if (y90.f(b, true)) {
            return b;
        }
        throw new zj1();
    }

    public final y90 b() {
        boolean g = this.q.g();
        y90 y90Var = this.q;
        if (!g) {
            return y90Var;
        }
        y90Var.getClass();
        az0 az0Var = az0.c;
        az0Var.getClass();
        az0Var.a(y90Var.getClass()).b(y90Var);
        y90Var.h();
        return this.q;
    }

    public final void c() {
        if (this.q.g()) {
            return;
        }
        y90 i = this.p.i();
        y90 y90Var = this.q;
        az0 az0Var = az0.c;
        az0Var.getClass();
        az0Var.a(i.getClass()).a(i, y90Var);
        this.q = i;
    }

    public final Object clone() {
        w90 w90Var = (w90) this.p.c(5);
        w90Var.q = b();
        return w90Var;
    }
}
